package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminManagedAgentsOfflineRequestsResource {
protected final Client client;
public AdminManagedAgentsOfflineRequestsResource(Client client) {this.client=client;}
public static class AdminManagedAgentsOfflineRequestsCreateRequest extends Request {
public AdminManagedAgentsOfflineRequestsCreateRequest body(Models.Admin_OpenapifacadeManagedAgentOfflineRequest value) {this.body=value;return this;}
public AdminManagedAgentsOfflineRequestsCreateRequest withId(String value) { path.put("id", value);return this; }
public AdminManagedAgentsOfflineRequestsCreateRequest withIdempotencyKey(String value) { headers.put("Idempotency-Key", value);return this; }
}
public Response create(AdminManagedAgentsOfflineRequestsCreateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIRequestManagedAgentOffline",request,options);}
public Response create(AdminManagedAgentsOfflineRequestsCreateRequest request) throws IOException,InterruptedException {return create(request,new RequestOptions());}
}
