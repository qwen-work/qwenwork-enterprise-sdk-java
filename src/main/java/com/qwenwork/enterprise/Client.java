package com.qwenwork.enterprise;

import com.fasterxml.jackson.databind.*;
import java.io.*;
import java.net.*;
import java.net.http.*;
import java.nio.charset.StandardCharsets;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;

public final class Client implements AutoCloseable {
  static final ObjectMapper JSON =
      new ObjectMapper().enable(DeserializationFeature.FAIL_ON_TRAILING_TOKENS);
  static final JsonNode OPERATIONS;

  static {
    try (InputStream in = Client.class.getResourceAsStream("/operations.json")) {
      OPERATIONS = JSON.readTree(Objects.requireNonNull(in));
    } catch (IOException e) {
      throw new ExceptionInInitializerError(e);
    }
  }

  private final String base, plane;
  private final Supplier<String> credential;
  private final HttpClient http;
  private final Set<InputStream> active = ConcurrentHashMap.newKeySet();
  private volatile boolean closed;

  private InputStream track(InputStream input) throws IOException {
    InputStream tracked =
        new FilterInputStream(input) {
          public void close() throws IOException {
            try {
              super.close();
            } finally {
              active.remove(this);
            }
          }
        };
    active.add(tracked);
    if (closed) {
      tracked.close();
      throw new IOException("Client is closed");
    }
    return tracked;
  }

  private final ScheduledExecutorService timers =
      Executors.newSingleThreadScheduledExecutor(
          r -> {
            Thread t = new Thread(r, "qwenwork-deadline");
            t.setDaemon(true);
            return t;
          });

  public Client(String base, String credential, String plane) {
    this(base, () -> credential, plane);
    checkHeader(credential);
  }

  public Client(String base, Supplier<String> credential, String plane) {
    this(
        base,
        credential,
        plane,
        HttpClient.newBuilder().followRedirects(HttpClient.Redirect.NEVER).build());
  }

  public Client(String base, Supplier<String> credential, String plane, HttpClient http) {
    URI u = URI.create(base);
    String host = u.getHost();
    if (host == null
        || u.getUserInfo() != null
        || u.getQuery() != null
        || u.getFragment() != null
        || (!u.getPath().isEmpty() && !u.getPath().equals("/"))
        || (!"https".equals(u.getScheme())
            && !("http".equals(u.getScheme())
                && Set.of("localhost", "127.0.0.1", "[::1]", "::1").contains(host))))
      throw new IllegalArgumentException("baseUrl must be an HTTPS origin (HTTP loopback allowed)");
    if (http.followRedirects() != HttpClient.Redirect.NEVER || http.cookieHandler().isPresent())
      throw new IllegalArgumentException("HTTP client must disable redirects and cookies");
    this.base = base.replaceAll("/$", "");
    this.credential = Objects.requireNonNull(credential);
    this.plane = plane;
    this.http = http;
  }

  static void checkHeader(String value) {
    if (value == null || value.isBlank() || value.contains("\r") || value.contains("\n"))
      throw new IllegalArgumentException("Invalid credential or header");
  }

  static String encode(Object value) {
    return URLEncoder.encode(String.valueOf(value), StandardCharsets.UTF_8).replace("+", "%20");
  }

  static String scalar(Object value) {
    if (value == null
        || value instanceof Map<?, ?>
        || value instanceof Collection<?>
        || value.getClass().isArray())
      throw new IllegalArgumentException("Expected scalar query value");
    return String.valueOf(value);
  }

  private record Wire(URI uri, Map<String, String> headers, byte[] body) {}

