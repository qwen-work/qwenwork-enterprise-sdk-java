package com.qwenwork.enterprise;

public final class QwenWorkAdmin extends AdminResource implements AutoCloseable {
  public QwenWorkAdmin(String baseUrl, String apiKey) {
    super(new Client(baseUrl, apiKey, "admin"));
  }

  public void close() {
    client.close();
  }
}
