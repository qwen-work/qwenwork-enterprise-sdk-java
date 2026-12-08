package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminModelsSystemResource {
protected final Client client;
public AdminModelsSystemResource(Client client) {this.client=client;}
public static class AdminModelsSystemListRequest extends Request {
public AdminModelsSystemListRequest body(Object value) {this.body=value;return this;}
}
public Response list(AdminModelsSystemListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIListSystemModels",request,options);}
public Response list(AdminModelsSystemListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
}
