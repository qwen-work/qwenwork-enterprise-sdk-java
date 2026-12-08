package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminUserGroupsResource {
protected final Client client;
public AdminUserGroupsResource(Client client) {this.client=client;}
public static class AdminUserGroupsListRequest extends Request {
public AdminUserGroupsListRequest body(Object value) {this.body=value;return this;}
public AdminUserGroupsListRequest withKeyword(String value) { query.put("keyword", value);return this; }
public AdminUserGroupsListRequest withPage(Long value) { query.put("page", value);return this; }
public AdminUserGroupsListRequest withPageSize(Long value) { query.put("page_size", value);return this; }
}
public Response list(AdminUserGroupsListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIListUserGroups",request,options);}
public Response list(AdminUserGroupsListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
public void iterate(AdminUserGroupsListRequest request, RequestOptions options, java.util.function.Predicate<Object> consumer) throws IOException,InterruptedException {client.iterate("openAPIListUserGroups",request,options,consumer);}
public static class AdminUserGroupsCreateRequest extends Request {
public AdminUserGroupsCreateRequest body(Models.Admin_OpenapifacadeUserGroupWrite value) {this.body=value;return this;}
public AdminUserGroupsCreateRequest withIdempotencyKey(String value) { headers.put("Idempotency-Key", value);return this; }
}
public Response create(AdminUserGroupsCreateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPICreateUserGroup",request,options);}
public Response create(AdminUserGroupsCreateRequest request) throws IOException,InterruptedException {return create(request,new RequestOptions());}
public static class AdminUserGroupsUpdateRequest extends Request {
public AdminUserGroupsUpdateRequest body(Models.Admin_OpenapifacadeUserGroupWrite value) {this.body=value;return this;}
public AdminUserGroupsUpdateRequest withGroupId(String value) { path.put("groupId", value);return this; }
}
public Response update(AdminUserGroupsUpdateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIUpdateUserGroup",request,options);}
public Response update(AdminUserGroupsUpdateRequest request) throws IOException,InterruptedException {return update(request,new RequestOptions());}
public static class AdminUserGroupsDeleteRequest extends Request {
public AdminUserGroupsDeleteRequest body(Object value) {this.body=value;return this;}
public AdminUserGroupsDeleteRequest withGroupId(String value) { path.put("groupId", value);return this; }
}
public Response delete(AdminUserGroupsDeleteRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIDeleteUserGroup",request,options);}
public Response delete(AdminUserGroupsDeleteRequest request) throws IOException,InterruptedException {return delete(request,new RequestOptions());}
}
