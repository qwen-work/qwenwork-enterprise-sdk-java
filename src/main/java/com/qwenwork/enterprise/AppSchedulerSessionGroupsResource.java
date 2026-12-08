package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AppSchedulerSessionGroupsResource {
protected final Client client;
public AppSchedulerSessionGroupsResource(Client client) {this.client=client;}
public AppSchedulerSessionGroupsSessionsResource sessions() { return new AppSchedulerSessionGroupsSessionsResource(client); }
public static class AppSchedulerSessionGroupsListRequest extends Request {
public AppSchedulerSessionGroupsListRequest body(Object value) {this.body=value;return this;}
public AppSchedulerSessionGroupsListRequest withLimit(Long value) { query.put("limit", value);return this; }
public AppSchedulerSessionGroupsListRequest withOffset(Long value) { query.put("offset", value);return this; }
}
public Response list(AppSchedulerSessionGroupsListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("list-scheduled-session-groups",request,options);}
public Response list(AppSchedulerSessionGroupsListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
public void iterate(AppSchedulerSessionGroupsListRequest request, RequestOptions options, java.util.function.Predicate<Object> consumer) throws IOException,InterruptedException {client.iterate("list-scheduled-session-groups",request,options,consumer);}
public static class AppSchedulerSessionGroupsDeleteRequest extends Request {
public AppSchedulerSessionGroupsDeleteRequest body(Object value) {this.body=value;return this;}
public AppSchedulerSessionGroupsDeleteRequest withTaskId(String value) { path.put("task_id", value);return this; }
}
public Response delete(AppSchedulerSessionGroupsDeleteRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("delete-scheduled-session-group",request,options);}
public Response delete(AppSchedulerSessionGroupsDeleteRequest request) throws IOException,InterruptedException {return delete(request,new RequestOptions());}
}
