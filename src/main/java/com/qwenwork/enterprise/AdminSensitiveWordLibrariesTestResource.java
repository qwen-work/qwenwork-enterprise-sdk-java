package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminSensitiveWordLibrariesTestResource {
protected final Client client;
public AdminSensitiveWordLibrariesTestResource(Client client) {this.client=client;}
public static class AdminSensitiveWordLibrariesTestCreateRequest extends Request {
public AdminSensitiveWordLibrariesTestCreateRequest body(Models.Admin_SensitivewordTestRequest value) {this.body=value;return this;}
}
public Response create(AdminSensitiveWordLibrariesTestCreateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPITestSensitiveWords",request,options);}
public Response create(AdminSensitiveWordLibrariesTestCreateRequest request) throws IOException,InterruptedException {return create(request,new RequestOptions());}
}
