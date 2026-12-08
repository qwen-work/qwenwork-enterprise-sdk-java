package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminForceLogoutTasksResource {
protected final Client client;
public AdminForceLogoutTasksResource(Client client) {this.client=client;}
public AdminForceLogoutTasksCancellationsResource cancellations() { return new AdminForceLogoutTasksCancellationsResource(client); }
public AdminForceLogoutTasksExecutionUsersResource executionUsers() { return new AdminForceLogoutTasksExecutionUsersResource(client); }
public static class AdminForceLogoutTasksListRequest extends Request {
public AdminForceLogoutTasksListRequest body(Object value) {this.body=value;return this;}
public AdminForceLogoutTasksListRequest withKeyword(String value) { query.put("keyword", value);return this; }
public AdminForceLogoutTasksListRequest withStatus(String value) { query.put("status", value);return this; }
public AdminForceLogoutTasksListRequest withCreatedFrom(String value) { query.put("created_from", value);return this; }
public AdminForceLogoutTasksListRequest withCreatedTo(String value) { query.put("created_to", value);return this; }
public AdminForceLogoutTasksListRequest withPage(Long value) { query.put("page", value);return this; }
public AdminForceLogoutTasksListRequest withPageSize(Long value) { query.put("page_size", value);return this; }
}
public Response list(AdminForceLogoutTasksListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIListForceLogoutTasks",request,options);}
public Response list(AdminForceLogoutTasksListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
public void iterate(AdminForceLogoutTasksListRequest request, RequestOptions options, java.util.function.Predicate<Object> consumer) throws IOException,InterruptedException {client.iterate("openAPIListForceLogoutTasks",request,options,consumer);}
public static class AdminForceLogoutTasksCreateRequest extends Request {
public AdminForceLogoutTasksCreateRequest body(Models.Admin_OpenapifacadeForceLogoutTaskCreate value) {this.body=value;return this;}
public AdminForceLogoutTasksCreateRequest withIdempotencyKey(String value) { headers.put("Idempotency-Key", value);return this; }
}
public Response create(AdminForceLogoutTasksCreateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPICreateForceLogoutTask",request,options);}
public Response create(AdminForceLogoutTasksCreateRequest request) throws IOException,InterruptedException {return create(request,new RequestOptions());}
public static class AdminForceLogoutTasksRetrieveRequest extends Request {
public AdminForceLogoutTasksRetrieveRequest body(Object value) {this.body=value;return this;}
public AdminForceLogoutTasksRetrieveRequest withTaskId(String value) { path.put("taskId", value);return this; }
}
public Response retrieve(AdminForceLogoutTasksRetrieveRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIGetForceLogoutTask",request,options);}
public Response retrieve(AdminForceLogoutTasksRetrieveRequest request) throws IOException,InterruptedException {return retrieve(request,new RequestOptions());}
public static class AdminForceLogoutTasksUpdateRequest extends Request {
public AdminForceLogoutTasksUpdateRequest body(Models.Admin_OpenapifacadeForceLogoutTaskUpdate value) {this.body=value;return this;}
public AdminForceLogoutTasksUpdateRequest withTaskId(String value) { path.put("taskId", value);return this; }
}
public Response update(AdminForceLogoutTasksUpdateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIUpdateForceLogoutTask",request,options);}
public Response update(AdminForceLogoutTasksUpdateRequest request) throws IOException,InterruptedException {return update(request,new RequestOptions());}
}
