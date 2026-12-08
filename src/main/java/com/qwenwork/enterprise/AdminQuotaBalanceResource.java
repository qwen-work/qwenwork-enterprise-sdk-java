package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminQuotaBalanceResource {
protected final Client client;
public AdminQuotaBalanceResource(Client client) {this.client=client;}
public static class AdminQuotaBalanceRetrieveRequest extends Request {
public AdminQuotaBalanceRetrieveRequest body(Object value) {this.body=value;return this;}
}
public Response retrieve(AdminQuotaBalanceRetrieveRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIGetQuotaBalance",request,options);}
public Response retrieve(AdminQuotaBalanceRetrieveRequest request) throws IOException,InterruptedException {return retrieve(request,new RequestOptions());}
}
