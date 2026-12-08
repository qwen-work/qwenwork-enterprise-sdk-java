package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminAdminMenuPermissionsResource {
protected final Client client;
public AdminAdminMenuPermissionsResource(Client client) {this.client=client;}
public static class AdminAdminMenuPermissionsListRequest extends Request {
public AdminAdminMenuPermissionsListRequest body(Object value) {this.body=value;return this;}
}
public Response list(AdminAdminMenuPermissionsListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIListAdminMenuPermissions",request,options);}
public Response list(AdminAdminMenuPermissionsListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
}
