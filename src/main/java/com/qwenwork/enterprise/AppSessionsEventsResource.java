package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AppSessionsEventsResource {
protected final Client client;
public AppSessionsEventsResource(Client client) {this.client=client;}
public static class AppSessionsEventsListRequest extends Request {
public AppSessionsEventsListRequest body(Object value) {this.body=value;return this;}
public AppSessionsEventsListRequest withLimit(Long value) { query.put("limit", value);return this; }
public AppSessionsEventsListRequest withPage(String value) { query.put("page", value);return this; }
public AppSessionsEventsListRequest withOrder(String value) { query.put("order", value);return this; }
public AppSessionsEventsListRequest withAnthropicVersion(String value) { headers.put("anthropic-version", value);return this; }
public AppSessionsEventsListRequest withAnthropicBeta(String value) { headers.put("anthropic-beta", value);return this; }
public AppSessionsEventsListRequest withSessionId(String value) { path.put("session_id", value);return this; }
}
public Response list(AppSessionsEventsListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("appClaudeListEvents",request,options);}
public Response list(AppSessionsEventsListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
public void iterate(AppSessionsEventsListRequest request, RequestOptions options, java.util.function.Predicate<Object> consumer) throws IOException,InterruptedException {client.iterate("appClaudeListEvents",request,options,consumer);}
public static class AppSessionsEventsSendRequest extends Request {
public AppSessionsEventsSendRequest body(Models.ManagedSessions_SendRequest value) {this.body=value;return this;}
public AppSessionsEventsSendRequest withAnthropicVersion(String value) { headers.put("anthropic-version", value);return this; }
public AppSessionsEventsSendRequest withAnthropicBeta(String value) { headers.put("anthropic-beta", value);return this; }
public AppSessionsEventsSendRequest withSessionId(String value) { path.put("session_id", value);return this; }
}
public Response send(AppSessionsEventsSendRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("appClaudeSendEvents",request,options);}
public Response send(AppSessionsEventsSendRequest request) throws IOException,InterruptedException {return send(request,new RequestOptions());}
public static class AppSessionsEventsStreamRequest extends Request {
public AppSessionsEventsStreamRequest body(Object value) {this.body=value;return this;}
public AppSessionsEventsStreamRequest withPage(String value) { query.put("page", value);return this; }
public AppSessionsEventsStreamRequest withLastEventID(String value) { headers.put("Last-Event-ID", value);return this; }
public AppSessionsEventsStreamRequest withAnthropicVersion(String value) { headers.put("anthropic-version", value);return this; }
public AppSessionsEventsStreamRequest withAnthropicBeta(String value) { headers.put("anthropic-beta", value);return this; }
public AppSessionsEventsStreamRequest withSessionId(String value) { path.put("session_id", value);return this; }
}
public EventStream stream(AppSessionsEventsStreamRequest request, RequestOptions options) throws IOException,InterruptedException {return client.stream("appClaudeStreamEvents",request,options);}
public EventStream stream(AppSessionsEventsStreamRequest request) throws IOException,InterruptedException {return stream(request,new RequestOptions());}
}