  private Wire wire(JsonNode op, Request in, RequestOptions opts) throws IOException {
    String route = op.path("path").asText();
    for (JsonNode p : op.path("pathParams")) {
      String key = p.asText();
      Object v = in.path.get(key);
      if (v == null || Set.of("", ".", "..").contains(v.toString()))
        throw new IllegalArgumentException("Missing path " + key);
      route = route.replace("{" + key + "}", encode(v));
    }
    Map<String, JsonNode> parameters = new HashMap<>();
    for (JsonNode p : op.path("query")) parameters.put(p.path("name").asText(), p);
    List<String> query = new ArrayList<>();
    BiConsumer<String, Object> pair = (k, v) -> query.add(encode(k) + "=" + encode(scalar(v)));
    for (var entry : in.query.entrySet()) {
      String k = entry.getKey();
      Object v = entry.getValue();
      JsonNode p = parameters.get(k);
      if (p == null) throw new IllegalArgumentException("Unknown query " + k);
      String style = p.path("style").asText();
      boolean explode = p.path("explode").asBoolean();
      if (v instanceof Collection<?> list) {
        if (explode) {
          for (Object item : list) pair.accept(k, item);
        } else {
          String sep =
              style.equals("spaceDelimited") ? " " : style.equals("pipeDelimited") ? "|" : ",";
          List<String> values = new ArrayList<>();
          for (Object item : list) values.add(scalar(item));
          pair.accept(k, String.join(sep, values));
        }
      } else if (v instanceof Map<?, ?> map) {
        List<String> parts = new ArrayList<>();
        for (var e : map.entrySet()) {
          if (style.equals("deepObject")) pair.accept(k + "[" + e.getKey() + "]", e.getValue());
          else if (explode) pair.accept(e.getKey().toString(), e.getValue());
          else {
            parts.add(e.getKey().toString());
            parts.add(scalar(e.getValue()));
          }
        }
        if (!explode && !style.equals("deepObject")) pair.accept(k, String.join(",", parts));
      } else pair.accept(k, v);
    }
    for (var entry : parameters.entrySet())
      if (entry.getValue().path("required").asBoolean() && !in.query.containsKey(entry.getKey()))
        throw new IllegalArgumentException("Missing query " + entry.getKey());
    Map<String, String> headers = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
    op.path("defaultHeaders")
        .fields()
        .forEachRemaining(e -> headers.put(e.getKey(), e.getValue().asText()));
    Set<String> allowed = new HashSet<>();
    for (JsonNode p : op.path("headers"))
      allowed.add(p.path("name").asText().toLowerCase(Locale.ROOT));
    for (var e : in.headers.entrySet()) {
      if (!allowed.contains(e.getKey().toLowerCase(Locale.ROOT)))
        throw new IllegalArgumentException("Unsupported header " + e.getKey());
      String value = scalar(e.getValue());
      checkHeader(value);
      headers.put(e.getKey(), value);
    }
    for (JsonNode p : op.path("headers"))
      if (p.path("required").asBoolean() && !headers.containsKey(p.path("name").asText()))
        throw new IllegalArgumentException("Missing required header");
    String idem = op.path("idempotency").asText();
    if (idem.equals("required") && opts.idempotencyKey == null)
      throw new IllegalArgumentException("Idempotency key required");
    if (idem.equals("none") && opts.idempotencyKey != null)
      throw new IllegalArgumentException("Idempotency unsupported");
    if (opts.idempotencyKey != null) {
      checkHeader(opts.idempotencyKey);
      headers.put("idempotency-key", opts.idempotencyKey);
    }
    if (opts.requestId != null) {
      checkHeader(opts.requestId);
      headers.put("x-request-id", opts.requestId);
    }
    List<String> media = new ArrayList<>();
    op.path("media").forEach(m -> media.add(m.asText()));
    headers.put("accept", media.isEmpty() ? "*/*" : String.join(", ", media));
    if (op.path("stream").asBoolean()) {
      headers.put("accept", "text/event-stream");
      if (opts.lastEventId != null) {
        checkHeader(opts.lastEventId);
        if (!op.path("streamProtocol").asText().equals("managed")) {
          if (!opts.lastEventId.matches("[0-9]+"))
            throw new IllegalArgumentException("Native checkpoint must be decimal");
          if (in.query.containsKey("cursor")
              && !new java.math.BigInteger(in.query.get("cursor").toString())
                  .equals(new java.math.BigInteger(opts.lastEventId)))
            throw new IllegalArgumentException("cursor and checkpoint disagree");
        }
        headers.put("last-event-id", opts.lastEventId);
      }
    }
    if (op.path("bodyRequired").asBoolean() && in.body == null)
      throw new IllegalArgumentException("Request body required");
    byte[] body = new byte[0];
    String content = op.path("bodyMedia").asText();
    if (in.body != null) {
      if (content.contains("json")) {
        body = JSON.writeValueAsBytes(in.body);
        headers.put("content-type", content);
      } else if (content.equals("multipart/form-data")) {
        String boundary = "qwe" + UUID.randomUUID().toString().replace("-", "");
        body = multipart((Map<?, ?>) in.body, boundary);
        headers.put("content-type", content + "; boundary=" + boundary);
      } else if (in.body instanceof byte[] b) {
        body = b;
        headers.put("content-type", content);
      } else if (in.body instanceof String s) {
        body = s.getBytes(StandardCharsets.UTF_8);
        headers.put("content-type", content);
      } else throw new IllegalArgumentException("Unsupported request body");
    }
    return new Wire(
        URI.create(base + route + (query.isEmpty() ? "" : "?" + String.join("&", query))),
        headers,
        body);
  }

