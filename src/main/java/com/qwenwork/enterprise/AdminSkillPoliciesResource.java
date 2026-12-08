package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminSkillPoliciesResource {
protected final Client client;
public AdminSkillPoliciesResource(Client client) {this.client=client;}
public static class AdminSkillPoliciesListRequest extends Request {
public AdminSkillPoliciesListRequest body(Object value) {this.body=value;return this;}
public AdminSkillPoliciesListRequest withKeyword(String value) { query.put("keyword", value);return this; }
public AdminSkillPoliciesListRequest withPage(Long value) { query.put("page", value);return this; }
public AdminSkillPoliciesListRequest withPageSize(Long value) { query.put("page_size", value);return this; }
}
public Response list(AdminSkillPoliciesListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIListSkillPolicies",request,options);}
public Response list(AdminSkillPoliciesListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
public void iterate(AdminSkillPoliciesListRequest request, RequestOptions options, java.util.function.Predicate<Object> consumer) throws IOException,InterruptedException {client.iterate("openAPIListSkillPolicies",request,options,consumer);}
public static class AdminSkillPoliciesCreateRequest extends Request {
public AdminSkillPoliciesCreateRequest body(Models.Admin_OpenapifacadePolicyWrite value) {this.body=value;return this;}
public AdminSkillPoliciesCreateRequest withIdempotencyKey(String value) { headers.put("Idempotency-Key", value);return this; }
}
public Response create(AdminSkillPoliciesCreateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPICreateSkillPolicy",request,options);}
public Response create(AdminSkillPoliciesCreateRequest request) throws IOException,InterruptedException {return create(request,new RequestOptions());}
public static class AdminSkillPoliciesUpdateRequest extends Request {
public AdminSkillPoliciesUpdateRequest body(Models.Admin_OpenapifacadePolicyWrite value) {this.body=value;return this;}
public AdminSkillPoliciesUpdateRequest withPolicyId(String value) { path.put("policyId", value);return this; }
}
public Response update(AdminSkillPoliciesUpdateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIUpdateSkillPolicy",request,options);}
public Response update(AdminSkillPoliciesUpdateRequest request) throws IOException,InterruptedException {return update(request,new RequestOptions());}
public static class AdminSkillPoliciesDeleteRequest extends Request {
public AdminSkillPoliciesDeleteRequest body(Object value) {this.body=value;return this;}
public AdminSkillPoliciesDeleteRequest withPolicyId(String value) { path.put("policyId", value);return this; }
}
public Response delete(AdminSkillPoliciesDeleteRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIDeleteSkillPolicy",request,options);}
public Response delete(AdminSkillPoliciesDeleteRequest request) throws IOException,InterruptedException {return delete(request,new RequestOptions());}
}
