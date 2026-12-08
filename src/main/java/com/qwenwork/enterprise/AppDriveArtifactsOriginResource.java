package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AppDriveArtifactsOriginResource {
protected final Client client;
public AppDriveArtifactsOriginResource(Client client) {this.client=client;}
public static class AppDriveArtifactsOriginRetrieveRequest extends Request {
public AppDriveArtifactsOriginRetrieveRequest body(Object value) {this.body=value;return this;}
public AppDriveArtifactsOriginRetrieveRequest withResourceId(String value) { path.put("resource_id", value);return this; }
}
public Response retrieve(AppDriveArtifactsOriginRetrieveRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("app-get-artifacts-resource_id-origin",request,options);}
public Response retrieve(AppDriveArtifactsOriginRetrieveRequest request) throws IOException,InterruptedException {return retrieve(request,new RequestOptions());}
}
