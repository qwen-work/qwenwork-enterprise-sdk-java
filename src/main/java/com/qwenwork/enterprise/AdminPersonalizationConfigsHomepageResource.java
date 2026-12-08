package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminPersonalizationConfigsHomepageResource {
protected final Client client;
public AdminPersonalizationConfigsHomepageResource(Client client) {this.client=client;}
public static class AdminPersonalizationConfigsHomepageRetrieveRequest extends Request {
public AdminPersonalizationConfigsHomepageRetrieveRequest body(Object value) {this.body=value;return this;}
}
public Response retrieve(AdminPersonalizationConfigsHomepageRetrieveRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIGetPersonalizationHomepage",request,options);}
public Response retrieve(AdminPersonalizationConfigsHomepageRetrieveRequest request) throws IOException,InterruptedException {return retrieve(request,new RequestOptions());}
public static class AdminPersonalizationConfigsHomepagePublicationsRequest extends Request {
public AdminPersonalizationConfigsHomepagePublicationsRequest body(Models.Admin_OpenapiopenAPIHomepageWrite value) {this.body=value;return this;}
}
public Response publications(AdminPersonalizationConfigsHomepagePublicationsRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIPublishPersonalizationHomepage",request,options);}
public Response publications(AdminPersonalizationConfigsHomepagePublicationsRequest request) throws IOException,InterruptedException {return publications(request,new RequestOptions());}
}
