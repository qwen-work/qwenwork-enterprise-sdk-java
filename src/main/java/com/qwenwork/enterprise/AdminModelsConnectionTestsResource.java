package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminModelsConnectionTestsResource {
protected final Client client;
public AdminModelsConnectionTestsResource(Client client) {this.client=client;}
public static class AdminModelsConnectionTestsCreateRequest extends Request {
public AdminModelsConnectionTestsCreateRequest body(Models.Admin_ModelcontrolPreflightTest value) {this.body=value;return this;}
}
public Response create(AdminModelsConnectionTestsCreateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPITestModelConnection",request,options);}
public Response create(AdminModelsConnectionTestsCreateRequest request) throws IOException,InterruptedException {return create(request,new RequestOptions());}
}
