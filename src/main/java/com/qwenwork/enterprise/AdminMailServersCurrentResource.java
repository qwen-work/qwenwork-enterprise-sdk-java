package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminMailServersCurrentResource {
protected final Client client;
public AdminMailServersCurrentResource(Client client) {this.client=client;}
public AdminMailServersCurrentActivationResource activation() { return new AdminMailServersCurrentActivationResource(client); }
public static class AdminMailServersCurrentRetrieveRequest extends Request {
public AdminMailServersCurrentRetrieveRequest body(Object value) {this.body=value;return this;}
}
public Response retrieve(AdminMailServersCurrentRetrieveRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIGetMailServer",request,options);}
public Response retrieve(AdminMailServersCurrentRetrieveRequest request) throws IOException,InterruptedException {return retrieve(request,new RequestOptions());}
public static class AdminMailServersCurrentUpdateRequest extends Request {
public AdminMailServersCurrentUpdateRequest body(Models.Admin_OpenapifacadeMailServerWrite value) {this.body=value;return this;}
}
public Response update(AdminMailServersCurrentUpdateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIUpdateMailServer",request,options);}
public Response update(AdminMailServersCurrentUpdateRequest request) throws IOException,InterruptedException {return update(request,new RequestOptions());}
}
