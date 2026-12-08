package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AppNativeSessionsTurnsResource {
protected final Client client;
public AppNativeSessionsTurnsResource(Client client) {this.client=client;}
public static class AppNativeSessionsTurnsListRequest extends Request {
public AppNativeSessionsTurnsListRequest body(Object value) {this.body=value;return this;}
public AppNativeSessionsTurnsListRequest withSessionId(String value) { path.put("session_id", value);return this; }
public AppNativeSessionsTurnsListRequest withCursor(Long value) { query.put("cursor", value);return this; }
public AppNativeSessionsTurnsListRequest withLimit(Long value) { query.put("limit", value);return this; }
}
public Response list(AppNativeSessionsTurnsListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("list-turns",request,options);}
public Response list(AppNativeSessionsTurnsListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
public void iterate(AppNativeSessionsTurnsListRequest request, RequestOptions options, java.util.function.Predicate<Object> consumer) throws IOException,InterruptedException {client.iterate("list-turns",request,options,consumer);}
public static class AppNativeSessionsTurnsRetrieveRequest extends Request {
public AppNativeSessionsTurnsRetrieveRequest body(Object value) {this.body=value;return this;}
public AppNativeSessionsTurnsRetrieveRequest withSessionId(String value) { path.put("session_id", value);return this; }
public AppNativeSessionsTurnsRetrieveRequest withTurnId(String value) { path.put("turn_id", value);return this; }
}
public Response retrieve(AppNativeSessionsTurnsRetrieveRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("get-turn",request,options);}
public Response retrieve(AppNativeSessionsTurnsRetrieveRequest request) throws IOException,InterruptedException {return retrieve(request,new RequestOptions());}
}
