package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminPersonalizationConfigsInputPlaceholderResource {
protected final Client client;
public AdminPersonalizationConfigsInputPlaceholderResource(Client client) {this.client=client;}
public static class AdminPersonalizationConfigsInputPlaceholderRetrieveRequest extends Request {
public AdminPersonalizationConfigsInputPlaceholderRetrieveRequest body(Object value) {this.body=value;return this;}
}
public Response retrieve(AdminPersonalizationConfigsInputPlaceholderRetrieveRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIGetPersonalizationInputPlaceholder",request,options);}
public Response retrieve(AdminPersonalizationConfigsInputPlaceholderRetrieveRequest request) throws IOException,InterruptedException {return retrieve(request,new RequestOptions());}
public static class AdminPersonalizationConfigsInputPlaceholderPublicationsRequest extends Request {
public AdminPersonalizationConfigsInputPlaceholderPublicationsRequest body(Models.Admin_OpenapiopenAPIPlaceholderWrite value) {this.body=value;return this;}
}
public Response publications(AdminPersonalizationConfigsInputPlaceholderPublicationsRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIPublishPersonalizationInputPlaceholder",request,options);}
public Response publications(AdminPersonalizationConfigsInputPlaceholderPublicationsRequest request) throws IOException,InterruptedException {return publications(request,new RequestOptions());}
}
