package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminOrganizationAccessDomainResource {
protected final Client client;
public AdminOrganizationAccessDomainResource(Client client) {this.client=client;}
public static class AdminOrganizationAccessDomainRetrieveRequest extends Request {
public AdminOrganizationAccessDomainRetrieveRequest body(Object value) {this.body=value;return this;}
}
public Response retrieve(AdminOrganizationAccessDomainRetrieveRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIGetOrganizationAccessDomain",request,options);}
public Response retrieve(AdminOrganizationAccessDomainRetrieveRequest request) throws IOException,InterruptedException {return retrieve(request,new RequestOptions());}
}
