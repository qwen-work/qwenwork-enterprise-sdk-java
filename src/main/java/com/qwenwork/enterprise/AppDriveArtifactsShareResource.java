package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AppDriveArtifactsShareResource {
protected final Client client;
public AppDriveArtifactsShareResource(Client client) {this.client=client;}
public static class AppDriveArtifactsShareRetrieveRequest extends Request {
public AppDriveArtifactsShareRetrieveRequest body(Object value) {this.body=value;return this;}
public AppDriveArtifactsShareRetrieveRequest withResourceId(String value) { path.put("resource_id", value);return this; }
}
public Response retrieve(AppDriveArtifactsShareRetrieveRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("app-get-artifacts-resource_id-share",request,options);}
public Response retrieve(AppDriveArtifactsShareRetrieveRequest request) throws IOException,InterruptedException {return retrieve(request,new RequestOptions());}
public static class AppDriveArtifactsShareUpdateRequest extends Request {
public AppDriveArtifactsShareUpdateRequest body(java.util.Map<String,Object> value) {this.body=value;return this;}
public AppDriveArtifactsShareUpdateRequest withResourceId(String value) { path.put("resource_id", value);return this; }
public AppDriveArtifactsShareUpdateRequest withXQwenWorkCSRF(String value) { headers.put("X-QwenWork-CSRF", value);return this; }
}
public Response update(AppDriveArtifactsShareUpdateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("app-put-artifacts-resource_id-share",request,options);}
public Response update(AppDriveArtifactsShareUpdateRequest request) throws IOException,InterruptedException {return update(request,new RequestOptions());}
public static class AppDriveArtifactsShareDeleteRequest extends Request {
public AppDriveArtifactsShareDeleteRequest body(Object value) {this.body=value;return this;}
public AppDriveArtifactsShareDeleteRequest withResourceId(String value) { path.put("resource_id", value);return this; }
public AppDriveArtifactsShareDeleteRequest withXQwenWorkCSRF(String value) { headers.put("X-QwenWork-CSRF", value);return this; }
}
public Response delete(AppDriveArtifactsShareDeleteRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("app-delete-artifacts-resource_id-share",request,options);}
public Response delete(AppDriveArtifactsShareDeleteRequest request) throws IOException,InterruptedException {return delete(request,new RequestOptions());}
}
