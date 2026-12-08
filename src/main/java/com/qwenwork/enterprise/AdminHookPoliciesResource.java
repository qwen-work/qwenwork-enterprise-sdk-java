package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminHookPoliciesResource {
protected final Client client;
public AdminHookPoliciesResource(Client client) {this.client=client;}
public static class AdminHookPoliciesListRequest extends Request {
public AdminHookPoliciesListRequest body(Object value) {this.body=value;return this;}
public AdminHookPoliciesListRequest withPage(Long value) { query.put("page", value);return this; }
public AdminHookPoliciesListRequest withPageSize(Long value) { query.put("page_size", value);return this; }
}
public Response list(AdminHookPoliciesListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIListHookPolicies",request,options);}
public Response list(AdminHookPoliciesListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
public void iterate(AdminHookPoliciesListRequest request, RequestOptions options, java.util.function.Predicate<Object> consumer) throws IOException,InterruptedException {client.iterate("openAPIListHookPolicies",request,options,consumer);}
public static class AdminHookPoliciesCreateRequest extends Request {
public AdminHookPoliciesCreateRequest body(Models.Admin_OpenapifacadeHookPolicyWrite value) {this.body=value;return this;}
public AdminHookPoliciesCreateRequest withIdempotencyKey(String value) { headers.put("Idempotency-Key", value);return this; }
}
public Response create(AdminHookPoliciesCreateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPICreateHookPolicy",request,options);}
public Response create(AdminHookPoliciesCreateRequest request) throws IOException,InterruptedException {return create(request,new RequestOptions());}
public static class AdminHookPoliciesUpdateRequest extends Request {
public AdminHookPoliciesUpdateRequest body(Models.Admin_OpenapifacadeHookPolicyWrite value) {this.body=value;return this;}
public AdminHookPoliciesUpdateRequest withPolicyId(String value) { path.put("policyId", value);return this; }
}
public Response update(AdminHookPoliciesUpdateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIUpdateHookPolicy",request,options);}
public Response update(AdminHookPoliciesUpdateRequest request) throws IOException,InterruptedException {return update(request,new RequestOptions());}
public static class AdminHookPoliciesDeleteRequest extends Request {
public AdminHookPoliciesDeleteRequest body(Object value) {this.body=value;return this;}
public AdminHookPoliciesDeleteRequest withPolicyId(String value) { path.put("policyId", value);return this; }
}
public Response delete(AdminHookPoliciesDeleteRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIDeleteHookPolicy",request,options);}
public Response delete(AdminHookPoliciesDeleteRequest request) throws IOException,InterruptedException {return delete(request,new RequestOptions());}
}
