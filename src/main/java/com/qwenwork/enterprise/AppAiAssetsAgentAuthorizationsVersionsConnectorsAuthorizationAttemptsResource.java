package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AppAiAssetsAgentAuthorizationsVersionsConnectorsAuthorizationAttemptsResource {
protected final Client client;
public AppAiAssetsAgentAuthorizationsVersionsConnectorsAuthorizationAttemptsResource(Client client) {this.client=client;}
public static class AppAiAssetsAgentAuthorizationsVersionsConnectorsAuthorizationAttemptsDeleteRequest extends Request {
public AppAiAssetsAgentAuthorizationsVersionsConnectorsAuthorizationAttemptsDeleteRequest body(Models.Assets_OpenapiconnectorEmptyAuthorizationBody value) {this.body=value;return this;}
public AppAiAssetsAgentAuthorizationsVersionsConnectorsAuthorizationAttemptsDeleteRequest withXQwenWorkCSRF(String value) { headers.put("X-QwenWork-CSRF", value);return this; }
public AppAiAssetsAgentAuthorizationsVersionsConnectorsAuthorizationAttemptsDeleteRequest withOrigin(String value) { path.put("origin", value);return this; }
public AppAiAssetsAgentAuthorizationsVersionsConnectorsAuthorizationAttemptsDeleteRequest withId(String value) { path.put("id", value);return this; }
public AppAiAssetsAgentAuthorizationsVersionsConnectorsAuthorizationAttemptsDeleteRequest withIfMatch(String value) { headers.put("If-Match", value);return this; }
public AppAiAssetsAgentAuthorizationsVersionsConnectorsAuthorizationAttemptsDeleteRequest withIdempotencyKey(String value) { headers.put("Idempotency-Key", value);return this; }
public AppAiAssetsAgentAuthorizationsVersionsConnectorsAuthorizationAttemptsDeleteRequest withAttemptId(String value) { path.put("attempt_id", value);return this; }
public AppAiAssetsAgentAuthorizationsVersionsConnectorsAuthorizationAttemptsDeleteRequest withAgentId(String value) { path.put("agent_id", value);return this; }
public AppAiAssetsAgentAuthorizationsVersionsConnectorsAuthorizationAttemptsDeleteRequest withAgentVersion(Long value) { path.put("agent_version", value);return this; }
}
public Response delete(AppAiAssetsAgentAuthorizationsVersionsConnectorsAuthorizationAttemptsDeleteRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("appCancelManagedConnectorAuthorization",request,options);}
public Response delete(AppAiAssetsAgentAuthorizationsVersionsConnectorsAuthorizationAttemptsDeleteRequest request) throws IOException,InterruptedException {return delete(request,new RequestOptions());}
public static class AppAiAssetsAgentAuthorizationsVersionsConnectorsAuthorizationAttemptsCompleteRequest extends Request {
public AppAiAssetsAgentAuthorizationsVersionsConnectorsAuthorizationAttemptsCompleteRequest body(Models.Assets_WebassetsCompleteAuthorizationRequest value) {this.body=value;return this;}
public AppAiAssetsAgentAuthorizationsVersionsConnectorsAuthorizationAttemptsCompleteRequest withXQwenWorkCSRF(String value) { headers.put("X-QwenWork-CSRF", value);return this; }
public AppAiAssetsAgentAuthorizationsVersionsConnectorsAuthorizationAttemptsCompleteRequest withAgentId(String value) { path.put("agent_id", value);return this; }
public AppAiAssetsAgentAuthorizationsVersionsConnectorsAuthorizationAttemptsCompleteRequest withAgentVersion(Long value) { path.put("agent_version", value);return this; }
public AppAiAssetsAgentAuthorizationsVersionsConnectorsAuthorizationAttemptsCompleteRequest withOrigin(String value) { path.put("origin", value);return this; }
public AppAiAssetsAgentAuthorizationsVersionsConnectorsAuthorizationAttemptsCompleteRequest withId(String value) { path.put("id", value);return this; }
public AppAiAssetsAgentAuthorizationsVersionsConnectorsAuthorizationAttemptsCompleteRequest withIfMatch(String value) { headers.put("If-Match", value);return this; }
public AppAiAssetsAgentAuthorizationsVersionsConnectorsAuthorizationAttemptsCompleteRequest withIdempotencyKey(String value) { headers.put("Idempotency-Key", value);return this; }
public AppAiAssetsAgentAuthorizationsVersionsConnectorsAuthorizationAttemptsCompleteRequest withAttemptId(String value) { path.put("attempt_id", value);return this; }
}
public Response complete(AppAiAssetsAgentAuthorizationsVersionsConnectorsAuthorizationAttemptsCompleteRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("appCompleteManagedConnectorAuthorization",request,options);}
public Response complete(AppAiAssetsAgentAuthorizationsVersionsConnectorsAuthorizationAttemptsCompleteRequest request) throws IOException,InterruptedException {return complete(request,new RequestOptions());}
}
