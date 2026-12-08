package com.qwenwork.enterprise;

import static org.junit.jupiter.api.Assertions.*;

import com.sun.net.httpserver.HttpServer;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import org.junit.jupiter.api.*;

public class ClientTest {
  HttpServer server;
  String base;

  @BeforeEach
  void start() throws Exception {
    server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
    base = "http://127.0.0.1:" + server.getAddress().getPort();
  }

  @AfterEach
  void stop() {
    server.stop(0);
  }

  @Test
  void coverage() {
    assertEquals(341, Client.OPERATIONS.size());
  }

  @Test
  void retryAndAuth() throws Exception {
    AtomicInteger count = new AtomicInteger();
    server.createContext(
        "/",
        x -> {
          assertEquals("Bearer key", x.getRequestHeaders().getFirst("Authorization"));
          int n = count.incrementAndGet();
          byte[] b = "{\"items\":[],\"total\":0}".getBytes();
          x.getResponseHeaders().set("Content-Type", "application/json");
          x.sendResponseHeaders(n == 1 ? 503 : 200, b.length);
          x.getResponseBody().write(b);
          x.close();
        });
    server.start();
    try (var c = new QwenWorkAdmin(base, "key")) {
      c.users().list(new AdminUsersResource.AdminUsersListRequest());
      assertEquals(2, count.get());
    }
  }

  @Test
  void nonIdempotentWriteAndError() throws Exception {
    AtomicInteger count = new AtomicInteger();
    server.createContext(
        "/",
        x -> {
          count.incrementAndGet();
          byte[] b = "{\"error\":{\"type\":\"busy\"}}".getBytes();
          x.getResponseHeaders().set("Content-Type", "application/json");
          x.getResponseHeaders().set("request-id", "r1");
          x.sendResponseHeaders(503, b.length);
          x.getResponseBody().write(b);
          x.close();
        });
    server.start();
    try (var c = new Client(base, "token", "app")) {
      APIError e =
          assertThrows(
              APIError.class,
              () ->
                  c.request(
                      "appClaudeCreateSession",
                      new Request().body(Map.of()),
                      new RequestOptions()));
      assertEquals("busy", e.code);
      assertEquals("r1", e.requestId);
      assertEquals(1, count.get());
    }
  }

  @Test
  void managedStream() throws Exception {
    server.createContext(
        "/",
        x -> {
          byte[] b =
              "id: checkpoint\r\n\r\nevent: agent.message\r\ndata: {}\r\n\r\n"
                  .getBytes(StandardCharsets.UTF_8);
          x.getResponseHeaders().set("Content-Type", "text/event-stream");
          x.sendResponseHeaders(200, b.length);
          x.getResponseBody().write(b);
          x.close();
        });
    server.start();
    try (var c = new Client(base, "token", "app")) {
      var op = Client.OPERATIONS.path("appClaudeStreamEvents");
      Request r = new Request();
      for (var p : op.path("pathParams")) r.path(p.asText(), "id");
      try (var stream = c.stream("appClaudeStreamEvents", r, new RequestOptions())) {
        assertEquals("agent.message", stream.next().event());
        assertEquals("checkpoint", stream.lastEventId);
        assertNull(stream.next());
      }
    }
  }

  @Test
  void rejectsUnknownQuery() throws Exception {
    try (var c = new QwenWorkAdmin(base, "key")) {
      var r = new AdminUsersResource.AdminUsersListRequest();
      r.query.put("surprise", true);
      assertThrows(IllegalArgumentException.class, () -> c.users().list(r));
    }
  }
}
