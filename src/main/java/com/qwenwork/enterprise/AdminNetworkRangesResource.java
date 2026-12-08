package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminNetworkRangesResource {
protected final Client client;
public AdminNetworkRangesResource(Client client) {this.client=client;}
public static class AdminNetworkRangesRetrieveRequest extends Request {
public AdminNetworkRangesRetrieveRequest body(Object value) {this.body=value;return this;}
}
public Response retrieve(AdminNetworkRangesRetrieveRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIGetNetworkRanges",request,options);}
public Response retrieve(AdminNetworkRangesRetrieveRequest request) throws IOException,InterruptedException {return retrieve(request,new RequestOptions());}
public static class AdminNetworkRangesUpdateRequest extends Request {
public AdminNetworkRangesUpdateRequest body(Models.Admin_OpenapifacadeTrustedNetworkReplace value) {this.body=value;return this;}
}
public Response update(AdminNetworkRangesUpdateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIReplaceNetworkRanges",request,options);}
public Response update(AdminNetworkRangesUpdateRequest request) throws IOException,InterruptedException {return update(request,new RequestOptions());}
}
