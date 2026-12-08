package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminForceLogoutTasksCancellationsResource {
protected final Client client;
public AdminForceLogoutTasksCancellationsResource(Client client) {this.client=client;}
public static class AdminForceLogoutTasksCancellationsCreateRequest extends Request {
public AdminForceLogoutTasksCancellationsCreateRequest body(Models.Admin_OpenapifacadeForceLogoutTaskCancel value) {this.body=value;return this;}
public AdminForceLogoutTasksCancellationsCreateRequest withTaskId(String value) { path.put("taskId", value);return this; }
public AdminForceLogoutTasksCancellationsCreateRequest withIdempotencyKey(String value) { headers.put("Idempotency-Key", value);return this; }
}
public Response create(AdminForceLogoutTasksCancellationsCreateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPICancelForceLogoutTask",request,options);}
public Response create(AdminForceLogoutTasksCancellationsCreateRequest request) throws IOException,InterruptedException {return create(request,new RequestOptions());}
}
