package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AppNativeSessionsSandboxesResource {
protected final Client client;
public AppNativeSessionsSandboxesResource(Client client) {this.client=client;}
public static class AppNativeSessionsSandboxesRetrieveRequest extends Request {
public AppNativeSessionsSandboxesRetrieveRequest body(Object value) {this.body=value;return this;}
public AppNativeSessionsSandboxesRetrieveRequest withSandboxId(String value) { path.put("sandbox_id", value);return this; }
}
public Response retrieve(AppNativeSessionsSandboxesRetrieveRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("get-sandbox-info",request,options);}
public Response retrieve(AppNativeSessionsSandboxesRetrieveRequest request) throws IOException,InterruptedException {return retrieve(request,new RequestOptions());}
}
