package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminMeteringPolicyResource {
protected final Client client;
public AdminMeteringPolicyResource(Client client) {this.client=client;}
public static class AdminMeteringPolicyRetrieveRequest extends Request {
public AdminMeteringPolicyRetrieveRequest body(Object value) {this.body=value;return this;}
}
public Response retrieve(AdminMeteringPolicyRetrieveRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIGetMeteringPolicy",request,options);}
public Response retrieve(AdminMeteringPolicyRetrieveRequest request) throws IOException,InterruptedException {return retrieve(request,new RequestOptions());}
}
