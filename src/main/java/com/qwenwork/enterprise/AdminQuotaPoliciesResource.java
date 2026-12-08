package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminQuotaPoliciesResource {
protected final Client client;
public AdminQuotaPoliciesResource(Client client) {this.client=client;}
public static class AdminQuotaPoliciesListRequest extends Request {
public AdminQuotaPoliciesListRequest body(Object value) {this.body=value;return this;}
public AdminQuotaPoliciesListRequest withKeyword(String value) { query.put("keyword", value);return this; }
public AdminQuotaPoliciesListRequest withPage(Long value) { query.put("page", value);return this; }
public AdminQuotaPoliciesListRequest withPageSize(Long value) { query.put("page_size", value);return this; }
}
public Response list(AdminQuotaPoliciesListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIListQuotaPolicies",request,options);}
public Response list(AdminQuotaPoliciesListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
public void iterate(AdminQuotaPoliciesListRequest request, RequestOptions options, java.util.function.Predicate<Object> consumer) throws IOException,InterruptedException {client.iterate("openAPIListQuotaPolicies",request,options,consumer);}
public static class AdminQuotaPoliciesCreateRequest extends Request {
public AdminQuotaPoliciesCreateRequest body(Models.Admin_OpenapifacadeQuotaPolicyCreate value) {this.body=value;return this;}
}
public Response create(AdminQuotaPoliciesCreateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPICreateQuotaPolicy",request,options);}
public Response create(AdminQuotaPoliciesCreateRequest request) throws IOException,InterruptedException {return create(request,new RequestOptions());}
public static class AdminQuotaPoliciesUpdateRequest extends Request {
public AdminQuotaPoliciesUpdateRequest body(Models.Admin_OpenapifacadeQuotaPolicyPatch value) {this.body=value;return this;}
public AdminQuotaPoliciesUpdateRequest withPolicyId(Long value) { path.put("policyId", value);return this; }
}
public Response update(AdminQuotaPoliciesUpdateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIUpdateQuotaPolicy",request,options);}
public Response update(AdminQuotaPoliciesUpdateRequest request) throws IOException,InterruptedException {return update(request,new RequestOptions());}
public static class AdminQuotaPoliciesDeleteRequest extends Request {
public AdminQuotaPoliciesDeleteRequest body(Object value) {this.body=value;return this;}
public AdminQuotaPoliciesDeleteRequest withPolicyId(Long value) { path.put("policyId", value);return this; }
}
public Response delete(AdminQuotaPoliciesDeleteRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIDeleteQuotaPolicy",request,options);}
public Response delete(AdminQuotaPoliciesDeleteRequest request) throws IOException,InterruptedException {return delete(request,new RequestOptions());}
}
