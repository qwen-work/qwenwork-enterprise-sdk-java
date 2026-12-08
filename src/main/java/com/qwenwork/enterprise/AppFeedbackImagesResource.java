package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AppFeedbackImagesResource {
protected final Client client;
public AppFeedbackImagesResource(Client client) {this.client=client;}
public static class AppFeedbackImagesUploadRequest extends Request {
public AppFeedbackImagesUploadRequest body(java.util.Map<String,Object> value) {this.body=value;return this;}
public AppFeedbackImagesUploadRequest withXQwenWorkCSRF(String value) { headers.put("X-QwenWork-CSRF", value);return this; }
}
public Response upload(AppFeedbackImagesUploadRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("appUploadFeedbackImages",request,options);}
public Response upload(AppFeedbackImagesUploadRequest request) throws IOException,InterruptedException {return upload(request,new RequestOptions());}
}
