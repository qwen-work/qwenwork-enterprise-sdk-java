package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AppDriveFilesResource {
protected final Client client;
public AppDriveFilesResource(Client client) {this.client=client;}
public static class AppDriveFilesRetrieveRequest extends Request {
public AppDriveFilesRetrieveRequest body(Object value) {this.body=value;return this;}
public AppDriveFilesRetrieveRequest withFileId(String value) { query.put("file_id", value);return this; }
public AppDriveFilesRetrieveRequest withPath(String value) { query.put("path", value);return this; }
public AppDriveFilesRetrieveRequest withIncludeIdentity(Boolean value) { query.put("include_identity", value);return this; }
public AppDriveFilesRetrieveRequest withMode(String value) { query.put("mode", value);return this; }
public AppDriveFilesRetrieveRequest withSize(String value) { query.put("size", value);return this; }
}
public Response retrieve(AppDriveFilesRetrieveRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("appGetDriveFile",request,options);}
public Response retrieve(AppDriveFilesRetrieveRequest request) throws IOException,InterruptedException {return retrieve(request,new RequestOptions());}
public static class AppDriveFilesHeadRequest extends Request {
public AppDriveFilesHeadRequest body(Object value) {this.body=value;return this;}
public AppDriveFilesHeadRequest withFileId(String value) { query.put("file_id", value);return this; }
public AppDriveFilesHeadRequest withPath(String value) { query.put("path", value);return this; }
public AppDriveFilesHeadRequest withMode(String value) { query.put("mode", value);return this; }
public AppDriveFilesHeadRequest withSize(String value) { query.put("size", value);return this; }
}
public Response head(AppDriveFilesHeadRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("app-head-files",request,options);}
public Response head(AppDriveFilesHeadRequest request) throws IOException,InterruptedException {return head(request,new RequestOptions());}
public static class AppDriveFilesUpdateRequest extends Request {
public AppDriveFilesUpdateRequest body(java.util.Map<String,Object> value) {this.body=value;return this;}
public AppDriveFilesUpdateRequest withFileId(String value) { query.put("file_id", value);return this; }
public AppDriveFilesUpdateRequest withPath(String value) { query.put("path", value);return this; }
public AppDriveFilesUpdateRequest withXQwenWorkCSRF(String value) { headers.put("X-QwenWork-CSRF", value);return this; }
}
public Response update(AppDriveFilesUpdateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("app-patch-files",request,options);}
public Response update(AppDriveFilesUpdateRequest request) throws IOException,InterruptedException {return update(request,new RequestOptions());}
public static class AppDriveFilesDeleteRequest extends Request {
public AppDriveFilesDeleteRequest body(Object value) {this.body=value;return this;}
public AppDriveFilesDeleteRequest withFileId(String value) { query.put("file_id", value);return this; }
public AppDriveFilesDeleteRequest withPath(String value) { query.put("path", value);return this; }
public AppDriveFilesDeleteRequest withRecursive(String value) { query.put("recursive", value);return this; }
public AppDriveFilesDeleteRequest withXQwenWorkCSRF(String value) { headers.put("X-QwenWork-CSRF", value);return this; }
}
public Response delete(AppDriveFilesDeleteRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("app-delete-files",request,options);}
public Response delete(AppDriveFilesDeleteRequest request) throws IOException,InterruptedException {return delete(request,new RequestOptions());}
}
