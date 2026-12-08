package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminConnectorAccessPolicyResource {
protected final Client client;
public AdminConnectorAccessPolicyResource(Client client) {this.client=client;}
public static class AdminConnectorAccessPolicyRetrieveRequest extends Request {
public AdminConnectorAccessPolicyRetrieveRequest body(Object value) {this.body=value;return this;}
}
public Response retrieve(AdminConnectorAccessPolicyRetrieveRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIGetConnectorAccessPolicy",request,options);}
public Response retrieve(AdminConnectorAccessPolicyRetrieveRequest request) throws IOException,InterruptedException {return retrieve(request,new RequestOptions());}
public static class AdminConnectorAccessPolicyUpdateRequest extends Request {
public AdminConnectorAccessPolicyUpdateRequest body(Models.Admin_OpenapifacadeConnectorAccessPolicyUpdate value) {this.body=value;return this;}
}
public Response update(AdminConnectorAccessPolicyUpdateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIUpdateConnectorAccessPolicy",request,options);}
public Response update(AdminConnectorAccessPolicyUpdateRequest request) throws IOException,InterruptedException {return update(request,new RequestOptions());}
}
