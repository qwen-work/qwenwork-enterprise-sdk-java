package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AppNativeSessionsOutputResource {
protected final Client client;
public AppNativeSessionsOutputResource(Client client) {this.client=client;}
public static class AppNativeSessionsOutputRetrieveRequest extends Request {
public AppNativeSessionsOutputRetrieveRequest body(Object value) {this.body=value;return this;}
public AppNativeSessionsOutputRetrieveRequest withSessionId(String value) { path.put("session_id", value);return this; }
public AppNativeSessionsOutputRetrieveRequest withCursor(Long value) { query.put("cursor", value);return this; }
public AppNativeSessionsOutputRetrieveRequest withLimit(Long value) { query.put("limit", value);return this; }
}
public Response retrieve(AppNativeSessionsOutputRetrieveRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("get-session-output",request,options);}
public Response retrieve(AppNativeSessionsOutputRetrieveRequest request) throws IOException,InterruptedException {return retrieve(request,new RequestOptions());}
}
