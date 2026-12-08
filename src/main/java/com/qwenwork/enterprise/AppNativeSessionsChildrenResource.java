package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AppNativeSessionsChildrenResource {
protected final Client client;
public AppNativeSessionsChildrenResource(Client client) {this.client=client;}
public static class AppNativeSessionsChildrenListRequest extends Request {
public AppNativeSessionsChildrenListRequest body(Object value) {this.body=value;return this;}
public AppNativeSessionsChildrenListRequest withSessionId(String value) { path.put("session_id", value);return this; }
public AppNativeSessionsChildrenListRequest withCursor(Long value) { query.put("cursor", value);return this; }
public AppNativeSessionsChildrenListRequest withLimit(Long value) { query.put("limit", value);return this; }
}
public Response list(AppNativeSessionsChildrenListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("list-child-sessions",request,options);}
public Response list(AppNativeSessionsChildrenListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
public void iterate(AppNativeSessionsChildrenListRequest request, RequestOptions options, java.util.function.Predicate<Object> consumer) throws IOException,InterruptedException {client.iterate("list-child-sessions",request,options,consumer);}
}
