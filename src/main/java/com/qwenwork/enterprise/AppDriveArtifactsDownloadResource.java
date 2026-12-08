package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AppDriveArtifactsDownloadResource {
protected final Client client;
public AppDriveArtifactsDownloadResource(Client client) {this.client=client;}
public static class AppDriveArtifactsDownloadRetrieveRequest extends Request {
public AppDriveArtifactsDownloadRetrieveRequest body(Object value) {this.body=value;return this;}
public AppDriveArtifactsDownloadRetrieveRequest withResourceId(String value) { path.put("resource_id", value);return this; }
}
public Response retrieve(AppDriveArtifactsDownloadRetrieveRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("app-get-artifacts-resource_id-download",request,options);}
public Response retrieve(AppDriveArtifactsDownloadRetrieveRequest request) throws IOException,InterruptedException {return retrieve(request,new RequestOptions());}
}
