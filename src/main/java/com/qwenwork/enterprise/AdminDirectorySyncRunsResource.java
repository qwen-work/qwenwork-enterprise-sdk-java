package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminDirectorySyncRunsResource {
protected final Client client;
public AdminDirectorySyncRunsResource(Client client) {this.client=client;}
public static class AdminDirectorySyncRunsCreateRequest extends Request {
public AdminDirectorySyncRunsCreateRequest body(Models.Admin_OpenapifacadeDirectorySyncRunCreate value) {this.body=value;return this;}
public AdminDirectorySyncRunsCreateRequest withIdempotencyKey(String value) { headers.put("Idempotency-Key", value);return this; }
}
public Response create(AdminDirectorySyncRunsCreateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIRunDirectorySync",request,options);}
public Response create(AdminDirectorySyncRunsCreateRequest request) throws IOException,InterruptedException {return create(request,new RequestOptions());}
public static class AdminDirectorySyncRunsRetrieveRequest extends Request {
public AdminDirectorySyncRunsRetrieveRequest body(Object value) {this.body=value;return this;}
public AdminDirectorySyncRunsRetrieveRequest withRunId(String value) { path.put("runId", value);return this; }
}
public Response retrieve(AdminDirectorySyncRunsRetrieveRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIGetDirectorySyncRun",request,options);}
public Response retrieve(AdminDirectorySyncRunsRetrieveRequest request) throws IOException,InterruptedException {return retrieve(request,new RequestOptions());}
}
