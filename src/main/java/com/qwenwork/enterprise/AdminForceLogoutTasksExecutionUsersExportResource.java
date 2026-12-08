package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminForceLogoutTasksExecutionUsersExportResource {
protected final Client client;
public AdminForceLogoutTasksExecutionUsersExportResource(Client client) {this.client=client;}
public static class AdminForceLogoutTasksExecutionUsersExportRetrieveRequest extends Request {
public AdminForceLogoutTasksExecutionUsersExportRetrieveRequest body(Object value) {this.body=value;return this;}
public AdminForceLogoutTasksExecutionUsersExportRetrieveRequest withTaskId(String value) { path.put("taskId", value);return this; }
public AdminForceLogoutTasksExecutionUsersExportRetrieveRequest withKeyword(String value) { query.put("keyword", value);return this; }
}
public Response retrieve(AdminForceLogoutTasksExecutionUsersExportRetrieveRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIExportForceLogoutTaskExecutionUsers",request,options);}
public Response retrieve(AdminForceLogoutTasksExecutionUsersExportRetrieveRequest request) throws IOException,InterruptedException {return retrieve(request,new RequestOptions());}
}