  public record FilePart(byte[] content, String filename, String contentType) {}

  private static byte[] multipart(Map<?, ?> fields, String boundary) throws IOException {
    ByteArrayOutputStream out = new ByteArrayOutputStream();
    for (var e : fields.entrySet()) {
      String name = e.getKey().toString();
      if (name.matches("(?s).*[\r\n\"].*"))
        throw new IllegalArgumentException("Invalid multipart name");
      List<?> values =
          e.getValue() instanceof List<?> l ? l : Collections.singletonList(e.getValue());
      for (Object v : values) {
        String h = "--" + boundary + "\r\nContent-Disposition: form-data; name=\"" + name + "\"";
        byte[] body;
        if (v instanceof FilePart f) {
          if (f.filename().matches("(?s).*[\r\n\"].*"))
            throw new IllegalArgumentException("Invalid filename");
          checkHeader(f.contentType());
          h += "; filename=\"" + f.filename() + "\"\r\nContent-Type: " + f.contentType();
          body = f.content();
        } else
          body =
              (v instanceof Map<?, ?> || v instanceof List<?>
                      ? JSON.writeValueAsString(v)
                      : scalar(v))
                  .getBytes(StandardCharsets.UTF_8);
        out.write((h + "\r\n\r\n").getBytes(StandardCharsets.UTF_8));
        out.write(body);
        out.write("\r\n".getBytes(StandardCharsets.UTF_8));
      }
    }
    out.write(("--" + boundary + "--\r\n").getBytes(StandardCharsets.UTF_8));
    return out.toByteArray();
  }

  private record Open(
      HttpResponse<InputStream> response,
      InputStream body,
      JsonNode op,
      ScheduledFuture<?> deadline) {}

