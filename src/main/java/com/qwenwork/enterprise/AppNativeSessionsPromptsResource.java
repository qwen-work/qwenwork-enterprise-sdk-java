package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AppNativeSessionsPromptsResource {
protected final Client client;
public AppNativeSessionsPromptsResource(Client client) {this.client=client;}
public static class AppNativeSessionsPromptsCreateRequest extends Request {
public AppNativeSessionsPromptsCreateRequest body(Models.Sessions_PromptRequest value) {this.body=value;return this;}
public AppNativeSessionsPromptsCreateRequest withSessionId(String value) { path.put("session_id", value);return this; }
}
public Response create(AppNativeSessionsPromptsCreateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("send-prompt",request,options);}
public Response create(AppNativeSessionsPromptsCreateRequest request) throws IOException,InterruptedException {return create(request,new RequestOptions());}
}
