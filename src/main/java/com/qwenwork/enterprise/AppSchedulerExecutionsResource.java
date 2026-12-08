package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AppSchedulerExecutionsResource {
protected final Client client;
public AppSchedulerExecutionsResource(Client client) {this.client=client;}
public static class AppSchedulerExecutionsListRequest extends Request {
public AppSchedulerExecutionsListRequest body(Object value) {this.body=value;return this;}
public AppSchedulerExecutionsListRequest withLimit(Long value) { query.put("limit", value);return this; }
public AppSchedulerExecutionsListRequest withOffset(Long value) { query.put("offset", value);return this; }
public AppSchedulerExecutionsListRequest withTaskId(String value) { query.put("task_id", value);return this; }
public AppSchedulerExecutionsListRequest withFrom(String value) { query.put("from", value);return this; }
public AppSchedulerExecutionsListRequest withTo(String value) { query.put("to", value);return this; }
public AppSchedulerExecutionsListRequest withStatus(String value) { query.put("status", value);return this; }
public AppSchedulerExecutionsListRequest withRunType(String value) { query.put("run_type", value);return this; }
}
public Response list(AppSchedulerExecutionsListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("list-scheduled-executions",request,options);}
public Response list(AppSchedulerExecutionsListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
public void iterate(AppSchedulerExecutionsListRequest request, RequestOptions options, java.util.function.Predicate<Object> consumer) throws IOException,InterruptedException {client.iterate("list-scheduled-executions",request,options,consumer);}
public static class AppSchedulerExecutionsRerunRequest extends Request {
public AppSchedulerExecutionsRerunRequest body(Models.Scheduler_RerunBody value) {this.body=value;return this;}
public AppSchedulerExecutionsRerunRequest withExecutionId(String value) { path.put("execution_id", value);return this; }
public AppSchedulerExecutionsRerunRequest withIdempotencyKey(String value) { headers.put("Idempotency-Key", value);return this; }
}
public Response rerun(AppSchedulerExecutionsRerunRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("rerun-scheduled-execution",request,options);}
public Response rerun(AppSchedulerExecutionsRerunRequest request) throws IOException,InterruptedException {return rerun(request,new RequestOptions());}
}
