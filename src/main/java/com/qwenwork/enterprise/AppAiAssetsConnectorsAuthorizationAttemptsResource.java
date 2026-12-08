package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AppAiAssetsConnectorsAuthorizationAttemptsResource {
protected final Client client;
public AppAiAssetsConnectorsAuthorizationAttemptsResource(Client client) {this.client=client;}
public static class AppAiAssetsConnectorsAuthorizationAttemptsDeleteRequest extends Request {
public AppAiAssetsConnectorsAuthorizationAttemptsDeleteRequest body(Models.Assets_OpenapiconnectorEmptyAuthorizationBody value) {this.body=value;return this;}
public AppAiAssetsConnectorsAuthorizationAttemptsDeleteRequest withXQwenWorkCSRF(String value) { headers.put("X-QwenWork-CSRF", value);return this; }
public AppAiAssetsConnectorsAuthorizationAttemptsDeleteRequest withOrigin(String value) { path.put("origin", value);return this; }
public AppAiAssetsConnectorsAuthorizationAttemptsDeleteRequest withId(String value) { path.put("id", value);return this; }
public AppAiAssetsConnectorsAuthorizationAttemptsDeleteRequest withIfMatch(String value) { headers.put("If-Match", value);return this; }
public AppAiAssetsConnectorsAuthorizationAttemptsDeleteRequest withIdempotencyKey(String value) { headers.put("Idempotency-Key", value);return this; }
public AppAiAssetsConnectorsAuthorizationAttemptsDeleteRequest withAttemptId(String value) { path.put("attempt_id", value);return this; }
}
public Response delete(AppAiAssetsConnectorsAuthorizationAttemptsDeleteRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("appCancelConnectorAuthorization",request,options);}
public Response delete(AppAiAssetsConnectorsAuthorizationAttemptsDeleteRequest request) throws IOException,InterruptedException {return delete(request,new RequestOptions());}
public static class AppAiAssetsConnectorsAuthorizationAttemptsCompleteRequest extends Request {
public AppAiAssetsConnectorsAuthorizationAttemptsCompleteRequest body(Models.Assets_WebassetsCompleteAuthorizationRequest value) {this.body=value;return this;}
public AppAiAssetsConnectorsAuthorizationAttemptsCompleteRequest withXQwenWorkCSRF(String value) { headers.put("X-QwenWork-CSRF", value);return this; }
public AppAiAssetsConnectorsAuthorizationAttemptsCompleteRequest withOrigin(String value) { path.put("origin", value);return this; }
public AppAiAssetsConnectorsAuthorizationAttemptsCompleteRequest withId(String value) { path.put("id", value);return this; }
public AppAiAssetsConnectorsAuthorizationAttemptsCompleteRequest withIfMatch(String value) { headers.put("If-Match", value);return this; }
public AppAiAssetsConnectorsAuthorizationAttemptsCompleteRequest withIdempotencyKey(String value) { headers.put("Idempotency-Key", value);return this; }
public AppAiAssetsConnectorsAuthorizationAttemptsCompleteRequest withAttemptId(String value) { path.put("attempt_id", value);return this; }
}
public Response complete(AppAiAssetsConnectorsAuthorizationAttemptsCompleteRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("appCompleteConnectorAuthorization",request,options);}
public Response complete(AppAiAssetsConnectorsAuthorizationAttemptsCompleteRequest request) throws IOException,InterruptedException {return complete(request,new RequestOptions());}
}