  private Open send(String id, Request in, RequestOptions opts)
      throws IOException, InterruptedException {
    if (closed) throw new IOException("Client is closed");
    JsonNode op = OPERATIONS.get(id);
    if (op == null || !op.path("plane").asText().equals(plane))
      throw new IllegalArgumentException("Unknown operation or credential plane mismatch");
    if (opts.timeout.isZero()
        || opts.timeout.isNegative()
        || opts.idleTimeout.isZero()
        || opts.idleTimeout.isNegative()
        || opts.maxRetries < 0) throw new IllegalArgumentException("Invalid timeout/retries");
    long end = System.nanoTime() + opts.timeout.toNanos();
    Wire wire = wire(op, in, opts);
    String token = credential.get();
    checkHeader(token);
    wire.headers.put("authorization", "Bearer " + token);
    boolean retry =
        op.path("retry").asBoolean()
            && (!op.path("idempotency").asText().equals("optional")
                || opts.idempotencyKey != null
                || Set.of("GET", "HEAD").contains(op.path("method").asText()));
    for (int attempt = 0; ; attempt++) {
      long remaining = end - System.nanoTime();
      if (remaining <= 0) throw new HttpTimeoutException("Request deadline exceeded");
      var builder =
          HttpRequest.newBuilder(wire.uri)
              .timeout(Duration.ofNanos(remaining))
              .method(
                  op.path("method").asText(), HttpRequest.BodyPublishers.ofByteArray(wire.body));
      wire.headers.forEach(builder::header);
      IOException failure;
      HttpHeaders headers = null;
      boolean transientFailure = true;
      try {
        HttpResponse<InputStream> response =
            http.send(builder.build(), HttpResponse.BodyHandlers.ofInputStream());
        headers = response.headers();
        int status = response.statusCode();
        InputStream bodyStream = track(response.body());
        ScheduledFuture<?> timer;
        try {
          timer =
              timers.schedule(
                  () -> {
                    try {
                      bodyStream.close();
                    } catch (IOException ignored) {
                    }
                  },
                  Math.max(1, end - System.nanoTime()),
                  TimeUnit.NANOSECONDS);
        } catch (RejectedExecutionException e) {
          bodyStream.close();
          throw new IOException("Client is closed", e);
        }
        if (status >= 200 && status < 300
            || op.path("redirect").asBoolean() && status >= 300 && status < 400)
          return new Open(response, bodyStream, op, timer);
        byte[] b;
        try (InputStream input = bodyStream) {
          b = input.readAllBytes();
        } finally {
          timer.cancel(false);
        }
        JsonNode body;
        try {
          body = JSON.readTree(b);
        } catch (IOException e) {
          body = JSON.getNodeFactory().textNode(new String(b, StandardCharsets.UTF_8));
        }
        failure = new APIError(status, body == null ? JSON.nullNode() : body, headers);
        transientFailure = Set.of(408, 429, 502, 503, 504).contains(status);
      } catch (HttpTimeoutException e) {
        throw e;
      } catch (IOException e) {
        failure = e;
      }
      if (closed || !retry || !transientFailure || attempt >= opts.maxRetries) throw failure;
      long wait = (long) (Math.random() * Math.min(500 * Math.pow(2, attempt), 8000));
      if (headers != null) {
        String after = headers.firstValue("retry-after").orElse(null);
        if (after != null) {
          try {
            wait = Math.max(wait, (long) (Double.parseDouble(after) * 1000));
          } catch (NumberFormatException e) {
            try {
              wait =
                  Math.max(
                      wait,
                      Duration.between(
                              Instant.now(),
                              ZonedDateTime.parse(after, DateTimeFormatter.RFC_1123_DATE_TIME)
                                  .toInstant())
                          .toMillis());
            } catch (RuntimeException ignored) {
            }
          }
        }
      }
      if (wait * 1000000 >= end - System.nanoTime()) throw failure;
      Thread.sleep(wait);
    }
  }

  public Response request(String id, Request request, RequestOptions opts)
      throws IOException, InterruptedException {
    Open open = send(id, request, opts);
    var r = open.response;
    try (InputStream in = open.body) {
      byte[] raw = in.readAllBytes();
      if (open.deadline.isDone()) throw new HttpTimeoutException("Request deadline exceeded");
      JsonNode data = null;
      boolean binary = false;
      for (JsonNode m : open.op.path("media")) if (!m.asText().contains("json")) binary = true;
      if (r.statusCode() != 204
          && !open.op.path("method").asText().equals("HEAD")
          && r.statusCode() < 300
          && !binary) {
        String ct =
            r.headers()
                .firstValue("content-type")
                .orElse("")
                .split(";")[0]
                .toLowerCase(Locale.ROOT);
        if (!ct.equals("application/json") && !ct.endsWith("+json"))
          throw new APIError("Expected JSON response");
        try {
          data = JSON.readTree(raw);
          if (data == null) throw new APIError("Empty JSON response");
        } catch (IOException e) {
          throw new APIError("Invalid JSON response");
        }
      }
      return new Response(
          data,
          raw,
          r.statusCode(),
          r.headers(),
          r.headers()
              .firstValue("x-request-id")
              .orElse(r.headers().firstValue("request-id").orElse(null)));
    } finally {
      open.deadline.cancel(false);
    }
  }

