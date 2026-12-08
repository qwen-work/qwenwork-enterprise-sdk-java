package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AppAiAssetsConnectorsConnectionResource {
protected final Client client;
public AppAiAssetsConnectorsConnectionResource(Client client) {this.client=client;}
public static class AppAiAssetsConnectorsConnectionRetrieveRequest extends Request {
public AppAiAssetsConnectorsConnectionRetrieveRequest body(Object value) {this.body=value;return this;}
public AppAiAssetsConnectorsConnectionRetrieveRequest withOrigin(String value) { path.put("origin", value);return this; }
public AppAiAssetsConnectorsConnectionRetrieveRequest withId(String value) { path.put("id", value);return this; }
public AppAiAssetsConnectorsConnectionRetrieveRequest withOperationId(String value) { query.put("operation_id", value);return this; }
}
public Response retrieve(AppAiAssetsConnectorsConnectionRetrieveRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("appGetConnectorConnection",request,options);}
public Response retrieve(AppAiAssetsConnectorsConnectionRetrieveRequest request) throws IOException,InterruptedException {return retrieve(request,new RequestOptions());}
public static class AppAiAssetsConnectorsConnectionDeleteRequest extends Request {
public AppAiAssetsConnectorsConnectionDeleteRequest body(Models.Assets_OpenapiconnectorEmptyAuthorizationBody value) {this.body=value;return this;}
public AppAiAssetsConnectorsConnectionDeleteRequest withXQwenWorkCSRF(String value) { headers.put("X-QwenWork-CSRF", value);return this; }
public AppAiAssetsConnectorsConnectionDeleteRequest withOrigin(String value) { path.put("origin", value);return this; }
public AppAiAssetsConnectorsConnectionDeleteRequest withId(String value) { path.put("id", value);return this; }
public AppAiAssetsConnectorsConnectionDeleteRequest withIfMatch(String value) { headers.put("If-Match", value);return this; }
public AppAiAssetsConnectorsConnectionDeleteRequest withIdempotencyKey(String value) { headers.put("Idempotency-Key", value);return this; }
}
public Response delete(AppAiAssetsConnectorsConnectionDeleteRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("appDisconnectConnector",request,options);}
public Response delete(AppAiAssetsConnectorsConnectionDeleteRequest request) throws IOException,InterruptedException {return delete(request,new RequestOptions());}
}
