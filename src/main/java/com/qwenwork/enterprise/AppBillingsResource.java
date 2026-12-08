package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AppBillingsResource {
protected final Client client;
public AppBillingsResource(Client client) {this.client=client;}
public static class AppBillingsListRequest extends Request {
public AppBillingsListRequest body(Object value) {this.body=value;return this;}
public AppBillingsListRequest withSource(String value) { query.put("source", value);return this; }
}
public Response list(AppBillingsListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("appListBillingHistory",request,options);}
public Response list(AppBillingsListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
}
