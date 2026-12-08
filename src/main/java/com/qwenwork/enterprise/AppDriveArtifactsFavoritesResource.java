package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AppDriveArtifactsFavoritesResource {
protected final Client client;
public AppDriveArtifactsFavoritesResource(Client client) {this.client=client;}
public static class AppDriveArtifactsFavoritesUpdateRequest extends Request {
public AppDriveArtifactsFavoritesUpdateRequest body(java.util.Map<String,Object> value) {this.body=value;return this;}
public AppDriveArtifactsFavoritesUpdateRequest withXQwenWorkCSRF(String value) { headers.put("X-QwenWork-CSRF", value);return this; }
}
public Response update(AppDriveArtifactsFavoritesUpdateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("app-put-artifacts-favorites",request,options);}
public Response update(AppDriveArtifactsFavoritesUpdateRequest request) throws IOException,InterruptedException {return update(request,new RequestOptions());}
public static class AppDriveArtifactsFavoritesBatchGetRequest extends Request {
public AppDriveArtifactsFavoritesBatchGetRequest body(java.util.Map<String,Object> value) {this.body=value;return this;}
public AppDriveArtifactsFavoritesBatchGetRequest withXQwenWorkCSRF(String value) { headers.put("X-QwenWork-CSRF", value);return this; }
}
public Response batchGet(AppDriveArtifactsFavoritesBatchGetRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("app-post-artifacts-favorites-batch-get",request,options);}
public Response batchGet(AppDriveArtifactsFavoritesBatchGetRequest request) throws IOException,InterruptedException {return batchGet(request,new RequestOptions());}
}
