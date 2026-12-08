package com.qwenwork.enterprise;

import static org.junit.jupiter.api.Assertions.*;

import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.time.Duration;
import java.util.concurrent.*;
import org.junit.jupiter.api.Test;

public class ProtocolTest {
  @Test
  void rejectsTrailingJSON() throws Exception {
    var server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
    server.createContext(
        "/",
        x -> {
          byte[] b = "{} {}".getBytes();
          x.getResponseHeaders().set("Content-Type", "application/json");
          x.sendResponseHeaders(200, b.length);
          x.getResponseBody().write(b);
          x.close();
        });
    server.start();
    try (var admin =
        new QwenWorkAdmin("http://127.0.0.1:" + server.getAddress().getPort(), "key")) {
      assertThrows(
          APIError.class, () -> admin.users().list(new AdminUsersResource.AdminUsersListRequest()));
    } finally {
      server.stop(0);
    }
  }

  @Test
  void bodyReadHasTotalDeadline() throws Exception {
    var release = new CountDownLatch(1);
    var server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
    server.createContext(
        "/",
        x -> {
          x.getResponseHeaders().set("Content-Type", "application/json");
          x.sendResponseHeaders(200, 0);
          x.getResponseBody().flush();
          try {
            release.await(3, TimeUnit.SECONDS);
          } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
          } finally {
            x.close();
          }
        });
    server.start();
    try (var admin =
        new QwenWorkAdmin("http://127.0.0.1:" + server.getAddress().getPort(), "key")) {
      long start = System.nanoTime();
      assertThrows(
          IOException.class,
          () ->
              admin
                  .users()
                  .list(
                      new AdminUsersResource.AdminUsersListRequest(),
                      new RequestOptions().timeout(Duration.ofMillis(100))));
      assertTrue(System.nanoTime() - start < TimeUnit.SECONDS.toNanos(2));
    } finally {
      release.countDown();
      server.stop(0);
    }
  }

  @Test
  void closingClientReleasesPendingStream() throws Exception {
    var release = new CountDownLatch(1);
    var server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
    server.createContext(
        "/",
        x -> {
          x.getResponseHeaders().set("Content-Type", "text/event-stream");
          x.sendResponseHeaders(200, 0);
          x.getResponseBody().write(": ready\n\n".getBytes());
          x.getResponseBody().flush();
          try {
            release.await(3, TimeUnit.SECONDS);
          } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
          } finally {
            x.close();
          }
        });
    server.start();
    var executor = Executors.newSingleThreadExecutor();
    try (var client =
        new Client("http://127.0.0.1:" + server.getAddress().getPort(), "token", "app")) {
      Request request = new Request();
      for (var p : Client.OPERATIONS.path("appClaudeStreamEvents").path("pathParams"))
        request.path(p.asText(), "s1");
      try (var stream = client.stream("appClaudeStreamEvents", request, new RequestOptions())) {
        Future<?> waiting =
            executor.submit(
                () -> {
                  try {
                    stream.next();
                  } catch (IOException expected) {
                  }
                });
        client.close();
        waiting.get(2, TimeUnit.SECONDS);
      }
      assertThrows(
          IOException.class,
          () -> client.request("appClaudeListSessions", new Request(), new RequestOptions()));
    } finally {
      release.countDown();
      server.stop(0);
      executor.shutdownNow();
    }
  }
}
