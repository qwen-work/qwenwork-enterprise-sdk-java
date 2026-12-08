package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AppNativeSessionsPinnedResource {
protected final Client client;
public AppNativeSessionsPinnedResource(Client client) {this.client=client;}
public static class AppNativeSessionsPinnedListRequest extends Request {
public AppNativeSessionsPinnedListRequest body(Object value) {this.body=value;return this;}
public AppNativeSessionsPinnedListRequest withCursor(Long value) { query.put("cursor", value);return this; }
public AppNativeSessionsPinnedListRequest withLimit(Long value) { query.put("limit", value);return this; }
}
public Response list(AppNativeSessionsPinnedListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("list-pinned-sessions",request,options);}
public Response list(AppNativeSessionsPinnedListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
public void iterate(AppNativeSessionsPinnedListRequest request, RequestOptions options, java.util.function.Predicate<Object> consumer) throws IOException,InterruptedException {client.iterate("list-pinned-sessions",request,options,consumer);}
}
