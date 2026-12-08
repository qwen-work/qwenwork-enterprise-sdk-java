package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminOpenPlatformAppsResource {
protected final Client client;
public AdminOpenPlatformAppsResource(Client client) {this.client=client;}
public static class AdminOpenPlatformAppsListRequest extends Request {
public AdminOpenPlatformAppsListRequest body(Object value) {this.body=value;return this;}
}
public Response list(AdminOpenPlatformAppsListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIListOpenPlatformApps",request,options);}
public Response list(AdminOpenPlatformAppsListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
}
