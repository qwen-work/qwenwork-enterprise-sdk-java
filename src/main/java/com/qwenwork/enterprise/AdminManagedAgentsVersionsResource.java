package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminManagedAgentsVersionsResource {
protected final Client client;
public AdminManagedAgentsVersionsResource(Client client) {this.client=client;}
public static class AdminManagedAgentsVersionsListRequest extends Request {
public AdminManagedAgentsVersionsListRequest body(Object value) {this.body=value;return this;}
public AdminManagedAgentsVersionsListRequest withId(String value) { path.put("id", value);return this; }
public AdminManagedAgentsVersionsListRequest withPage(String value) { query.put("page", value);return this; }
public AdminManagedAgentsVersionsListRequest withLimit(Long value) { query.put("limit", value);return this; }
}
public Response list(AdminManagedAgentsVersionsListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIListManagedAgentVersions",request,options);}
public Response list(AdminManagedAgentsVersionsListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
public void iterate(AdminManagedAgentsVersionsListRequest request, RequestOptions options, java.util.function.Predicate<Object> consumer) throws IOException,InterruptedException {client.iterate("openAPIListManagedAgentVersions",request,options,consumer);}
}
