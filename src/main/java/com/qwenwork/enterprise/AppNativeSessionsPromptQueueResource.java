package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AppNativeSessionsPromptQueueResource {
protected final Client client;
public AppNativeSessionsPromptQueueResource(Client client) {this.client=client;}
public static class AppNativeSessionsPromptQueueListRequest extends Request {
public AppNativeSessionsPromptQueueListRequest body(Object value) {this.body=value;return this;}
public AppNativeSessionsPromptQueueListRequest withSessionId(String value) { path.put("session_id", value);return this; }
}
public Response list(AppNativeSessionsPromptQueueListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("list-prompt-queue",request,options);}
public Response list(AppNativeSessionsPromptQueueListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
public static class AppNativeSessionsPromptQueueUpdateRequest extends Request {
public AppNativeSessionsPromptQueueUpdateRequest body(Models.Sessions_PromptRequest value) {this.body=value;return this;}
public AppNativeSessionsPromptQueueUpdateRequest withSessionId(String value) { path.put("session_id", value);return this; }
public AppNativeSessionsPromptQueueUpdateRequest withPromptId(String value) { path.put("prompt_id", value);return this; }
}
public Response update(AppNativeSessionsPromptQueueUpdateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("edit-queued-prompt",request,options);}
public Response update(AppNativeSessionsPromptQueueUpdateRequest request) throws IOException,InterruptedException {return update(request,new RequestOptions());}
public static class AppNativeSessionsPromptQueueDeleteRequest extends Request {
public AppNativeSessionsPromptQueueDeleteRequest body(Object value) {this.body=value;return this;}
public AppNativeSessionsPromptQueueDeleteRequest withSessionId(String value) { path.put("session_id", value);return this; }
public AppNativeSessionsPromptQueueDeleteRequest withPromptId(String value) { path.put("prompt_id", value);return this; }
}
public Response delete(AppNativeSessionsPromptQueueDeleteRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("remove-queued-prompt",request,options);}
public Response delete(AppNativeSessionsPromptQueueDeleteRequest request) throws IOException,InterruptedException {return delete(request,new RequestOptions());}
}
