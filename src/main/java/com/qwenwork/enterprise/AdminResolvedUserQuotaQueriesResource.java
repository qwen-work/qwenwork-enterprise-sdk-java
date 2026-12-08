package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminResolvedUserQuotaQueriesResource {
protected final Client client;
public AdminResolvedUserQuotaQueriesResource(Client client) {this.client=client;}
public static class AdminResolvedUserQuotaQueriesCreateRequest extends Request {
public AdminResolvedUserQuotaQueriesCreateRequest body(Models.Admin_OpenapifacadeUserQuotaBatchRequest value) {this.body=value;return this;}
}
public Response create(AdminResolvedUserQuotaQueriesCreateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIBatchUserQuotas",request,options);}
public Response create(AdminResolvedUserQuotaQueriesCreateRequest request) throws IOException,InterruptedException {return create(request,new RequestOptions());}
}
