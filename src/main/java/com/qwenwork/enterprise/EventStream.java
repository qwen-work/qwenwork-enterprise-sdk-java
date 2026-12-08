package com.qwenwork.enterprise;

import com.fasterxml.jackson.databind.JsonNode;
import java.io.*;
import java.nio.charset.*;
import java.time.Duration;
import java.util.*;
import java.util.concurrent.*;

/** Closeable single-consumer stream. Closing only ends this subscription. */
public final class EventStream implements AutoCloseable {
  public record Event(
      String kind, String event, Object data, String rawData, String id, Long retry) {}

  private final BufferedReader reader;
  private final InputStream input;
  private final boolean managed;
  private final ScheduledExecutorService timers;
  private final Duration idle;
  private ScheduledFuture<?> deadline;
  private volatile boolean closed, timedOut;
  private boolean done;
  public String lastEventId;

  EventStream(
      InputStream input,
      boolean managed,
      String checkpoint,
      Duration idle,
      ScheduledExecutorService timers) {
    this.input = input;
    this.managed = managed;
    this.lastEventId = checkpoint;
    this.idle = idle;
    this.timers = timers;
    InputStream pulse =
        new FilterInputStream(input) {
          public int read(byte[] b, int off, int len) throws IOException {
            int n = super.read(b, off, len);
            heartbeat();
            return n;
          }
        };
    reader =
        new BufferedReader(
            new InputStreamReader(
                pulse,
                StandardCharsets.UTF_8
                    .newDecoder()
                    .onMalformedInput(CodingErrorAction.REPORT)
                    .onUnmappableCharacter(CodingErrorAction.REPORT)));
    heartbeat();
  }

  private synchronized void heartbeat() {
    if (closed) return;
    if (deadline != null) deadline.cancel(false);
    deadline =
        timers.schedule(
            () -> {
              timedOut = true;
              try {
                close();
              } catch (IOException ignored) {
              }
            },
            idle.toMillis(),
            TimeUnit.MILLISECONDS);
  }

  private String readLine() throws IOException {
    StringBuilder line = new StringBuilder();
    int ch;
    while ((ch = reader.read()) != -1) {
      if (ch == '\n') return line.toString();
      if (ch == '\r') {
        reader.mark(1);
        int next = reader.read();
        if (next != -1 && next != '\n') reader.reset();
        return line.toString();
      }
      line.append((char) ch);
    }
    if (!line.isEmpty()) throw new APIError("Incomplete SSE line");
    return null;
  }

  public Event next() throws IOException {
    if (done) return null;
    String name = "", id = null;
    Long retry = null;
    List<String> data = new ArrayList<>();
    Set<String> known =
        managed
            ? Set.of(
                "user.message",
                "user.interrupt",
                "user.custom_tool_result",
                "agent.custom_tool_use",
                "agent.message",
                "agent.thinking",
                "agent.tool_use",
                "agent.tool_result",
                "session.status_idle",
                "session.error",
                "error")
            : Set.of("session_event", "session_status", "content_blocked", "done", "error");
    try {
      String line;
      while ((line = readLine()) != null) {
        if (timedOut) throw new java.net.http.HttpTimeoutException("Stream idle timeout");
        if (line.isEmpty()) {
          if (data.isEmpty()) {
            if (managed && id != null) lastEventId = id;
            name = "";
            id = null;
            retry = null;
            continue;
          }
          if (name.isEmpty()) name = "message";
          String raw = String.join("\n", data);
          Object value;
          try {
            JsonNode parsed = Client.JSON.readTree(raw);
            if (known.contains(name) && (parsed == null || !parsed.isObject()))
              throw new APIError("Expected SSE object");
            value = parsed;
          } catch (IOException e) {
            if (known.contains(name)) throw new APIError("Invalid known SSE JSON");
            value = raw;
          }
          if (id != null) lastEventId = id;
          if (name.equals("error")) throw new APIError("Event subscription failed");
          if (!managed && name.equals("done")) {
            done = true;
            close();
          }
          return new Event(known.contains(name) ? "known" : "unknown", name, value, raw, id, retry);
        }
        if (line.startsWith(":")) continue;
        int colon = line.indexOf(':');
        String field = colon < 0 ? line : line.substring(0, colon),
            value = colon < 0 ? "" : line.substring(colon + 1);
        if (value.startsWith(" ")) value = value.substring(1);
        switch (field) {
          case "data" -> data.add(value);
          case "event" -> name = value;
          case "id" -> {
            if (value.indexOf(0) < 0) id = value;
          }
          case "retry" -> {
            if (value.matches("[0-9]+"))
              try {
                retry = Long.parseLong(value);
              } catch (NumberFormatException ignored) {
              }
          }
          default -> {}
        }
      }
      done = true;
      close();
      if (timedOut) throw new java.net.http.HttpTimeoutException("Stream idle timeout");
      if (!managed || !data.isEmpty() || !name.isEmpty() || id != null)
        throw new APIError("Stream ended before complete terminal frame");
      return null;
    } catch (IOException e) {
      close();
      throw e;
    }
  }

  public synchronized void close() throws IOException {
    if (closed) return;
    closed = true;
    if (deadline != null) deadline.cancel(false);
    input.close();
  }
}
