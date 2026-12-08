package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AppAiAssetsBuiltinConnectorsResource {
protected final Client client;
public AppAiAssetsBuiltinConnectorsResource(Client client) {this.client=client;}
public AppAiAssetsBuiltinConnectorsConfigurationResource configuration() { return new AppAiAssetsBuiltinConnectorsConfigurationResource(client); }
public AppAiAssetsBuiltinConnectorsInstallationsResource installations() { return new AppAiAssetsBuiltinConnectorsInstallationsResource(client); }
public static class AppAiAssetsBuiltinConnectorsListRequest extends Request {
public AppAiAssetsBuiltinConnectorsListRequest body(Object value) {this.body=value;return this;}
public AppAiAssetsBuiltinConnectorsListRequest withKeyword(String value) { query.put("keyword", value);return this; }
}
public Response list(AppAiAssetsBuiltinConnectorsListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("appListBuiltinConnectors",request,options);}
public Response list(AppAiAssetsBuiltinConnectorsListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
public static class AppAiAssetsBuiltinConnectorsRetrieveRequest extends Request {
public AppAiAssetsBuiltinConnectorsRetrieveRequest body(Object value) {this.body=value;return this;}
public AppAiAssetsBuiltinConnectorsRetrieveRequest withKey(String value) { path.put("key", value);return this; }
}
public Response retrieve(AppAiAssetsBuiltinConnectorsRetrieveRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("appGetBuiltinConnector",request,options);}
public Response retrieve(AppAiAssetsBuiltinConnectorsRetrieveRequest request) throws IOException,InterruptedException {return retrieve(request,new RequestOptions());}
}
