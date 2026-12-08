package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminEnvironmentVariablesCustomEnabledResource {
protected final Client client;
public AdminEnvironmentVariablesCustomEnabledResource(Client client) {this.client=client;}
public static class AdminEnvironmentVariablesCustomEnabledUpdateRequest extends Request {
public AdminEnvironmentVariablesCustomEnabledUpdateRequest body(Models.Admin_EnvironmentvariableEnabledRequest value) {this.body=value;return this;}
public AdminEnvironmentVariablesCustomEnabledUpdateRequest withId(String value) { path.put("id", value);return this; }
}
public Response update(AdminEnvironmentVariablesCustomEnabledUpdateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPISetEnvironmentCustomEnabled",request,options);}
public Response update(AdminEnvironmentVariablesCustomEnabledUpdateRequest request) throws IOException,InterruptedException {return update(request,new RequestOptions());}
}
