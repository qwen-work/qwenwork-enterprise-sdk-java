package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AppNativeSessionsModesResource {
protected final Client client;
public AppNativeSessionsModesResource(Client client) {this.client=client;}
public static class AppNativeSessionsModesListRequest extends Request {
public AppNativeSessionsModesListRequest body(Object value) {this.body=value;return this;}
public AppNativeSessionsModesListRequest withAcceptLanguage(String value) { headers.put("Accept-Language", value);return this; }
}
public Response list(AppNativeSessionsModesListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("list-modes",request,options);}
public Response list(AppNativeSessionsModesListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
}
