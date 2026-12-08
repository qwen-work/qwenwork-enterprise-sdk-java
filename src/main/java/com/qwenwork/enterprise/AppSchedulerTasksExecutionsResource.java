package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AppSchedulerTasksExecutionsResource {
protected final Client client;
public AppSchedulerTasksExecutionsResource(Client client) {this.client=client;}
public static class AppSchedulerTasksExecutionsListRequest extends Request {
public AppSchedulerTasksExecutionsListRequest body(Object value) {this.body=value;return this;}
public AppSchedulerTasksExecutionsListRequest withTaskId(String value) { path.put("task_id", value);return this; }
public AppSchedulerTasksExecutionsListRequest withLimit(Long value) { query.put("limit", value);return this; }
public AppSchedulerTasksExecutionsListRequest withOffset(Long value) { query.put("offset", value);return this; }
}
public Response list(AppSchedulerTasksExecutionsListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("list-single-scheduled-task-executions",request,options);}
public Response list(AppSchedulerTasksExecutionsListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
public void iterate(AppSchedulerTasksExecutionsListRequest request, RequestOptions options, java.util.function.Predicate<Object> consumer) throws IOException,InterruptedException {client.iterate("list-single-scheduled-task-executions",request,options,consumer);}
}
