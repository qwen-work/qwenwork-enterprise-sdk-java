package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminConnectorPoliciesResource {
protected final Client client;
public AdminConnectorPoliciesResource(Client client) {this.client=client;}
public static class AdminConnectorPoliciesListRequest extends Request {
public AdminConnectorPoliciesListRequest body(Object value) {this.body=value;return this;}
public AdminConnectorPoliciesListRequest withKeyword(String value) { query.put("keyword", value);return this; }
public AdminConnectorPoliciesListRequest withPage(Long value) { query.put("page", value);return this; }
public AdminConnectorPoliciesListRequest withPageSize(Long value) { query.put("page_size", value);return this; }
}
public Response list(AdminConnectorPoliciesListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIListConnectorPolicies",request,options);}
public Response list(AdminConnectorPoliciesListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
public void iterate(AdminConnectorPoliciesListRequest request, RequestOptions options, java.util.function.Predicate<Object> consumer) throws IOException,InterruptedException {client.iterate("openAPIListConnectorPolicies",request,options,consumer);}
public static class AdminConnectorPoliciesCreateRequest extends Request {
public AdminConnectorPoliciesCreateRequest body(Models.Admin_OpenapifacadePolicyWrite value) {this.body=value;return this;}
public AdminConnectorPoliciesCreateRequest withIdempotencyKey(String value) { headers.put("Idempotency-Key", value);return this; }
}
public Response create(AdminConnectorPoliciesCreateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPICreateConnectorPolicy",request,options);}
public Response create(AdminConnectorPoliciesCreateRequest request) throws IOException,InterruptedException {return create(request,new RequestOptions());}
public static class AdminConnectorPoliciesUpdateRequest extends Request {
public AdminConnectorPoliciesUpdateRequest body(Models.Admin_OpenapifacadePolicyWrite value) {this.body=value;return this;}
public AdminConnectorPoliciesUpdateRequest withPolicyId(String value) { path.put("policyId", value);return this; }
}
public Response update(AdminConnectorPoliciesUpdateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIUpdateConnectorPolicy",request,options);}
public Response update(AdminConnectorPoliciesUpdateRequest request) throws IOException,InterruptedException {return update(request,new RequestOptions());}
public static class AdminConnectorPoliciesDeleteRequest extends Request {
public AdminConnectorPoliciesDeleteRequest body(Object value) {this.body=value;return this;}
public AdminConnectorPoliciesDeleteRequest withPolicyId(String value) { path.put("policyId", value);return this; }
}
public Response delete(AdminConnectorPoliciesDeleteRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIDeleteConnectorPolicy",request,options);}
public Response delete(AdminConnectorPoliciesDeleteRequest request) throws IOException,InterruptedException {return delete(request,new RequestOptions());}
}
