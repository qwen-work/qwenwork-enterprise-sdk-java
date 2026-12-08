package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AppAiAssetsAgentAuthorizationsVersionsConnectorsConnectionResource {
protected final Client client;
public AppAiAssetsAgentAuthorizationsVersionsConnectorsConnectionResource(Client client) {this.client=client;}
public static class AppAiAssetsAgentAuthorizationsVersionsConnectorsConnectionRetrieveRequest extends Request {
public AppAiAssetsAgentAuthorizationsVersionsConnectorsConnectionRetrieveRequest body(Object value) {this.body=value;return this;}
public AppAiAssetsAgentAuthorizationsVersionsConnectorsConnectionRetrieveRequest withAgentId(String value) { path.put("agent_id", value);return this; }
public AppAiAssetsAgentAuthorizationsVersionsConnectorsConnectionRetrieveRequest withAgentVersion(Long value) { path.put("agent_version", value);return this; }
public AppAiAssetsAgentAuthorizationsVersionsConnectorsConnectionRetrieveRequest withOrigin(String value) { path.put("origin", value);return this; }
public AppAiAssetsAgentAuthorizationsVersionsConnectorsConnectionRetrieveRequest withId(String value) { path.put("id", value);return this; }
public AppAiAssetsAgentAuthorizationsVersionsConnectorsConnectionRetrieveRequest withOperationId(String value) { query.put("operation_id", value);return this; }
}
public Response retrieve(AppAiAssetsAgentAuthorizationsVersionsConnectorsConnectionRetrieveRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("appGetManagedConnectorConnection",request,options);}
public Response retrieve(AppAiAssetsAgentAuthorizationsVersionsConnectorsConnectionRetrieveRequest request) throws IOException,InterruptedException {return retrieve(request,new RequestOptions());}
}
