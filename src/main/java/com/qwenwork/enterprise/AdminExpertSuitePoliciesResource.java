package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminExpertSuitePoliciesResource {
protected final Client client;
public AdminExpertSuitePoliciesResource(Client client) {this.client=client;}
public static class AdminExpertSuitePoliciesListRequest extends Request {
public AdminExpertSuitePoliciesListRequest body(Object value) {this.body=value;return this;}
public AdminExpertSuitePoliciesListRequest withKeyword(String value) { query.put("keyword", value);return this; }
public AdminExpertSuitePoliciesListRequest withPage(Long value) { query.put("page", value);return this; }
public AdminExpertSuitePoliciesListRequest withPageSize(Long value) { query.put("page_size", value);return this; }
}
public Response list(AdminExpertSuitePoliciesListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIListExpertSuitePolicies",request,options);}
public Response list(AdminExpertSuitePoliciesListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
public void iterate(AdminExpertSuitePoliciesListRequest request, RequestOptions options, java.util.function.Predicate<Object> consumer) throws IOException,InterruptedException {client.iterate("openAPIListExpertSuitePolicies",request,options,consumer);}
public static class AdminExpertSuitePoliciesCreateRequest extends Request {
public AdminExpertSuitePoliciesCreateRequest body(Models.Admin_OpenapifacadePolicyWrite value) {this.body=value;return this;}
public AdminExpertSuitePoliciesCreateRequest withIdempotencyKey(String value) { headers.put("Idempotency-Key", value);return this; }
}
public Response create(AdminExpertSuitePoliciesCreateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPICreateExpertSuitePolicy",request,options);}
public Response create(AdminExpertSuitePoliciesCreateRequest request) throws IOException,InterruptedException {return create(request,new RequestOptions());}
public static class AdminExpertSuitePoliciesUpdateRequest extends Request {
public AdminExpertSuitePoliciesUpdateRequest body(Models.Admin_OpenapifacadePolicyWrite value) {this.body=value;return this;}
public AdminExpertSuitePoliciesUpdateRequest withPolicyId(String value) { path.put("policyId", value);return this; }
}
public Response update(AdminExpertSuitePoliciesUpdateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIUpdateExpertSuitePolicy",request,options);}
public Response update(AdminExpertSuitePoliciesUpdateRequest request) throws IOException,InterruptedException {return update(request,new RequestOptions());}
public static class AdminExpertSuitePoliciesDeleteRequest extends Request {
public AdminExpertSuitePoliciesDeleteRequest body(Object value) {this.body=value;return this;}
public AdminExpertSuitePoliciesDeleteRequest withPolicyId(String value) { path.put("policyId", value);return this; }
}
public Response delete(AdminExpertSuitePoliciesDeleteRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIDeleteExpertSuitePolicy",request,options);}
public Response delete(AdminExpertSuitePoliciesDeleteRequest request) throws IOException,InterruptedException {return delete(request,new RequestOptions());}
}
