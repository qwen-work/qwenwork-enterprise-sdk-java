package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminPolicyDeliveryConfigsResource {
protected final Client client;
public AdminPolicyDeliveryConfigsResource(Client client) {this.client=client;}
public static class AdminPolicyDeliveryConfigsListRequest extends Request {
public AdminPolicyDeliveryConfigsListRequest body(Object value) {this.body=value;return this;}
public AdminPolicyDeliveryConfigsListRequest withPolicyType(String value) { query.put("policy_type", value);return this; }
public AdminPolicyDeliveryConfigsListRequest withPolicyIds(String value) { query.put("policy_ids", value);return this; }
}
public Response list(AdminPolicyDeliveryConfigsListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIListPolicyDeliveryConfigs",request,options);}
public Response list(AdminPolicyDeliveryConfigsListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
public static class AdminPolicyDeliveryConfigsUpdateRequest extends Request {
public AdminPolicyDeliveryConfigsUpdateRequest body(Models.Admin_OpenapifacadePolicyDeliveryWrite value) {this.body=value;return this;}
public AdminPolicyDeliveryConfigsUpdateRequest withPolicyId(String value) { path.put("policy_id", value);return this; }
}
public Response update(AdminPolicyDeliveryConfigsUpdateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIPutPolicyDeliveryConfig",request,options);}
public Response update(AdminPolicyDeliveryConfigsUpdateRequest request) throws IOException,InterruptedException {return update(request,new RequestOptions());}
}
