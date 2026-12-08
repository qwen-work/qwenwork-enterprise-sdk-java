package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminSensitiveWordLibrariesResource {
protected final Client client;
public AdminSensitiveWordLibrariesResource(Client client) {this.client=client;}
public AdminSensitiveWordLibrariesTestResource test() { return new AdminSensitiveWordLibrariesTestResource(client); }
public static class AdminSensitiveWordLibrariesListRequest extends Request {
public AdminSensitiveWordLibrariesListRequest body(Object value) {this.body=value;return this;}
public AdminSensitiveWordLibrariesListRequest withPage(Long value) { query.put("page", value);return this; }
public AdminSensitiveWordLibrariesListRequest withPageSize(Long value) { query.put("page_size", value);return this; }
public AdminSensitiveWordLibrariesListRequest withKeyword(String value) { query.put("keyword", value);return this; }
public AdminSensitiveWordLibrariesListRequest withIncludeKeywords(Boolean value) { query.put("include_keywords", value);return this; }
}
public Response list(AdminSensitiveWordLibrariesListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIListSensitiveWordLibraries",request,options);}
public Response list(AdminSensitiveWordLibrariesListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
public void iterate(AdminSensitiveWordLibrariesListRequest request, RequestOptions options, java.util.function.Predicate<Object> consumer) throws IOException,InterruptedException {client.iterate("openAPIListSensitiveWordLibraries",request,options,consumer);}
public static class AdminSensitiveWordLibrariesCreateRequest extends Request {
public AdminSensitiveWordLibrariesCreateRequest body(Models.Admin_OpenapifacadeSensitiveWordLibraryCreate value) {this.body=value;return this;}
public AdminSensitiveWordLibrariesCreateRequest withIdempotencyKey(String value) { headers.put("Idempotency-Key", value);return this; }
}
public Response create(AdminSensitiveWordLibrariesCreateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPICreateSensitiveWordLibrary",request,options);}
public Response create(AdminSensitiveWordLibrariesCreateRequest request) throws IOException,InterruptedException {return create(request,new RequestOptions());}
public static class AdminSensitiveWordLibrariesUpdateRequest extends Request {
public AdminSensitiveWordLibrariesUpdateRequest body(Models.Admin_OpenapifacadeSensitiveWordLibraryUpdate value) {this.body=value;return this;}
public AdminSensitiveWordLibrariesUpdateRequest withLibraryId(String value) { path.put("libraryId", value);return this; }
}
public Response update(AdminSensitiveWordLibrariesUpdateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIUpdateSensitiveWordLibrary",request,options);}
public Response update(AdminSensitiveWordLibrariesUpdateRequest request) throws IOException,InterruptedException {return update(request,new RequestOptions());}
public static class AdminSensitiveWordLibrariesDeleteRequest extends Request {
public AdminSensitiveWordLibrariesDeleteRequest body(Object value) {this.body=value;return this;}
public AdminSensitiveWordLibrariesDeleteRequest withLibraryId(String value) { path.put("libraryId", value);return this; }
}
public Response delete(AdminSensitiveWordLibrariesDeleteRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIDeleteSensitiveWordLibrary",request,options);}
public Response delete(AdminSensitiveWordLibrariesDeleteRequest request) throws IOException,InterruptedException {return delete(request,new RequestOptions());}
}
