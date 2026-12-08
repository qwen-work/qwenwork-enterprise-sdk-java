package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AppDriveArtifactsCapabilitiesResource {
protected final Client client;
public AppDriveArtifactsCapabilitiesResource(Client client) {this.client=client;}
public static class AppDriveArtifactsCapabilitiesRetrieveRequest extends Request {
public AppDriveArtifactsCapabilitiesRetrieveRequest body(Object value) {this.body=value;return this;}
}
public Response retrieve(AppDriveArtifactsCapabilitiesRetrieveRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("app-get-artifacts-capabilities",request,options);}
public Response retrieve(AppDriveArtifactsCapabilitiesRetrieveRequest request) throws IOException,InterruptedException {return retrieve(request,new RequestOptions());}
}
