package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminEnvironmentPackagesUploadsResource {
protected final Client client;
public AdminEnvironmentPackagesUploadsResource(Client client) {this.client=client;}
public static class AdminEnvironmentPackagesUploadsCreateRequest extends Request {
public AdminEnvironmentPackagesUploadsCreateRequest body(java.util.Map<String,Object> value) {this.body=value;return this;}
}
public Response create(AdminEnvironmentPackagesUploadsCreateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIUploadEnvironmentPackageFile",request,options);}
public Response create(AdminEnvironmentPackagesUploadsCreateRequest request) throws IOException,InterruptedException {return create(request,new RequestOptions());}
}
