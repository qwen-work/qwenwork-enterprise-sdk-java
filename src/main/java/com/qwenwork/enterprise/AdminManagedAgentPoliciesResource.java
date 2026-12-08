package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminManagedAgentPoliciesResource {
protected final Client client;
public AdminManagedAgentPoliciesResource(Client client) {this.client=client;}
public static class AdminManagedAgentPoliciesListRequest extends Request {
public AdminManagedAgentPoliciesListRequest body(Object value) {this.body=value;return this;}
public AdminManagedAgentPoliciesListRequest withKeyword(String value) { query.put("keyword", value);return this; }
public AdminManagedAgentPoliciesListRequest withPage(Long value) { query.put("page", value);return this; }
public AdminManagedAgentPoliciesListRequest withPageSize(Long value) { query.put("page_size", value);return this; }
}
public Response list(AdminManagedAgentPoliciesListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIListManagedAgentPolicies",request,options);}
public Response list(AdminManagedAgentPoliciesListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
public void iterate(AdminManagedAgentPoliciesListRequest request, RequestOptions options, java.util.function.Predicate<Object> consumer) throws IOException,InterruptedException {client.iterate("openAPIListManagedAgentPolicies",request,options,consumer);}
public static class AdminManagedAgentPoliciesCreateRequest extends Request {
public AdminManagedAgentPoliciesCreateRequest body(Models.Admin_OpenapifacadePolicyWrite value) {this.body=value;return this;}
public AdminManagedAgentPoliciesCreateRequest withIdempotencyKey(String value) { headers.put("Idempotency-Key", value);return this; }
}
public Response create(AdminManagedAgentPoliciesCreateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPICreateManagedAgentPolicy",request,options);}
public Response create(AdminManagedAgentPoliciesCreateRequest request) throws IOException,InterruptedException {return create(request,new RequestOptions());}
public static class AdminManagedAgentPoliciesUpdateRequest extends Request {
public AdminManagedAgentPoliciesUpdateRequest body(Models.Admin_OpenapifacadePolicyWrite value) {this.body=value;return this;}
public AdminManagedAgentPoliciesUpdateRequest withPolicyId(String value) { path.put("policyId", value);return this; }
}
public Response update(AdminManagedAgentPoliciesUpdateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIUpdateManagedAgentPolicy",request,options);}
public Response update(AdminManagedAgentPoliciesUpdateRequest request) throws IOException,InterruptedException {return update(request,new RequestOptions());}
public static class AdminManagedAgentPoliciesDeleteRequest extends Request {
public AdminManagedAgentPoliciesDeleteRequest body(Object value) {this.body=value;return this;}
public AdminManagedAgentPoliciesDeleteRequest withPolicyId(String value) { path.put("policyId", value);return this; }
}
public Response delete(AdminManagedAgentPoliciesDeleteRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIDeleteManagedAgentPolicy",request,options);}
public Response delete(AdminManagedAgentPoliciesDeleteRequest request) throws IOException,InterruptedException {return delete(request,new RequestOptions());}
}
