package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminManagedAgentsOptionsResource {
protected final Client client;
public AdminManagedAgentsOptionsResource(Client client) {this.client=client;}
public static class AdminManagedAgentsOptionsListRequest extends Request {
public AdminManagedAgentsOptionsListRequest body(Object value) {this.body=value;return this;}
}
public Response list(AdminManagedAgentsOptionsListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIListManagedAgentOptions",request,options);}
public Response list(AdminManagedAgentsOptionsListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
}
