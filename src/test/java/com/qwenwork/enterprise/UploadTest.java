package com.qwenwork.enterprise;

import static org.junit.jupiter.api.Assertions.*;
import java.io.*;
import java.net.*;
import java.net.http.*;
import java.time.Duration;
import java.util.*;
import java.util.concurrent.*;
import javax.net.ssl.*;
import org.junit.jupiter.api.Test;

public class UploadTest {
  @Test void signedPutDoesNotReceiveBusinessCredentials() throws Exception {
    var transport = new ScriptedTransport();
    try (var client = new Client("https://enterprise.example", () -> "token", "app", transport)) {
      var file = client.uploadFile("hello".getBytes(), "/hello.txt", "text/plain", new RequestOptions().idempotencyKey("upload-1"));
      assertEquals("f1", file.path("id").asText());
      assertEquals(3, transport.requests.size());
      var create = transport.requests.get(0);
      assertEquals("Bearer token", create.headers().firstValue("authorization").orElse(null));
      assertEquals("upload-1", create.headers().firstValue("idempotency-key").orElse(null));
      var put = transport.requests.get(1);
      assertEquals("PUT", put.method());
      assertEquals("storage.example", put.uri().getHost());
      assertTrue(put.headers().firstValue("authorization").isEmpty());
      assertTrue(put.headers().firstValue("idempotency-key").isEmpty());
      var complete = transport.requests.get(2);
      assertTrue(complete.uri().getPath().endsWith("/s1/complete"));
      assertEquals("Bearer token", complete.headers().firstValue("authorization").orElse(null));
      assertTrue(complete.headers().firstValue("idempotency-key").isEmpty());
    }
  }

  static class ScriptedTransport extends HttpClient {
    final HttpClient delegate = HttpClient.newHttpClient();
    final List<HttpRequest> requests = new ArrayList<>();
    public Optional<CookieHandler> cookieHandler() { return Optional.empty(); }
    public Optional<Duration> connectTimeout() { return Optional.empty(); }
    public Redirect followRedirects() { return Redirect.NEVER; }
    public Optional<ProxySelector> proxy() { return Optional.empty(); }
    public SSLContext sslContext() { return delegate.sslContext(); }
    public SSLParameters sslParameters() { return delegate.sslParameters(); }
    public Optional<Authenticator> authenticator() { return Optional.empty(); }
    public Version version() { return Version.HTTP_1_1; }
    public Optional<Executor> executor() { return Optional.empty(); }
    public <T> CompletableFuture<HttpResponse<T>> sendAsync(HttpRequest r, HttpResponse.BodyHandler<T> h) { throw new UnsupportedOperationException(); }
    public <T> CompletableFuture<HttpResponse<T>> sendAsync(HttpRequest r, HttpResponse.BodyHandler<T> h, HttpResponse.PushPromiseHandler<T> p) { throw new UnsupportedOperationException(); }
    @SuppressWarnings("unchecked")
    public <T> HttpResponse<T> send(HttpRequest request, HttpResponse.BodyHandler<T> handler) {
      requests.add(request);
      String payload = switch (requests.size()) {
        case 1 -> "{\"session_id\":\"s1\",\"upload_mode\":\"single\",\"status\":\"pending\",\"upload\":{\"url\":\"https://storage.example/signed\",\"headers\":{\"content-type\":\"text/plain\"}}}";
        case 2 -> "";
        case 3 -> "{\"file\":{\"id\":\"f1\"}}";
        default -> throw new AssertionError("Unexpected extra request");
      };
      T body = (T) new ByteArrayInputStream(payload.getBytes(java.nio.charset.StandardCharsets.UTF_8));
      return new HttpResponse<T>() {
        public int statusCode() { return 200; }
        public HttpRequest request() { return request; }
        public Optional<HttpResponse<T>> previousResponse() { return Optional.empty(); }
        public HttpHeaders headers() { return HttpHeaders.of(Map.of("content-type", List.of("application/json")), (k, v) -> true); }
        public T body() { return body; }
        public Optional<SSLSession> sslSession() { return Optional.empty(); }
        public URI uri() { return request.uri(); }
        public Version version() { return Version.HTTP_1_1; }
      };
    }
  }
}
