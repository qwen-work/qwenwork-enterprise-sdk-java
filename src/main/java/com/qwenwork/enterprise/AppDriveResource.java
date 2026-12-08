package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AppDriveResource {
protected final Client client;
public AppDriveResource(Client client) {this.client=client;}
public com.fasterxml.jackson.databind.JsonNode uploadFile(byte[] file,String path,String mimeType,RequestOptions options) throws IOException,InterruptedException {return client.uploadFile(file,path,mimeType,options);}
public AppDriveArtifactsResource artifacts() { return new AppDriveArtifactsResource(client); }
public AppDriveDirectUploadsResource directUploads() { return new AppDriveDirectUploadsResource(client); }
public AppDriveDirectoriesResource directories() { return new AppDriveDirectoriesResource(client); }
public AppDriveFilesResource files() { return new AppDriveFilesResource(client); }
public AppDriveQuotaResource quota() { return new AppDriveQuotaResource(client); }
public AppDriveSearchResource search() { return new AppDriveSearchResource(client); }
public AppDriveSharesResource shares() { return new AppDriveSharesResource(client); }
public static class AppDriveCopyRequest extends Request {
public AppDriveCopyRequest body(Object value) {this.body=value;return this;}
public AppDriveCopyRequest withPath(String value) { path.put("path", value);return this; }
public AppDriveCopyRequest withXQwenWorkCSRF(String value) { headers.put("X-QwenWork-CSRF", value);return this; }
}
public Response copy(AppDriveCopyRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("app-post-copy-path",request,options);}
public Response copy(AppDriveCopyRequest request) throws IOException,InterruptedException {return copy(request,new RequestOptions());}
}
