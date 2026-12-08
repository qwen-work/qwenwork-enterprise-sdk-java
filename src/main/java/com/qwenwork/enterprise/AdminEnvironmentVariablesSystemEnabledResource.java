package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminEnvironmentVariablesSystemEnabledResource {
protected final Client client;
public AdminEnvironmentVariablesSystemEnabledResource(Client client) {this.client=client;}
public static class AdminEnvironmentVariablesSystemEnabledUpdateRequest extends Request {
public AdminEnvironmentVariablesSystemEnabledUpdateRequest body(Models.Admin_EnvironmentvariableEnabledRequest value) {this.body=value;return this;}
public AdminEnvironmentVariablesSystemEnabledUpdateRequest withKey(String value) { path.put("key", value);return this; }
}
public Response update(AdminEnvironmentVariablesSystemEnabledUpdateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPISetEnvironmentSystemEnabled",request,options);}
public Response update(AdminEnvironmentVariablesSystemEnabledUpdateRequest request) throws IOException,InterruptedException {return update(request,new RequestOptions());}
}
