package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AppAiAssetsConnectorsConnectSessionsResource {
protected final Client client;
public AppAiAssetsConnectorsConnectSessionsResource(Client client) {this.client=client;}
public static class AppAiAssetsConnectorsConnectSessionsCreateRequest extends Request {
public AppAiAssetsConnectorsConnectSessionsCreateRequest body(Models.Assets_OpenapiconnectorEmptyAuthorizationBody value) {this.body=value;return this;}
public AppAiAssetsConnectorsConnectSessionsCreateRequest withXQwenWorkCSRF(String value) { headers.put("X-QwenWork-CSRF", value);return this; }
public AppAiAssetsConnectorsConnectSessionsCreateRequest withOrigin(String value) { path.put("origin", value);return this; }
public AppAiAssetsConnectorsConnectSessionsCreateRequest withId(String value) { path.put("id", value);return this; }
public AppAiAssetsConnectorsConnectSessionsCreateRequest withIfMatch(String value) { headers.put("If-Match", value);return this; }
public AppAiAssetsConnectorsConnectSessionsCreateRequest withIdempotencyKey(String value) { headers.put("Idempotency-Key", value);return this; }
}
public Response create(AppAiAssetsConnectorsConnectSessionsCreateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("appCreateConnectorConnectSession",request,options);}
public Response create(AppAiAssetsConnectorsConnectSessionsCreateRequest request) throws IOException,InterruptedException {return create(request,new RequestOptions());}
}
