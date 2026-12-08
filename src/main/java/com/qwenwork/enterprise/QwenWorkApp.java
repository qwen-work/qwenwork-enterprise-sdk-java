package com.qwenwork.enterprise;

import java.util.function.Supplier;

public final class QwenWorkApp extends AppResource implements AutoCloseable {
  public QwenWorkApp(String baseUrl, String accessToken) {
    super(new Client(baseUrl, accessToken, "app"));
  }

  public QwenWorkApp(String baseUrl, Supplier<String> tokenProvider) {
    super(new Client(baseUrl, tokenProvider, "app"));
  }

  public void close() {
    client.close();
  }
}
