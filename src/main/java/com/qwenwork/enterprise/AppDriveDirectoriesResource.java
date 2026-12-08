package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AppDriveDirectoriesResource {
protected final Client client;
public AppDriveDirectoriesResource(Client client) {this.client=client;}
public static class AppDriveDirectoriesListRequest extends Request {
public AppDriveDirectoriesListRequest body(Object value) {this.body=value;return this;}
public AppDriveDirectoriesListRequest withFileId(String value) { query.put("file_id", value);return this; }
public AppDriveDirectoriesListRequest withLimit(Long value) { query.put("limit", value);return this; }
public AppDriveDirectoriesListRequest withOffset(Long value) { query.put("offset", value);return this; }
}
public Response list(AppDriveDirectoriesListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("app-get-directories",request,options);}
public Response list(AppDriveDirectoriesListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
public void iterate(AppDriveDirectoriesListRequest request, RequestOptions options, java.util.function.Predicate<Object> consumer) throws IOException,InterruptedException {client.iterate("app-get-directories",request,options,consumer);}
public static class AppDriveDirectoriesRetrieveRequest extends Request {
public AppDriveDirectoriesRetrieveRequest body(Object value) {this.body=value;return this;}
public AppDriveDirectoriesRetrieveRequest withPath(String value) { path.put("path", value);return this; }
public AppDriveDirectoriesRetrieveRequest withLimit(Long value) { query.put("limit", value);return this; }
public AppDriveDirectoriesRetrieveRequest withOffset(Long value) { query.put("offset", value);return this; }
public AppDriveDirectoriesRetrieveRequest withSort(String value) { query.put("sort", value);return this; }
public AppDriveDirectoriesRetrieveRequest withOrder(String value) { query.put("order", value);return this; }
public AppDriveDirectoriesRetrieveRequest withInclude(String value) { query.put("include", value);return this; }
}
public Response retrieve(AppDriveDirectoriesRetrieveRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("app-get-directories-path",request,options);}
public Response retrieve(AppDriveDirectoriesRetrieveRequest request) throws IOException,InterruptedException {return retrieve(request,new RequestOptions());}
public static class AppDriveDirectoriesHeadRequest extends Request {
public AppDriveDirectoriesHeadRequest body(Object value) {this.body=value;return this;}
public AppDriveDirectoriesHeadRequest withPath(String value) { path.put("path", value);return this; }
public AppDriveDirectoriesHeadRequest withLimit(Long value) { query.put("limit", value);return this; }
public AppDriveDirectoriesHeadRequest withOffset(Long value) { query.put("offset", value);return this; }
public AppDriveDirectoriesHeadRequest withSort(String value) { query.put("sort", value);return this; }
public AppDriveDirectoriesHeadRequest withOrder(String value) { query.put("order", value);return this; }
public AppDriveDirectoriesHeadRequest withInclude(String value) { query.put("include", value);return this; }
}
public Response head(AppDriveDirectoriesHeadRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("app-head-directories-path",request,options);}
public Response head(AppDriveDirectoriesHeadRequest request) throws IOException,InterruptedException {return head(request,new RequestOptions());}
public static class AppDriveDirectoriesUpdateRequest extends Request {
public AppDriveDirectoriesUpdateRequest body(java.util.Map<String,Object> value) {this.body=value;return this;}
public AppDriveDirectoriesUpdateRequest withPath(String value) { path.put("path", value);return this; }
public AppDriveDirectoriesUpdateRequest withXQwenWorkCSRF(String value) { headers.put("X-QwenWork-CSRF", value);return this; }
}
public Response update(AppDriveDirectoriesUpdateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("app-post-directories-path",request,options);}
public Response update(AppDriveDirectoriesUpdateRequest request) throws IOException,InterruptedException {return update(request,new RequestOptions());}
}
