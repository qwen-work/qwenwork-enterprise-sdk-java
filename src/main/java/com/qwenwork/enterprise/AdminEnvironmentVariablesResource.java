package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminEnvironmentVariablesResource {
protected final Client client;
public AdminEnvironmentVariablesResource(Client client) {this.client=client;}
public AdminEnvironmentVariablesCustomResource custom() { return new AdminEnvironmentVariablesCustomResource(client); }
public AdminEnvironmentVariablesSystemResource system() { return new AdminEnvironmentVariablesSystemResource(client); }
public static class AdminEnvironmentVariablesListRequest extends Request {
public AdminEnvironmentVariablesListRequest body(Object value) {this.body=value;return this;}
}
public Response list(AdminEnvironmentVariablesListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIListEnvironmentVariables",request,options);}
public Response list(AdminEnvironmentVariablesListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
}
