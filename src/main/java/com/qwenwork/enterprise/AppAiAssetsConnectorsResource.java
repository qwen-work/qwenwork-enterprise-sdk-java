package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AppAiAssetsConnectorsResource {
protected final Client client;
public AppAiAssetsConnectorsResource(Client client) {this.client=client;}
public AppAiAssetsConnectorsAuthorizationAttemptsResource authorizationAttempts() { return new AppAiAssetsConnectorsAuthorizationAttemptsResource(client); }
public AppAiAssetsConnectorsConnectSessionsResource connectSessions() { return new AppAiAssetsConnectorsConnectSessionsResource(client); }
public AppAiAssetsConnectorsConnectionResource connection() { return new AppAiAssetsConnectorsConnectionResource(client); }
public static class AppAiAssetsConnectorsListRequest extends Request {
public AppAiAssetsConnectorsListRequest body(Object value) {this.body=value;return this;}
public AppAiAssetsConnectorsListRequest withKeyword(String value) { query.put("keyword", value);return this; }
public AppAiAssetsConnectorsListRequest withPage(Long value) { query.put("page", value);return this; }
public AppAiAssetsConnectorsListRequest withPageSize(Long value) { query.put("page_size", value);return this; }
}
public Response list(AppAiAssetsConnectorsListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("appListAIAssetConnectors",request,options);}
public Response list(AppAiAssetsConnectorsListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
public void iterate(AppAiAssetsConnectorsListRequest request, RequestOptions options, java.util.function.Predicate<Object> consumer) throws IOException,InterruptedException {client.iterate("appListAIAssetConnectors",request,options,consumer);}
public static class AppAiAssetsConnectorsRetrieveRequest extends Request {
public AppAiAssetsConnectorsRetrieveRequest body(Object value) {this.body=value;return this;}
public AppAiAssetsConnectorsRetrieveRequest withOrigin(String value) { path.put("origin", value);return this; }
public AppAiAssetsConnectorsRetrieveRequest withId(String value) { path.put("id", value);return this; }
}
public Response retrieve(AppAiAssetsConnectorsRetrieveRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("appGetAIAssetConnectors",request,options);}
public Response retrieve(AppAiAssetsConnectorsRetrieveRequest request) throws IOException,InterruptedException {return retrieve(request,new RequestOptions());}
}
