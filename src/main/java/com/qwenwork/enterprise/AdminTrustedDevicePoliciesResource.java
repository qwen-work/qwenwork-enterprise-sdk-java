package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminTrustedDevicePoliciesResource {
protected final Client client;
public AdminTrustedDevicePoliciesResource(Client client) {this.client=client;}
public static class AdminTrustedDevicePoliciesListRequest extends Request {
public AdminTrustedDevicePoliciesListRequest body(Object value) {this.body=value;return this;}
public AdminTrustedDevicePoliciesListRequest withPage(Long value) { query.put("page", value);return this; }
public AdminTrustedDevicePoliciesListRequest withPageSize(Long value) { query.put("page_size", value);return this; }
}
public Response list(AdminTrustedDevicePoliciesListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIListTrustedDevicePolicies",request,options);}
public Response list(AdminTrustedDevicePoliciesListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
public void iterate(AdminTrustedDevicePoliciesListRequest request, RequestOptions options, java.util.function.Predicate<Object> consumer) throws IOException,InterruptedException {client.iterate("openAPIListTrustedDevicePolicies",request,options,consumer);}
public static class AdminTrustedDevicePoliciesCreateRequest extends Request {
public AdminTrustedDevicePoliciesCreateRequest body(Models.Admin_OpenapifacadeTrustedDevicePolicyCreate value) {this.body=value;return this;}
public AdminTrustedDevicePoliciesCreateRequest withIdempotencyKey(String value) { headers.put("Idempotency-Key", value);return this; }
}
public Response create(AdminTrustedDevicePoliciesCreateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPICreateTrustedDevicePolicy",request,options);}
public Response create(AdminTrustedDevicePoliciesCreateRequest request) throws IOException,InterruptedException {return create(request,new RequestOptions());}
public static class AdminTrustedDevicePoliciesEvaluationsRequest extends Request {
public AdminTrustedDevicePoliciesEvaluationsRequest body(Models.Admin_OpenapifacadeTrustedDevicePolicyEvaluation value) {this.body=value;return this;}
}
public Response evaluations(AdminTrustedDevicePoliciesEvaluationsRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIEvaluateTrustedDevicePolicy",request,options);}
public Response evaluations(AdminTrustedDevicePoliciesEvaluationsRequest request) throws IOException,InterruptedException {return evaluations(request,new RequestOptions());}
public static class AdminTrustedDevicePoliciesUpdateRequest extends Request {
public AdminTrustedDevicePoliciesUpdateRequest body(Models.Admin_OpenapifacadeTrustedDevicePolicyUpdate value) {this.body=value;return this;}
public AdminTrustedDevicePoliciesUpdateRequest withPolicyId(String value) { path.put("policyId", value);return this; }
}
public Response update(AdminTrustedDevicePoliciesUpdateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIUpdateTrustedDevicePolicy",request,options);}
public Response update(AdminTrustedDevicePoliciesUpdateRequest request) throws IOException,InterruptedException {return update(request,new RequestOptions());}
public static class AdminTrustedDevicePoliciesDeleteRequest extends Request {
public AdminTrustedDevicePoliciesDeleteRequest body(Object value) {this.body=value;return this;}
public AdminTrustedDevicePoliciesDeleteRequest withPolicyId(String value) { path.put("policyId", value);return this; }
public AdminTrustedDevicePoliciesDeleteRequest withVersion(Long value) { query.put("version", value);return this; }
}
public Response delete(AdminTrustedDevicePoliciesDeleteRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIDeleteTrustedDevicePolicy",request,options);}
public Response delete(AdminTrustedDevicePoliciesDeleteRequest request) throws IOException,InterruptedException {return delete(request,new RequestOptions());}
}
