package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminPersonalizationConfigsLoginResource {
protected final Client client;
public AdminPersonalizationConfigsLoginResource(Client client) {this.client=client;}
public static class AdminPersonalizationConfigsLoginRetrieveRequest extends Request {
public AdminPersonalizationConfigsLoginRetrieveRequest body(Object value) {this.body=value;return this;}
}
public Response retrieve(AdminPersonalizationConfigsLoginRetrieveRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIGetPersonalizationLogin",request,options);}
public Response retrieve(AdminPersonalizationConfigsLoginRetrieveRequest request) throws IOException,InterruptedException {return retrieve(request,new RequestOptions());}
public static class AdminPersonalizationConfigsLoginPublicationsRequest extends Request {
public AdminPersonalizationConfigsLoginPublicationsRequest body(Models.Admin_OpenapiopenAPILoginWrite value) {this.body=value;return this;}
}
public Response publications(AdminPersonalizationConfigsLoginPublicationsRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIPublishPersonalizationLogin",request,options);}
public Response publications(AdminPersonalizationConfigsLoginPublicationsRequest request) throws IOException,InterruptedException {return publications(request,new RequestOptions());}
}
