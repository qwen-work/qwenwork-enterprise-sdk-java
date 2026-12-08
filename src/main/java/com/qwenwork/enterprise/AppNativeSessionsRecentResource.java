package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AppNativeSessionsRecentResource {
protected final Client client;
public AppNativeSessionsRecentResource(Client client) {this.client=client;}
public static class AppNativeSessionsRecentListRequest extends Request {
public AppNativeSessionsRecentListRequest body(Object value) {this.body=value;return this;}
public AppNativeSessionsRecentListRequest withCursor(Long value) { query.put("cursor", value);return this; }
public AppNativeSessionsRecentListRequest withLimit(Long value) { query.put("limit", value);return this; }
}
public Response list(AppNativeSessionsRecentListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("list-recent-sessions",request,options);}
public Response list(AppNativeSessionsRecentListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
public void iterate(AppNativeSessionsRecentListRequest request, RequestOptions options, java.util.function.Predicate<Object> consumer) throws IOException,InterruptedException {client.iterate("list-recent-sessions",request,options,consumer);}
}
