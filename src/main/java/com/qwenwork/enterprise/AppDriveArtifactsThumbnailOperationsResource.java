package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AppDriveArtifactsThumbnailOperationsResource {
protected final Client client;
public AppDriveArtifactsThumbnailOperationsResource(Client client) {this.client=client;}
public static class AppDriveArtifactsThumbnailOperationsRetrieveRequest extends Request {
public AppDriveArtifactsThumbnailOperationsRetrieveRequest body(Object value) {this.body=value;return this;}
public AppDriveArtifactsThumbnailOperationsRetrieveRequest withOperationId(String value) { path.put("operation_id", value);return this; }
}
public Response retrieve(AppDriveArtifactsThumbnailOperationsRetrieveRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("app-get-artifacts-thumbnail-operations-operation_id",request,options);}
public Response retrieve(AppDriveArtifactsThumbnailOperationsRetrieveRequest request) throws IOException,InterruptedException {return retrieve(request,new RequestOptions());}
}
