package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminAppUserTokensResource {
protected final Client client;
public AdminAppUserTokensResource(Client client) {this.client=client;}
public static class AdminAppUserTokensCreateRequest extends Request {
public AdminAppUserTokensCreateRequest body(Models.Admin_OpenapifacadeAppUserTokenIssue value) {this.body=value;return this;}
}
public Response create(AdminAppUserTokensCreateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIIssueAppUserToken",request,options);}
public Response create(AdminAppUserTokensCreateRequest request) throws IOException,InterruptedException {return create(request,new RequestOptions());}
}
