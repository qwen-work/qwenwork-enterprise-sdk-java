package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AppSchedulerTasksResource {
protected final Client client;
public AppSchedulerTasksResource(Client client) {this.client=client;}
public AppSchedulerTasksExecutionsResource executions() { return new AppSchedulerTasksExecutionsResource(client); }
public AppSchedulerTasksSessionsResource sessions() { return new AppSchedulerTasksSessionsResource(client); }
public static class AppSchedulerTasksListRequest extends Request {
public AppSchedulerTasksListRequest body(Object value) {this.body=value;return this;}
public AppSchedulerTasksListRequest withStatus(String value) { query.put("status", value);return this; }
public AppSchedulerTasksListRequest withSort(String value) { query.put("sort", value);return this; }
public AppSchedulerTasksListRequest withLimit(Long value) { query.put("limit", value);return this; }
public AppSchedulerTasksListRequest withOffset(Long value) { query.put("offset", value);return this; }
}
public Response list(AppSchedulerTasksListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("list-single-scheduled-tasks",request,options);}
public Response list(AppSchedulerTasksListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
public void iterate(AppSchedulerTasksListRequest request, RequestOptions options, java.util.function.Predicate<Object> consumer) throws IOException,InterruptedException {client.iterate("list-single-scheduled-tasks",request,options,consumer);}
public static class AppSchedulerTasksCreateRequest extends Request {
public AppSchedulerTasksCreateRequest body(Models.Scheduler_ScheduledTaskCreateRequest value) {this.body=value;return this;}
}
public Response create(AppSchedulerTasksCreateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("create-single-scheduled-task",request,options);}
public Response create(AppSchedulerTasksCreateRequest request) throws IOException,InterruptedException {return create(request,new RequestOptions());}
public static class AppSchedulerTasksRetrieveRequest extends Request {
public AppSchedulerTasksRetrieveRequest body(Object value) {this.body=value;return this;}
public AppSchedulerTasksRetrieveRequest withTaskId(String value) { path.put("task_id", value);return this; }
}
public Response retrieve(AppSchedulerTasksRetrieveRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("get-single-scheduled-task",request,options);}
public Response retrieve(AppSchedulerTasksRetrieveRequest request) throws IOException,InterruptedException {return retrieve(request,new RequestOptions());}
public static class AppSchedulerTasksUpdateRequest extends Request {
public AppSchedulerTasksUpdateRequest body(Models.Scheduler_TaskPatch value) {this.body=value;return this;}
public AppSchedulerTasksUpdateRequest withTaskId(String value) { path.put("task_id", value);return this; }
}
public Response update(AppSchedulerTasksUpdateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("update-scheduled-task",request,options);}
public Response update(AppSchedulerTasksUpdateRequest request) throws IOException,InterruptedException {return update(request,new RequestOptions());}
public static class AppSchedulerTasksDeleteRequest extends Request {
public AppSchedulerTasksDeleteRequest body(Object value) {this.body=value;return this;}
public AppSchedulerTasksDeleteRequest withTaskId(String value) { path.put("task_id", value);return this; }
}
public Response delete(AppSchedulerTasksDeleteRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("delete-single-scheduled-task",request,options);}
public Response delete(AppSchedulerTasksDeleteRequest request) throws IOException,InterruptedException {return delete(request,new RequestOptions());}
public static class AppSchedulerTasksPauseRequest extends Request {
public AppSchedulerTasksPauseRequest body(Object value) {this.body=value;return this;}
public AppSchedulerTasksPauseRequest withTaskId(String value) { path.put("task_id", value);return this; }
}
public Response pause(AppSchedulerTasksPauseRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("pause-single-scheduled-task",request,options);}
public Response pause(AppSchedulerTasksPauseRequest request) throws IOException,InterruptedException {return pause(request,new RequestOptions());}
public static class AppSchedulerTasksResumeRequest extends Request {
public AppSchedulerTasksResumeRequest body(Object value) {this.body=value;return this;}
public AppSchedulerTasksResumeRequest withTaskId(String value) { path.put("task_id", value);return this; }
}
public Response resume(AppSchedulerTasksResumeRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("resume-single-scheduled-task",request,options);}
public Response resume(AppSchedulerTasksResumeRequest request) throws IOException,InterruptedException {return resume(request,new RequestOptions());}
public static class AppSchedulerTasksRunOnceRequest extends Request {
public AppSchedulerTasksRunOnceRequest body(Object value) {this.body=value;return this;}
public AppSchedulerTasksRunOnceRequest withTaskId(String value) { path.put("task_id", value);return this; }
public AppSchedulerTasksRunOnceRequest withIdempotencyKey(String value) { headers.put("Idempotency-Key", value);return this; }
}
public Response runOnce(AppSchedulerTasksRunOnceRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("run-scheduled-task-once",request,options);}
public Response runOnce(AppSchedulerTasksRunOnceRequest request) throws IOException,InterruptedException {return runOnce(request,new RequestOptions());}
}
