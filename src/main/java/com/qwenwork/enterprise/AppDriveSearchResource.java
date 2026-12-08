package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AppDriveSearchResource {
protected final Client client;
public AppDriveSearchResource(Client client) {this.client=client;}
public static class AppDriveSearchListRequest extends Request {
public AppDriveSearchListRequest body(Object value) {this.body=value;return this;}
public AppDriveSearchListRequest withQ(String value) { query.put("q", value);return this; }
public AppDriveSearchListRequest withQType(String value) { query.put("q_type", value);return this; }
public AppDriveSearchListRequest withFileType(String value) { query.put("file_type", value);return this; }
public AppDriveSearchListRequest withLimit(Long value) { query.put("limit", value);return this; }
public AppDriveSearchListRequest withOffset(Long value) { query.put("offset", value);return this; }
}
public Response list(AppDriveSearchListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("app-get-search",request,options);}
public Response list(AppDriveSearchListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
public void iterate(AppDriveSearchListRequest request, RequestOptions options, java.util.function.Predicate<Object> consumer) throws IOException,InterruptedException {client.iterate("app-get-search",request,options,consumer);}
public static class AppDriveSearchHeadRequest extends Request {
public AppDriveSearchHeadRequest body(Object value) {this.body=value;return this;}
public AppDriveSearchHeadRequest withQ(String value) { query.put("q", value);return this; }
public AppDriveSearchHeadRequest withQType(String value) { query.put("q_type", value);return this; }
public AppDriveSearchHeadRequest withFileType(String value) { query.put("file_type", value);return this; }
public AppDriveSearchHeadRequest withLimit(Long value) { query.put("limit", value);return this; }
public AppDriveSearchHeadRequest withOffset(Long value) { query.put("offset", value);return this; }
}
public Response head(AppDriveSearchHeadRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("app-head-search",request,options);}
public Response head(AppDriveSearchHeadRequest request) throws IOException,InterruptedException {return head(request,new RequestOptions());}
}
