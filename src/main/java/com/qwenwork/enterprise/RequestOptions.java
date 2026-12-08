package com.qwenwork.enterprise;

import java.time.Duration;

public class RequestOptions {
  public Duration timeout = Duration.ofSeconds(30), idleTimeout = Duration.ofSeconds(120);
  public int maxRetries = 2;
  public String idempotencyKey, requestId, lastEventId;

  public RequestOptions idempotencyKey(String value) {
    idempotencyKey = value;
    return this;
  }

  public RequestOptions timeout(Duration value) {
    timeout = value;
    return this;
  }

  public RequestOptions maxRetries(int value) {
    maxRetries = value;
    return this;
  }

  public RequestOptions lastEventId(String value) {
    lastEventId = value;
    return this;
  }
}
