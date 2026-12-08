package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AppAiAssetsAgentAuthorizationsVersionsConnectorsConnectSessionsResource {
protected final Client client;
public AppAiAssetsAgentAuthorizationsVersionsConnectorsConnectSessionsResource(Client client) {this.client=client;}
public static class AppAiAssetsAgentAuthorizationsVersionsConnectorsConnectSessionsCreateRequest extends Request {
public AppAiAssetsAgentAuthorizationsVersionsConnectorsConnectSessionsCreateRequest body(Models.Assets_OpenapiconnectorEmptyAuthorizationBody value) {this.body=value;return this;}
public AppAiAssetsAgentAuthorizationsVersionsConnectorsConnectSessionsCreateRequest withXQwenWorkCSRF(String value) { headers.put("X-QwenWork-CSRF", value);return this; }
public AppAiAssetsAgentAuthorizationsVersionsConnectorsConnectSessionsCreateRequest withOrigin(String value) { path.put("origin", value);return this; }
public AppAiAssetsAgentAuthorizationsVersionsConnectorsConnectSessionsCreateRequest withId(String value) { path.put("id", value);return this; }
public AppAiAssetsAgentAuthorizationsVersionsConnectorsConnectSessionsCreateRequest withIfMatch(String value) { headers.put("If-Match", value);return this; }
public AppAiAssetsAgentAuthorizationsVersionsConnectorsConnectSessionsCreateRequest withIdempotencyKey(String value) { headers.put("Idempotency-Key", value);return this; }
public AppAiAssetsAgentAuthorizationsVersionsConnectorsConnectSessionsCreateRequest withAgentId(String value) { path.put("agent_id", value);return this; }
public AppAiAssetsAgentAuthorizationsVersionsConnectorsConnectSessionsCreateRequest withAgentVersion(Long value) { path.put("agent_version", value);return this; }
}
public Response create(AppAiAssetsAgentAuthorizationsVersionsConnectorsConnectSessionsCreateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("appCreateManagedConnectorConnectSession",request,options);}
public Response create(AppAiAssetsAgentAuthorizationsVersionsConnectorsConnectSessionsCreateRequest request) throws IOException,InterruptedException {return create(request,new RequestOptions());}
}
