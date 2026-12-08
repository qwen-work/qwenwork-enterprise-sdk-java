package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AppNativeSessionsEventsResource {
protected final Client client;
public AppNativeSessionsEventsResource(Client client) {this.client=client;}
public static class AppNativeSessionsEventsListRequest extends Request {
public AppNativeSessionsEventsListRequest body(Object value) {this.body=value;return this;}
public AppNativeSessionsEventsListRequest withSessionId(String value) { path.put("session_id", value);return this; }
public AppNativeSessionsEventsListRequest withCursor(Long value) { query.put("cursor", value);return this; }
public AppNativeSessionsEventsListRequest withLimit(Long value) { query.put("limit", value);return this; }
}
public Response list(AppNativeSessionsEventsListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("list-events",request,options);}
public Response list(AppNativeSessionsEventsListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
public void iterate(AppNativeSessionsEventsListRequest request, RequestOptions options, java.util.function.Predicate<Object> consumer) throws IOException,InterruptedException {client.iterate("list-events",request,options,consumer);}
public static class AppNativeSessionsEventsStreamRequest extends Request {
public AppNativeSessionsEventsStreamRequest body(Object value) {this.body=value;return this;}
public AppNativeSessionsEventsStreamRequest withSessionId(String value) { path.put("session_id", value);return this; }
public AppNativeSessionsEventsStreamRequest withCursor(Long value) { query.put("cursor", value);return this; }
public AppNativeSessionsEventsStreamRequest withLastEventID(Long value) { headers.put("Last-Event-ID", value);return this; }
public AppNativeSessionsEventsStreamRequest withIncludeStatus(Boolean value) { query.put("include_status", value);return this; }
}
public EventStream stream(AppNativeSessionsEventsStreamRequest request, RequestOptions options) throws IOException,InterruptedException {return client.stream("stream-events",request,options);}
public EventStream stream(AppNativeSessionsEventsStreamRequest request) throws IOException,InterruptedException {return stream(request,new RequestOptions());}
}
