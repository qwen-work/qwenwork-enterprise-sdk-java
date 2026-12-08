package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminModelPoliciesResource {
protected final Client client;
public AdminModelPoliciesResource(Client client) {this.client=client;}
public static class AdminModelPoliciesListRequest extends Request {
public AdminModelPoliciesListRequest body(Object value) {this.body=value;return this;}
public AdminModelPoliciesListRequest withKeyword(String value) { query.put("keyword", value);return this; }
public AdminModelPoliciesListRequest withPage(Long value) { query.put("page", value);return this; }
public AdminModelPoliciesListRequest withPageSize(Long value) { query.put("page_size", value);return this; }
}
public Response list(AdminModelPoliciesListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIListModelPolicies",request,options);}
public Response list(AdminModelPoliciesListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
public void iterate(AdminModelPoliciesListRequest request, RequestOptions options, java.util.function.Predicate<Object> consumer) throws IOException,InterruptedException {client.iterate("openAPIListModelPolicies",request,options,consumer);}
public static class AdminModelPoliciesCreateRequest extends Request {
public AdminModelPoliciesCreateRequest body(Models.Admin_OpenapifacadePolicyWrite value) {this.body=value;return this;}
public AdminModelPoliciesCreateRequest withIdempotencyKey(String value) { headers.put("Idempotency-Key", value);return this; }
}
public Response create(AdminModelPoliciesCreateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPICreateModelPolicy",request,options);}
public Response create(AdminModelPoliciesCreateRequest request) throws IOException,InterruptedException {return create(request,new RequestOptions());}
public static class AdminModelPoliciesUpdateRequest extends Request {
public AdminModelPoliciesUpdateRequest body(Models.Admin_OpenapifacadePolicyWrite value) {this.body=value;return this;}
public AdminModelPoliciesUpdateRequest withPolicyId(String value) { path.put("policyId", value);return this; }
}
public Response update(AdminModelPoliciesUpdateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIUpdateModelPolicy",request,options);}
public Response update(AdminModelPoliciesUpdateRequest request) throws IOException,InterruptedException {return update(request,new RequestOptions());}
public static class AdminModelPoliciesDeleteRequest extends Request {
public AdminModelPoliciesDeleteRequest body(Object value) {this.body=value;return this;}
public AdminModelPoliciesDeleteRequest withPolicyId(String value) { path.put("policyId", value);return this; }
}
public Response delete(AdminModelPoliciesDeleteRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIDeleteModelPolicy",request,options);}
public Response delete(AdminModelPoliciesDeleteRequest request) throws IOException,InterruptedException {return delete(request,new RequestOptions());}
}
