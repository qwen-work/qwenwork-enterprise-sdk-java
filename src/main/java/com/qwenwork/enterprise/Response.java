package com.qwenwork.enterprise;
import com.fasterxml.jackson.databind.JsonNode;
import java.net.http.HttpHeaders;
import java.io.IOException;
public record Response(JsonNode data, byte[] raw, int status, HttpHeaders headers, String requestId) {
    public <T> T as(Class<T> type) throws IOException {return Client.JSON.treeToValue(data,type);}
}
