package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AppFeedbackResource {
protected final Client client;
public AppFeedbackResource(Client client) {this.client=client;}
public AppFeedbackHistoryResource history() { return new AppFeedbackHistoryResource(client); }
public AppFeedbackImagesResource images() { return new AppFeedbackImagesResource(client); }
public static class AppFeedbackCreateRequest extends Request {
public AppFeedbackCreateRequest body(java.util.Map<String,Object> value) {this.body=value;return this;}
public AppFeedbackCreateRequest withXQwenWorkCSRF(String value) { headers.put("X-QwenWork-CSRF", value);return this; }
}
public Response create(AppFeedbackCreateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("appCreateFeedback",request,options);}
public Response create(AppFeedbackCreateRequest request) throws IOException,InterruptedException {return create(request,new RequestOptions());}
}
