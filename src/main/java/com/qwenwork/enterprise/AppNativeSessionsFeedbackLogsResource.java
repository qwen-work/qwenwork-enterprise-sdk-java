package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AppNativeSessionsFeedbackLogsResource {
protected final Client client;
public AppNativeSessionsFeedbackLogsResource(Client client) {this.client=client;}
public static class AppNativeSessionsFeedbackLogsCreateRequest extends Request {
public AppNativeSessionsFeedbackLogsCreateRequest body(Object value) {this.body=value;return this;}
public AppNativeSessionsFeedbackLogsCreateRequest withSessionId(String value) { path.put("session_id", value);return this; }
}
public Response create(AppNativeSessionsFeedbackLogsCreateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("collect-feedback-logs",request,options);}
public Response create(AppNativeSessionsFeedbackLogsCreateRequest request) throws IOException,InterruptedException {return create(request,new RequestOptions());}
}
