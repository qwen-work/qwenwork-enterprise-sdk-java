package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminOrganizationResource {
protected final Client client;
public AdminOrganizationResource(Client client) {this.client=client;}
public AdminOrganizationAccessDomainResource accessDomain() { return new AdminOrganizationAccessDomainResource(client); }
public static class AdminOrganizationRetrieveRequest extends Request {
public AdminOrganizationRetrieveRequest body(Object value) {this.body=value;return this;}
}
public Response retrieve(AdminOrganizationRetrieveRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIGetOrganization",request,options);}
public Response retrieve(AdminOrganizationRetrieveRequest request) throws IOException,InterruptedException {return retrieve(request,new RequestOptions());}
public static class AdminOrganizationUpdateRequest extends Request {
public AdminOrganizationUpdateRequest body(Models.Admin_OpenapifacadeOrganizationUpdate value) {this.body=value;return this;}
public AdminOrganizationUpdateRequest withIdempotencyKey(String value) { headers.put("Idempotency-Key", value);return this; }
}
public Response update(AdminOrganizationUpdateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIUpdateOrganization",request,options);}
public Response update(AdminOrganizationUpdateRequest request) throws IOException,InterruptedException {return update(request,new RequestOptions());}
}
