package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AppNativeSessionsResource {
protected final Client client;
public AppNativeSessionsResource(Client client) {this.client=client;}
public AppNativeSessionsPinnedResource pinned() { return new AppNativeSessionsPinnedResource(client); }
public AppNativeSessionsRecentResource recent() { return new AppNativeSessionsRecentResource(client); }
public AppNativeSessionsSandboxesResource sandboxes() { return new AppNativeSessionsSandboxesResource(client); }
public AppNativeSessionsModesResource modes() { return new AppNativeSessionsModesResource(client); }
public AppNativeSessionsVoiceInputResource voiceInput() { return new AppNativeSessionsVoiceInputResource(client); }
public AppNativeSessionsChildrenResource children() { return new AppNativeSessionsChildrenResource(client); }
public AppNativeSessionsEventsResource events() { return new AppNativeSessionsEventsResource(client); }
public AppNativeSessionsFeedbackLogsResource feedbackLogs() { return new AppNativeSessionsFeedbackLogsResource(client); }
public AppNativeSessionsOutputResource output() { return new AppNativeSessionsOutputResource(client); }
public AppNativeSessionsPromptsResource prompts() { return new AppNativeSessionsPromptsResource(client); }
public AppNativeSessionsPromptQueueResource promptQueue() { return new AppNativeSessionsPromptQueueResource(client); }
public AppNativeSessionsQuestionsResource questions() { return new AppNativeSessionsQuestionsResource(client); }
public AppNativeSessionsTurnsResource turns() { return new AppNativeSessionsTurnsResource(client); }
public static class AppNativeSessionsListRequest extends Request {
public AppNativeSessionsListRequest body(Object value) {this.body=value;return this;}
public AppNativeSessionsListRequest withName(String value) { query.put("name", value);return this; }
public AppNativeSessionsListRequest withStatus(String value) { query.put("status", value);return this; }
public AppNativeSessionsListRequest withUpdatedSince(String value) { query.put("updated_since", value);return this; }
public AppNativeSessionsListRequest withCursor(Long value) { query.put("cursor", value);return this; }
public AppNativeSessionsListRequest withLimit(Long value) { query.put("limit", value);return this; }
}
public Response list(AppNativeSessionsListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("list-sessions",request,options);}
public Response list(AppNativeSessionsListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
public void iterate(AppNativeSessionsListRequest request, RequestOptions options, java.util.function.Predicate<Object> consumer) throws IOException,InterruptedException {client.iterate("list-sessions",request,options,consumer);}
public static class AppNativeSessionsCreateRequest extends Request {
public AppNativeSessionsCreateRequest body(Models.Sessions_CreateSessionRequest value) {this.body=value;return this;}
}
public Response create(AppNativeSessionsCreateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("create-session",request,options);}
public Response create(AppNativeSessionsCreateRequest request) throws IOException,InterruptedException {return create(request,new RequestOptions());}
public static class AppNativeSessionsRetrieveRequest extends Request {
public AppNativeSessionsRetrieveRequest body(Object value) {this.body=value;return this;}
public AppNativeSessionsRetrieveRequest withSessionId(String value) { path.put("session_id", value);return this; }
}
public Response retrieve(AppNativeSessionsRetrieveRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("get-session",request,options);}
public Response retrieve(AppNativeSessionsRetrieveRequest request) throws IOException,InterruptedException {return retrieve(request,new RequestOptions());}
public static class AppNativeSessionsUpdateRequest extends Request {
public AppNativeSessionsUpdateRequest body(Models.Sessions_RenameSessionRequest value) {this.body=value;return this;}
public AppNativeSessionsUpdateRequest withSessionId(String value) { path.put("session_id", value);return this; }
}
public Response update(AppNativeSessionsUpdateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("rename-session",request,options);}
public Response update(AppNativeSessionsUpdateRequest request) throws IOException,InterruptedException {return update(request,new RequestOptions());}
public static class AppNativeSessionsDeleteRequest extends Request {
public AppNativeSessionsDeleteRequest body(Object value) {this.body=value;return this;}
public AppNativeSessionsDeleteRequest withSessionId(String value) { path.put("session_id", value);return this; }
}
public Response delete(AppNativeSessionsDeleteRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("delete-session",request,options);}
public Response delete(AppNativeSessionsDeleteRequest request) throws IOException,InterruptedException {return delete(request,new RequestOptions());}
public static class AppNativeSessionsCancelRequest extends Request {
public AppNativeSessionsCancelRequest body(Object value) {this.body=value;return this;}
public AppNativeSessionsCancelRequest withSessionId(String value) { path.put("session_id", value);return this; }
}
public Response cancel(AppNativeSessionsCancelRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("cancel-turn",request,options);}
public Response cancel(AppNativeSessionsCancelRequest request) throws IOException,InterruptedException {return cancel(request,new RequestOptions());}
public static class AppNativeSessionsPinRequest extends Request {
public AppNativeSessionsPinRequest body(Models.Sessions_PinSessionRequest value) {this.body=value;return this;}
public AppNativeSessionsPinRequest withSessionId(String value) { path.put("session_id", value);return this; }
}
public Response pin(AppNativeSessionsPinRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("pin-session",request,options);}
public Response pin(AppNativeSessionsPinRequest request) throws IOException,InterruptedException {return pin(request,new RequestOptions());}
}