  public EventStream stream(String id, Request request, RequestOptions opts)
      throws IOException, InterruptedException {
    Open open = send(id, request, opts);
    open.deadline.cancel(false);
    if (!open.response
        .headers()
        .firstValue("content-type")
        .orElse("")
        .toLowerCase(Locale.ROOT)
        .startsWith("text/event-stream")) {
      open.body.close();
      throw new APIError("Expected event stream");
    }
    boolean managed = open.op.path("streamProtocol").asText().equals("managed");
    String checkpoint =
        managed && request.query.get("page") instanceof String s ? s : opts.lastEventId;
    try {
      return new EventStream(open.body, managed, checkpoint, opts.idleTimeout, timers);
    } catch (RuntimeException e) {
      open.body.close();
      throw e;
    }
  }

  static JsonNode at(JsonNode data, String path) {
    for (String key : path.split("\\.")) data = data.path(key);
    return data;
  }

  public void iterate(
      String id, Request request, RequestOptions options, Predicate<Object> consumer)
      throws IOException, InterruptedException {
    JsonNode p = OPERATIONS.path(id).path("pagination");
    if (p.isMissingNode()) throw new IllegalArgumentException("Pagination unavailable");
    Request req = new Request();
    req.path.putAll(request.path);
    req.query.putAll(request.query);
    req.headers.putAll(request.headers);
    req.body = request.body;
    JsonNode alt = p.path("pageAlternative");
    if (!alt.isMissingNode()
        && (req.query.containsKey(alt.path("page").asText())
            || req.query.containsKey(alt.path("size").asText()))) {
      var a = alt.deepCopy();
      ((com.fasterxml.jackson.databind.node.ObjectNode) a)
          .put("kind", "page")
          .put("items", p.path("items").asText());
      p = a;
    }
    String kind = p.path("kind").asText(),
        key =
            p.path(kind.equals("cursor") ? "cursor" : kind.equals("offset") ? "offset" : "page")
                .asText();
    Set<String> seen = new HashSet<>();
    while (true) {
      Object pos =
          req.query.getOrDefault(key, kind.equals("cursor") ? null : kind.equals("offset") ? 0 : 1);
      if (!seen.add(String.valueOf(pos))) throw new APIError("Pagination did not advance");
      JsonNode data = request(id, req, options).data(), items = at(data, p.path("items").asText());
      if (items.isNull()) items = JSON.createArrayNode();
      if (!items.isArray()) throw new APIError("Expected page items");
      for (JsonNode item : items) if (!consumer.test(JSON.convertValue(item, Object.class))) return;
      if (kind.equals("cursor")) {
        if (p.has("hasMore")) {
          JsonNode more = at(data, p.path("hasMore").asText());
          if (!more.isBoolean()) throw new APIError("Missing has_more");
          if (!more.asBoolean()) return;
        }
        JsonNode next = at(data, p.path("next").asText());
        if (next.isMissingNode() || next.isNull() || next.asText().isEmpty()) {
          if (p.has("hasMore")) throw new APIError("Missing continuation cursor");
          return;
        }
        req.query.put(key, JSON.convertValue(next, Object.class));
      } else {
        double total = -1;
        if (p.has("total")) {
          JsonNode t = at(data, p.path("total").asText());
          if (!t.isNumber() || t.asDouble() < 0) throw new APIError("Invalid total");
          total = t.asDouble();
        }
        double size =
            req.query.containsKey(p.path("size").asText())
                ? Double.parseDouble(req.query.get(p.path("size").asText()).toString())
                : at(data, p.path("responseSize").asText(p.path("size").asText()))
                    .asDouble(items.size());
        double position = Double.parseDouble(pos.toString()),
            offset = kind.equals("offset") ? position : (position - 1) * size;
        if (items.isEmpty()
            || total >= 0 && offset + items.size() >= total
            || total < 0 && items.size() < size) return;
        req.query.put(key, (long) (kind.equals("offset") ? offset + items.size() : position + 1));
      }
    }
  }

