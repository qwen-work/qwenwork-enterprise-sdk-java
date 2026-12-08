package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminMailServersCurrentActivationResource {
protected final Client client;
public AdminMailServersCurrentActivationResource(Client client) {this.client=client;}
public static class AdminMailServersCurrentActivationUpdateRequest extends Request {
public AdminMailServersCurrentActivationUpdateRequest body(Models.Admin_OpenapifacadeMailServerActivation value) {this.body=value;return this;}
}
public Response update(AdminMailServersCurrentActivationUpdateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPISetMailServerActivation",request,options);}
public Response update(AdminMailServersCurrentActivationUpdateRequest request) throws IOException,InterruptedException {return update(request,new RequestOptions());}
}
