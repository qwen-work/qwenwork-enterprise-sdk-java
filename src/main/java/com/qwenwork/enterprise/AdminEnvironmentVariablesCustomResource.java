package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminEnvironmentVariablesCustomResource {
protected final Client client;
public AdminEnvironmentVariablesCustomResource(Client client) {this.client=client;}
public AdminEnvironmentVariablesCustomEnabledResource enabled() { return new AdminEnvironmentVariablesCustomEnabledResource(client); }
public static class AdminEnvironmentVariablesCustomCreateRequest extends Request {
public AdminEnvironmentVariablesCustomCreateRequest body(Models.Admin_EnvironmentvariableWriteRequest value) {this.body=value;return this;}
}
public Response create(AdminEnvironmentVariablesCustomCreateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPICreateEnvironmentCustom",request,options);}
public Response create(AdminEnvironmentVariablesCustomCreateRequest request) throws IOException,InterruptedException {return create(request,new RequestOptions());}
public static class AdminEnvironmentVariablesCustomUpdateRequest extends Request {
public AdminEnvironmentVariablesCustomUpdateRequest body(Models.Admin_EnvironmentvariableWriteRequest value) {this.body=value;return this;}
public AdminEnvironmentVariablesCustomUpdateRequest withId(String value) { path.put("id", value);return this; }
}
public Response update(AdminEnvironmentVariablesCustomUpdateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIUpdateEnvironmentCustom",request,options);}
public Response update(AdminEnvironmentVariablesCustomUpdateRequest request) throws IOException,InterruptedException {return update(request,new RequestOptions());}
public static class AdminEnvironmentVariablesCustomDeleteRequest extends Request {
public AdminEnvironmentVariablesCustomDeleteRequest body(Object value) {this.body=value;return this;}
public AdminEnvironmentVariablesCustomDeleteRequest withId(String value) { path.put("id", value);return this; }
public AdminEnvironmentVariablesCustomDeleteRequest withRevision(Long value) { query.put("revision", value);return this; }
}
public Response delete(AdminEnvironmentVariablesCustomDeleteRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIDeleteEnvironmentCustom",request,options);}
public Response delete(AdminEnvironmentVariablesCustomDeleteRequest request) throws IOException,InterruptedException {return delete(request,new RequestOptions());}
}