  public JsonNode uploadFile(byte[] file, String path, String mimeType, RequestOptions options)
      throws IOException, InterruptedException {
    if (!plane.equals("app") || path == null || path.isEmpty() || options.idempotencyKey == null)
      throw new IllegalArgumentException("App client, path and idempotency key required");
    long end = System.nanoTime() + options.timeout.toNanos();
    String stage = "create", sid = null;
    try {
      RequestOptions next = remaining(options, end, true);
      JsonNode session =
          request(
                  "appCreateDriveDirectUpload",
                  new Request()
                      .body(
                          Map.of(
                              "path",
                              path,
                              "size",
                              file.length,
                              "mime_type",
                              mimeType,
                              "upload_mode",
                              "single")),
                  next)
              .data();
      sid = session.path("session_id").asText();
      if (sid.isEmpty()
          || !session.path("upload_mode").asText().equals("single")
          || !Set.of("pending", "completed").contains(session.path("status").asText()))
        throw new APIError("Invalid upload session");
      if (!session.path("status").asText().equals("completed")) {
        stage = "upload";
        JsonNode upload = session.path("upload");
        URI url = URI.create(upload.path("url").asText());
        if (!"https".equals(url.getScheme())
            || url.getHost() == null
            || url.getUserInfo() != null
            || url.getFragment() != null) throw new APIError("Invalid signed upload URL");
        var b =
            HttpRequest.newBuilder(url)
                .timeout(remaining(options, end, false).timeout)
                .PUT(HttpRequest.BodyPublishers.ofByteArray(file));
        var it = upload.path("headers").fields();
        while (it.hasNext()) {
          var e = it.next();
          if (Set.of(
                  "authorization",
                  "cookie",
                  "proxy-authorization",
                  "x-qwenwork-csrf",
                  "x-request-id",
                  "idempotency-key")
              .contains(e.getKey().toLowerCase(Locale.ROOT)))
            throw new APIError("Unexpected business upload header");
          b.header(e.getKey(), e.getValue().asText());
        }
        var response = http.send(b.build(), HttpResponse.BodyHandlers.discarding());
        if (response.statusCode() < 200 || response.statusCode() >= 300)
          throw new APIError("Object upload failed");
      }
      stage = "complete";
      JsonNode done =
          request(
                  "appCompleteDriveDirectUpload",
                  new Request().path("session_id", sid),
                  remaining(options, end, false))
              .data();
      if (!done.hasNonNull("file")) throw new APIError("Missing registered file");
      return done.get("file");
    } catch (IOException | RuntimeException e) {
      throw new UploadError(stage, sid, e);
    }
  }

  private RequestOptions remaining(RequestOptions original, long end, boolean idem)
      throws HttpTimeoutException {
    long n = end - System.nanoTime();
    if (n <= 0) throw new HttpTimeoutException("Upload deadline exceeded");
    RequestOptions o = new RequestOptions();
    o.timeout = Duration.ofNanos(n);
    o.maxRetries = original.maxRetries;
    o.requestId = original.requestId;
    if (idem) o.idempotencyKey = original.idempotencyKey;
    return o;
  }

  public void close() {
    closed = true;
    for (InputStream input : active) {
      try {
        input.close();
      } catch (IOException ignored) {
      }
    }
    timers.shutdownNow();
  }
}
