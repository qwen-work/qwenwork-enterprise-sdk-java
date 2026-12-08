package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AppSchedulerSessionGroupsSessionsResource {
protected final Client client;
public AppSchedulerSessionGroupsSessionsResource(Client client) {this.client=client;}
public static class AppSchedulerSessionGroupsSessionsListRequest extends Request {
public AppSchedulerSessionGroupsSessionsListRequest body(Object value) {this.body=value;return this;}
public AppSchedulerSessionGroupsSessionsListRequest withTaskId(String value) { path.put("task_id", value);return this; }
public AppSchedulerSessionGroupsSessionsListRequest withLimit(Long value) { query.put("limit", value);return this; }
public AppSchedulerSessionGroupsSessionsListRequest withOffset(Long value) { query.put("offset", value);return this; }
}
public Response list(AppSchedulerSessionGroupsSessionsListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("list-scheduled-session-group-items",request,options);}
public Response list(AppSchedulerSessionGroupsSessionsListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
public void iterate(AppSchedulerSessionGroupsSessionsListRequest request, RequestOptions options, java.util.function.Predicate<Object> consumer) throws IOException,InterruptedException {client.iterate("list-scheduled-session-group-items",request,options,consumer);}
}
