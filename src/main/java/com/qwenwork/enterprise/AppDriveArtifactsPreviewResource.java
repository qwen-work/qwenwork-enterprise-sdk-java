package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AppDriveArtifactsPreviewResource {
protected final Client client;
public AppDriveArtifactsPreviewResource(Client client) {this.client=client;}
public static class AppDriveArtifactsPreviewRetrieveRequest extends Request {
public AppDriveArtifactsPreviewRetrieveRequest body(Object value) {this.body=value;return this;}
public AppDriveArtifactsPreviewRetrieveRequest withResourceId(String value) { path.put("resource_id", value);return this; }
}
public Response retrieve(AppDriveArtifactsPreviewRetrieveRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("app-get-artifacts-resource_id-preview",request,options);}
public Response retrieve(AppDriveArtifactsPreviewRetrieveRequest request) throws IOException,InterruptedException {return retrieve(request,new RequestOptions());}
}
