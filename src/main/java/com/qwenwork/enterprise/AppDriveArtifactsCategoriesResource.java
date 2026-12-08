package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AppDriveArtifactsCategoriesResource {
protected final Client client;
public AppDriveArtifactsCategoriesResource(Client client) {this.client=client;}
public static class AppDriveArtifactsCategoriesRetrieveRequest extends Request {
public AppDriveArtifactsCategoriesRetrieveRequest body(Object value) {this.body=value;return this;}
}
public Response retrieve(AppDriveArtifactsCategoriesRetrieveRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("app-get-artifacts-categories",request,options);}
public Response retrieve(AppDriveArtifactsCategoriesRetrieveRequest request) throws IOException,InterruptedException {return retrieve(request,new RequestOptions());}
}
