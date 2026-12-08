package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AppSchedulerTasksSessionsResource {
protected final Client client;
public AppSchedulerTasksSessionsResource(Client client) {this.client=client;}
public static class AppSchedulerTasksSessionsListRequest extends Request {
public AppSchedulerTasksSessionsListRequest body(Object value) {this.body=value;return this;}
public AppSchedulerTasksSessionsListRequest withTaskId(String value) { path.put("task_id", value);return this; }
public AppSchedulerTasksSessionsListRequest withLimit(Long value) { query.put("limit", value);return this; }
public AppSchedulerTasksSessionsListRequest withOffset(Long value) { query.put("offset", value);return this; }
}
public Response list(AppSchedulerTasksSessionsListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("list-scheduled-task-sessions",request,options);}
public Response list(AppSchedulerTasksSessionsListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
public void iterate(AppSchedulerTasksSessionsListRequest request, RequestOptions options, java.util.function.Predicate<Object> consumer) throws IOException,InterruptedException {client.iterate("list-scheduled-task-sessions",request,options,consumer);}
}
