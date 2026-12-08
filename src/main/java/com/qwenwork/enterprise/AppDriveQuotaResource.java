package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AppDriveQuotaResource {
protected final Client client;
public AppDriveQuotaResource(Client client) {this.client=client;}
public static class AppDriveQuotaRetrieveRequest extends Request {
public AppDriveQuotaRetrieveRequest body(Object value) {this.body=value;return this;}
}
public Response retrieve(AppDriveQuotaRetrieveRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("app-get-quota",request,options);}
public Response retrieve(AppDriveQuotaRetrieveRequest request) throws IOException,InterruptedException {return retrieve(request,new RequestOptions());}
}
