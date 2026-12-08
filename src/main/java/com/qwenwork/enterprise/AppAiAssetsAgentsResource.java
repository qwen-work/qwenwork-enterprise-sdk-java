package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AppAiAssetsAgentsResource {
protected final Client client;
public AppAiAssetsAgentsResource(Client client) {this.client=client;}
public static class AppAiAssetsAgentsListRequest extends Request {
public AppAiAssetsAgentsListRequest body(Object value) {this.body=value;return this;}
public AppAiAssetsAgentsListRequest withPage(String value) { query.put("page", value);return this; }
public AppAiAssetsAgentsListRequest withLimit(Long value) { query.put("limit", value);return this; }
}
public Response list(AppAiAssetsAgentsListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("appListManagedAgents",request,options);}
public Response list(AppAiAssetsAgentsListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
public void iterate(AppAiAssetsAgentsListRequest request, RequestOptions options, java.util.function.Predicate<Object> consumer) throws IOException,InterruptedException {client.iterate("appListManagedAgents",request,options,consumer);}
public static class AppAiAssetsAgentsPreflightRequest extends Request {
public AppAiAssetsAgentsPreflightRequest body(Models.Assets_WebassetsManagedSelection value) {this.body=value;return this;}
public AppAiAssetsAgentsPreflightRequest withXQwenWorkCSRF(String value) { headers.put("X-QwenWork-CSRF", value);return this; }
}
public Response preflight(AppAiAssetsAgentsPreflightRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("appPreflightManagedAgent",request,options);}
public Response preflight(AppAiAssetsAgentsPreflightRequest request) throws IOException,InterruptedException {return preflight(request,new RequestOptions());}
public static class AppAiAssetsAgentsRetrieveRequest extends Request {
public AppAiAssetsAgentsRetrieveRequest body(Object value) {this.body=value;return this;}
public AppAiAssetsAgentsRetrieveRequest withId(String value) { path.put("id", value);return this; }
}
public Response retrieve(AppAiAssetsAgentsRetrieveRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("appGetManagedAgents",request,options);}
public Response retrieve(AppAiAssetsAgentsRetrieveRequest request) throws IOException,InterruptedException {return retrieve(request,new RequestOptions());}
}
