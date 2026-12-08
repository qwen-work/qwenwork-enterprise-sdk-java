package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminClientFeedbackReadResource {
protected final Client client;
public AdminClientFeedbackReadResource(Client client) {this.client=client;}
public static class AdminClientFeedbackReadCreateRequest extends Request {
public AdminClientFeedbackReadCreateRequest body(Object value) {this.body=value;return this;}
public AdminClientFeedbackReadCreateRequest withFeedbackId(String value) { path.put("feedback_id", value);return this; }
}
public Response create(AdminClientFeedbackReadCreateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIReadFeedback",request,options);}
public Response create(AdminClientFeedbackReadCreateRequest request) throws IOException,InterruptedException {return create(request,new RequestOptions());}
}
