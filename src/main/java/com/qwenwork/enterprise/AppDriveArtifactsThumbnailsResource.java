package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AppDriveArtifactsThumbnailsResource {
protected final Client client;
public AppDriveArtifactsThumbnailsResource(Client client) {this.client=client;}
public static class AppDriveArtifactsThumbnailsBatchCreateRequest extends Request {
public AppDriveArtifactsThumbnailsBatchCreateRequest body(java.util.Map<String,Object> value) {this.body=value;return this;}
public AppDriveArtifactsThumbnailsBatchCreateRequest withXQwenWorkCSRF(String value) { headers.put("X-QwenWork-CSRF", value);return this; }
}
public Response batchCreate(AppDriveArtifactsThumbnailsBatchCreateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("app-post-artifacts-thumbnails-batch-create",request,options);}
public Response batchCreate(AppDriveArtifactsThumbnailsBatchCreateRequest request) throws IOException,InterruptedException {return batchCreate(request,new RequestOptions());}
public static class AppDriveArtifactsThumbnailsBatchGetRequest extends Request {
public AppDriveArtifactsThumbnailsBatchGetRequest body(java.util.Map<String,Object> value) {this.body=value;return this;}
public AppDriveArtifactsThumbnailsBatchGetRequest withXQwenWorkCSRF(String value) { headers.put("X-QwenWork-CSRF", value);return this; }
}
public Response batchGet(AppDriveArtifactsThumbnailsBatchGetRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("app-post-artifacts-thumbnails-batch-get",request,options);}
public Response batchGet(AppDriveArtifactsThumbnailsBatchGetRequest request) throws IOException,InterruptedException {return batchGet(request,new RequestOptions());}
}
