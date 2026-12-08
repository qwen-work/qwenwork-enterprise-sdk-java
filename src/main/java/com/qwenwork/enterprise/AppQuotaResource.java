package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AppQuotaResource {
protected final Client client;
public AppQuotaResource(Client client) {this.client=client;}
public static class AppQuotaRetrieveRequest extends Request {
public AppQuotaRetrieveRequest body(Object value) {this.body=value;return this;}
}
public Response retrieve(AppQuotaRetrieveRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("consoleGetPersonalQuota",request,options);}
public Response retrieve(AppQuotaRetrieveRequest request) throws IOException,InterruptedException {return retrieve(request,new RequestOptions());}
}
