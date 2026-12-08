package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminDirectorySyncSourcesResource {
protected final Client client;
public AdminDirectorySyncSourcesResource(Client client) {this.client=client;}
public static class AdminDirectorySyncSourcesListRequest extends Request {
public AdminDirectorySyncSourcesListRequest body(Object value) {this.body=value;return this;}
}
public Response list(AdminDirectorySyncSourcesListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIListDirectorySyncSources",request,options);}
public Response list(AdminDirectorySyncSourcesListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
public static class AdminDirectorySyncSourcesUpdateRequest extends Request {
public AdminDirectorySyncSourcesUpdateRequest body(Models.Admin_OpenapifacadeDirectorySourceWrite value) {this.body=value;return this;}
public AdminDirectorySyncSourcesUpdateRequest withSourceId(String value) { path.put("sourceId", value);return this; }
public AdminDirectorySyncSourcesUpdateRequest withIdempotencyKey(String value) { headers.put("Idempotency-Key", value);return this; }
}
public Response update(AdminDirectorySyncSourcesUpdateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIPutDirectorySyncSource",request,options);}
public Response update(AdminDirectorySyncSourcesUpdateRequest request) throws IOException,InterruptedException {return update(request,new RequestOptions());}
public static class AdminDirectorySyncSourcesDeleteRequest extends Request {
public AdminDirectorySyncSourcesDeleteRequest body(Object value) {this.body=value;return this;}
public AdminDirectorySyncSourcesDeleteRequest withSourceId(String value) { path.put("sourceId", value);return this; }
public AdminDirectorySyncSourcesDeleteRequest withIdempotencyKey(String value) { headers.put("Idempotency-Key", value);return this; }
public AdminDirectorySyncSourcesDeleteRequest withConfigRevision(Long value) { query.put("config_revision", value);return this; }
}
public Response delete(AdminDirectorySyncSourcesDeleteRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIDeleteDirectorySyncSource",request,options);}
public Response delete(AdminDirectorySyncSourcesDeleteRequest request) throws IOException,InterruptedException {return delete(request,new RequestOptions());}
}
