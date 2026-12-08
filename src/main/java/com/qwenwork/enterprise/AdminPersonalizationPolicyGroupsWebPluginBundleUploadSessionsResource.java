package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminPersonalizationPolicyGroupsWebPluginBundleUploadSessionsResource {
protected final Client client;
public AdminPersonalizationPolicyGroupsWebPluginBundleUploadSessionsResource(Client client) {this.client=client;}
public static class AdminPersonalizationPolicyGroupsWebPluginBundleUploadSessionsCreateRequest extends Request {
public AdminPersonalizationPolicyGroupsWebPluginBundleUploadSessionsCreateRequest body(Models.Admin_PublicPolicyUploadInputBody value) {this.body=value;return this;}
public AdminPersonalizationPolicyGroupsWebPluginBundleUploadSessionsCreateRequest withGroupId(String value) { path.put("group_id", value);return this; }
public AdminPersonalizationPolicyGroupsWebPluginBundleUploadSessionsCreateRequest withIdempotencyKey(String value) { headers.put("Idempotency-Key", value);return this; }
}
public Response create(AdminPersonalizationPolicyGroupsWebPluginBundleUploadSessionsCreateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPICreatePolicyWebPluginBundleUploadSession",request,options);}
public Response create(AdminPersonalizationPolicyGroupsWebPluginBundleUploadSessionsCreateRequest request) throws IOException,InterruptedException {return create(request,new RequestOptions());}
}
