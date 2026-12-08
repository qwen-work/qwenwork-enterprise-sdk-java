package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminForceLogoutTasksExecutionUsersResource {
protected final Client client;
public AdminForceLogoutTasksExecutionUsersResource(Client client) {this.client=client;}
public AdminForceLogoutTasksExecutionUsersExportResource export() { return new AdminForceLogoutTasksExecutionUsersExportResource(client); }
public static class AdminForceLogoutTasksExecutionUsersListRequest extends Request {
public AdminForceLogoutTasksExecutionUsersListRequest body(Object value) {this.body=value;return this;}
public AdminForceLogoutTasksExecutionUsersListRequest withTaskId(String value) { path.put("taskId", value);return this; }
public AdminForceLogoutTasksExecutionUsersListRequest withKeyword(String value) { query.put("keyword", value);return this; }
}
public Response list(AdminForceLogoutTasksExecutionUsersListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIListForceLogoutTaskExecutionUsers",request,options);}
public Response list(AdminForceLogoutTasksExecutionUsersListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
}
