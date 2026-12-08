package com.qwenwork.enterprise;

import com.fasterxml.jackson.databind.JsonNode;
import java.io.IOException;
import java.net.http.HttpHeaders;

public class APIError extends IOException {
  public final int status;
  public final String code, requestId;
  public final JsonNode body, details;
  public final HttpHeaders headers;

  public APIError(String message) {
    super(message);
    status = 0;
    code = null;
    requestId = null;
    body = null;
    details = null;
    headers = null;
  }

  public APIError(int status, JsonNode body, HttpHeaders headers) {
    super("API request failed (HTTP " + status + ")");
    this.status = status;
    this.body = body;
    this.headers = headers;
    JsonNode nested = body.path("error");
    this.code =
        body.path("code").asText(nested.path("code").asText(nested.path("type").asText(null)));
    details =
        body.has("details")
            ? body.get("details")
            : body.has("detail") ? body.get("detail") : nested.get("details");
    requestId =
        headers
            .firstValue("x-request-id")
            .orElse(headers.firstValue("request-id").orElse(body.path("request_id").asText(null)));
  }
}
