package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminManagedAgentsRollbackRequestsResource {
protected final Client client;
public AdminManagedAgentsRollbackRequestsResource(Client client) {this.client=client;}
public static class AdminManagedAgentsRollbackRequestsCreateRequest extends Request {
public AdminManagedAgentsRollbackRequestsCreateRequest body(Models.Admin_OpenapifacadeManagedAgentRollbackRequest value) {this.body=value;return this;}
public AdminManagedAgentsRollbackRequestsCreateRequest withId(String value) { path.put("id", value);return this; }
public AdminManagedAgentsRollbackRequestsCreateRequest withIdempotencyKey(String value) { headers.put("Idempotency-Key", value);return this; }
}
public Response create(AdminManagedAgentsRollbackRequestsCreateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIRequestManagedAgentRollback",request,options);}
public Response create(AdminManagedAgentsRollbackRequestsCreateRequest request) throws IOException,InterruptedException {return create(request,new RequestOptions());}
}
