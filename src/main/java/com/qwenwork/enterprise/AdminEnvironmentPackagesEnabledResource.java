package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminEnvironmentPackagesEnabledResource {
protected final Client client;
public AdminEnvironmentPackagesEnabledResource(Client client) {this.client=client;}
public static class AdminEnvironmentPackagesEnabledUpdateRequest extends Request {
public AdminEnvironmentPackagesEnabledUpdateRequest body(Models.Admin_EnvironmentpackagesEnabledWrite value) {this.body=value;return this;}
public AdminEnvironmentPackagesEnabledUpdateRequest withId(String value) { path.put("id", value);return this; }
}
public Response update(AdminEnvironmentPackagesEnabledUpdateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPISetEnvironmentPackageEnabled",request,options);}
public Response update(AdminEnvironmentPackagesEnabledUpdateRequest request) throws IOException,InterruptedException {return update(request,new RequestOptions());}
}
