package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AppDriveArtifactsAccessesResource {
protected final Client client;
public AppDriveArtifactsAccessesResource(Client client) {this.client=client;}
public static class AppDriveArtifactsAccessesCreateRequest extends Request {
public AppDriveArtifactsAccessesCreateRequest body(java.util.Map<String,Object> value) {this.body=value;return this;}
public AppDriveArtifactsAccessesCreateRequest withXQwenWorkCSRF(String value) { headers.put("X-QwenWork-CSRF", value);return this; }
}
public Response create(AppDriveArtifactsAccessesCreateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("app-post-artifacts-accesses",request,options);}
public Response create(AppDriveArtifactsAccessesCreateRequest request) throws IOException,InterruptedException {return create(request,new RequestOptions());}
public static class AppDriveArtifactsAccessesBatchGetRequest extends Request {
public AppDriveArtifactsAccessesBatchGetRequest body(java.util.Map<String,Object> value) {this.body=value;return this;}
public AppDriveArtifactsAccessesBatchGetRequest withXQwenWorkCSRF(String value) { headers.put("X-QwenWork-CSRF", value);return this; }
}
public Response batchGet(AppDriveArtifactsAccessesBatchGetRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("app-post-artifacts-accesses-batch-get",request,options);}
public Response batchGet(AppDriveArtifactsAccessesBatchGetRequest request) throws IOException,InterruptedException {return batchGet(request,new RequestOptions());}
}
