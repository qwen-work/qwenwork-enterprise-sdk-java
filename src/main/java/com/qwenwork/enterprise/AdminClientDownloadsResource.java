package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminClientDownloadsResource {
protected final Client client;
public AdminClientDownloadsResource(Client client) {this.client=client;}
public static class AdminClientDownloadsListRequest extends Request {
public AdminClientDownloadsListRequest body(Object value) {this.body=value;return this;}
public AdminClientDownloadsListRequest withIncludeLinuxDistributions(Boolean value) { query.put("include_linux_distributions", value);return this; }
}
public Response list(AdminClientDownloadsListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIListClientDownloads",request,options);}
public Response list(AdminClientDownloadsListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
}
