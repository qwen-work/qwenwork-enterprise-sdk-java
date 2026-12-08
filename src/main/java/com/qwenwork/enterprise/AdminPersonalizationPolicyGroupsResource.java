package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminPersonalizationPolicyGroupsResource {
protected final Client client;
public AdminPersonalizationPolicyGroupsResource(Client client) {this.client=client;}
public AdminPersonalizationPolicyGroupsWebPluginBundleUploadSessionsResource webPluginBundleUploadSessions() { return new AdminPersonalizationPolicyGroupsWebPluginBundleUploadSessionsResource(client); }
public static class AdminPersonalizationPolicyGroupsListRequest extends Request {
public AdminPersonalizationPolicyGroupsListRequest body(Object value) {this.body=value;return this;}
}
public Response list(AdminPersonalizationPolicyGroupsListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIListPersonalizationPolicyGroups",request,options);}
public Response list(AdminPersonalizationPolicyGroupsListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
public static class AdminPersonalizationPolicyGroupsCreateRequest extends Request {
public AdminPersonalizationPolicyGroupsCreateRequest body(Models.Admin_PersonalizationPolicyCreateRequest value) {this.body=value;return this;}
public AdminPersonalizationPolicyGroupsCreateRequest withIdempotencyKey(String value) { headers.put("Idempotency-Key", value);return this; }
}
public Response create(AdminPersonalizationPolicyGroupsCreateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPICreatePersonalizationPolicyGroup",request,options);}
public Response create(AdminPersonalizationPolicyGroupsCreateRequest request) throws IOException,InterruptedException {return create(request,new RequestOptions());}
public static class AdminPersonalizationPolicyGroupsRetrieveRequest extends Request {
public AdminPersonalizationPolicyGroupsRetrieveRequest body(Object value) {this.body=value;return this;}
public AdminPersonalizationPolicyGroupsRetrieveRequest withGroupId(String value) { path.put("group_id", value);return this; }
public AdminPersonalizationPolicyGroupsRetrieveRequest withSections(String value) { query.put("sections", value);return this; }
}
public Response retrieve(AdminPersonalizationPolicyGroupsRetrieveRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIGetPersonalizationPolicyGroup",request,options);}
public Response retrieve(AdminPersonalizationPolicyGroupsRetrieveRequest request) throws IOException,InterruptedException {return retrieve(request,new RequestOptions());}
public static class AdminPersonalizationPolicyGroupsUpdateRequest extends Request {
public AdminPersonalizationPolicyGroupsUpdateRequest body(Models.Admin_PersonalizationPolicyUpdateRequest value) {this.body=value;return this;}
public AdminPersonalizationPolicyGroupsUpdateRequest withGroupId(String value) { path.put("group_id", value);return this; }
}
public Response update(AdminPersonalizationPolicyGroupsUpdateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIUpdatePersonalizationPolicyGroup",request,options);}
public Response update(AdminPersonalizationPolicyGroupsUpdateRequest request) throws IOException,InterruptedException {return update(request,new RequestOptions());}
public static class AdminPersonalizationPolicyGroupsDeleteRequest extends Request {
public AdminPersonalizationPolicyGroupsDeleteRequest body(Models.Admin_PersonalizationPolicyDeleteRequest value) {this.body=value;return this;}
public AdminPersonalizationPolicyGroupsDeleteRequest withGroupId(String value) { path.put("group_id", value);return this; }
}
public Response delete(AdminPersonalizationPolicyGroupsDeleteRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIDeletePersonalizationPolicyGroup",request,options);}
public Response delete(AdminPersonalizationPolicyGroupsDeleteRequest request) throws IOException,InterruptedException {return delete(request,new RequestOptions());}
}
