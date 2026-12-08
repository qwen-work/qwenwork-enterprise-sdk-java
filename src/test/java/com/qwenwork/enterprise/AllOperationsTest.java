package com.qwenwork.enterprise;

import static org.junit.jupiter.api.Assertions.*;

import com.fasterxml.jackson.databind.JsonNode;
import com.sun.net.httpserver.HttpServer;
import java.lang.reflect.*;
import java.net.*;
import java.nio.file.*;
import java.util.*;
import java.util.concurrent.atomic.AtomicReference;
import org.junit.jupiter.api.Test;

public class AllOperationsTest {
  static String javaName(String name) {
    return Set.of("native", "import", "default", "class", "new", "return", "switch").contains(name)
        ? name + "_"
        : name;
  }

  @Test
  void everyGeneratedOperation() throws Exception {
    JsonNode cases = Client.JSON.readTree(Files.readAllBytes(Path.of("tests/cases.json")));
    assertEquals(341, cases.size());
    AtomicReference<JsonNode> current = new AtomicReference<>();
    List<String> errors = new ArrayList<>();
    HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
    server.createContext(
        "/",
        exchange -> {
          JsonNode c = current.get();
          String route = c.path("route").asText();
          var it = c.path("path").fields();
          while (it.hasNext()) {
            var e = it.next();
            route = route.replace("{" + e.getKey() + "}", Client.encode(e.getValue().asText()));
          }
          if (!exchange.getRequestMethod().equals(c.path("method").asText())
              || !exchange.getRequestURI().getRawPath().equals(route))
            errors.add(c.path("id").asText());
          exchange.getRequestBody().readAllBytes();
          byte[] body;
          int status = c.path("status").asInt();
          if (c.path("stream").asBoolean()) {
            body =
                (c.path("managed").asBoolean()
                        ? "event: agent.message\ndata: {}\n\n"
                        : "event: done\ndata: {}\n\n")
                    .getBytes();
            status = 200;
            exchange.getResponseHeaders().set("Content-Type", "text/event-stream");
          } else {
            body = Client.JSON.writeValueAsBytes(c.path("response"));
            exchange.getResponseHeaders().set("Content-Type", "application/json");
          }
          exchange.sendResponseHeaders(
              status,
              status == 204 || exchange.getRequestMethod().equals("HEAD") ? -1 : body.length);
          if (status != 204 && !exchange.getRequestMethod().equals("HEAD"))
            exchange.getResponseBody().write(body);
          exchange.close();
        });
    server.start();
    String base = "http://127.0.0.1:" + server.getAddress().getPort();
    try (var admin = new QwenWorkAdmin(base, "key");
        var app = new QwenWorkApp(base, "token")) {
      for (JsonNode c : cases) {
        current.set(c);
        Object resource = c.path("plane").asText().equals("admin") ? admin : app;
        String[] parts = c.path("resource").asText().split("\\.");
        for (int i = 0; i < parts.length - 1; i++)
          resource = resource.getClass().getMethod(javaName(parts[i])).invoke(resource);
        String leaf = javaName(parts[parts.length - 1]);
        if (leaf.equals("delete")) leaf = "delete";
        Method method = null;
        for (Method m : resource.getClass().getMethods())
          if (m.getName().equals(leaf)
              && m.getParameterCount() == 2
              && m.getParameterTypes()[1] == RequestOptions.class) {
            method = m;
            break;
          }
        assertNotNull(method, c.path("id").asText());
        Request request = (Request) method.getParameterTypes()[0].getConstructor().newInstance();
        request.path.putAll(Client.JSON.convertValue(c.path("path"), Map.class));
        request.query.putAll(Client.JSON.convertValue(c.path("query"), Map.class));
        request.headers.putAll(Client.JSON.convertValue(c.path("headers"), Map.class));
        request.body = Client.JSON.convertValue(c.path("body"), Object.class);
        RequestOptions opts = new RequestOptions().maxRetries(0);
        if (c.path("idempotency").asText().equals("required")) opts.idempotencyKey("test-key");
        try {
          Object result = method.invoke(resource, request, opts);
          if (result instanceof EventStream stream) {
            try (stream) {
              while (stream.next() != null) {}
            }
          }
        } catch (InvocationTargetException e) {
          throw new AssertionError(c.path("id").asText(), e.getCause());
        }
      }
    } finally {
      server.stop(0);
    }
    assertTrue(errors.isEmpty(), errors.toString());
  }
}
