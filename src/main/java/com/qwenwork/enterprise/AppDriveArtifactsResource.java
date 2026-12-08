package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AppDriveArtifactsResource {
protected final Client client;
public AppDriveArtifactsResource(Client client) {this.client=client;}
public AppDriveArtifactsAccessesResource accesses() { return new AppDriveArtifactsAccessesResource(client); }
public AppDriveArtifactsCapabilitiesResource capabilities() { return new AppDriveArtifactsCapabilitiesResource(client); }
public AppDriveArtifactsCategoriesResource categories() { return new AppDriveArtifactsCategoriesResource(client); }
public AppDriveArtifactsFavoritesResource favorites() { return new AppDriveArtifactsFavoritesResource(client); }
public AppDriveArtifactsThumbnailOperationsResource thumbnailOperations() { return new AppDriveArtifactsThumbnailOperationsResource(client); }
public AppDriveArtifactsThumbnailsResource thumbnails() { return new AppDriveArtifactsThumbnailsResource(client); }
public AppDriveArtifactsDownloadResource download() { return new AppDriveArtifactsDownloadResource(client); }
public AppDriveArtifactsOriginResource origin() { return new AppDriveArtifactsOriginResource(client); }
public AppDriveArtifactsPreviewResource preview() { return new AppDriveArtifactsPreviewResource(client); }
public AppDriveArtifactsShareResource share() { return new AppDriveArtifactsShareResource(client); }
public static class AppDriveArtifactsListRequest extends Request {
public AppDriveArtifactsListRequest body(Object value) {this.body=value;return this;}
public AppDriveArtifactsListRequest withCategory(String value) { query.put("category", value);return this; }
public AppDriveArtifactsListRequest withKeyword(String value) { query.put("keyword", value);return this; }
public AppDriveArtifactsListRequest withCursor(String value) { query.put("cursor", value);return this; }
public AppDriveArtifactsListRequest withSessionId(String value) { query.put("session_id", value);return this; }
public AppDriveArtifactsListRequest withResourceType(String value) { query.put("resource_type", value);return this; }
public AppDriveArtifactsListRequest withSort(String value) { query.put("sort", value);return this; }
public AppDriveArtifactsListRequest withFavoriteOnly(Boolean value) { query.put("favorite_only", value);return this; }
public AppDriveArtifactsListRequest withLimit(Long value) { query.put("limit", value);return this; }
}
public Response list(AppDriveArtifactsListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("app-get-artifacts",request,options);}
public Response list(AppDriveArtifactsListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
public void iterate(AppDriveArtifactsListRequest request, RequestOptions options, java.util.function.Predicate<Object> consumer) throws IOException,InterruptedException {client.iterate("app-get-artifacts",request,options,consumer);}
public static class AppDriveArtifactsRetrieveRequest extends Request {
public AppDriveArtifactsRetrieveRequest body(Object value) {this.body=value;return this;}
public AppDriveArtifactsRetrieveRequest withResourceId(String value) { path.put("resource_id", value);return this; }
}
public Response retrieve(AppDriveArtifactsRetrieveRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("app-get-artifacts-resource_id",request,options);}
public Response retrieve(AppDriveArtifactsRetrieveRequest request) throws IOException,InterruptedException {return retrieve(request,new RequestOptions());}
public static class AppDriveArtifactsUpdateRequest extends Request {
public AppDriveArtifactsUpdateRequest body(java.util.Map<String,Object> value) {this.body=value;return this;}
public AppDriveArtifactsUpdateRequest withResourceId(String value) { path.put("resource_id", value);return this; }
public AppDriveArtifactsUpdateRequest withXQwenWorkCSRF(String value) { headers.put("X-QwenWork-CSRF", value);return this; }
}
public Response update(AppDriveArtifactsUpdateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("app-patch-artifacts-resource_id",request,options);}
public Response update(AppDriveArtifactsUpdateRequest request) throws IOException,InterruptedException {return update(request,new RequestOptions());}
public static class AppDriveArtifactsDeleteRequest extends Request {
public AppDriveArtifactsDeleteRequest body(Object value) {this.body=value;return this;}
public AppDriveArtifactsDeleteRequest withResourceId(String value) { path.put("resource_id", value);return this; }
public AppDriveArtifactsDeleteRequest withXQwenWorkCSRF(String value) { headers.put("X-QwenWork-CSRF", value);return this; }
}
public Response delete(AppDriveArtifactsDeleteRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("app-delete-artifacts-resource_id",request,options);}
public Response delete(AppDriveArtifactsDeleteRequest request) throws IOException,InterruptedException {return delete(request,new RequestOptions());}
}
