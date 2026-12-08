package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminUsersResource {
protected final Client client;
public AdminUsersResource(Client client) {this.client=client;}
public AdminUsersSeatResource seat() { return new AdminUsersSeatResource(client); }
public AdminUsersStatusResource status() { return new AdminUsersStatusResource(client); }
public static class AdminUsersListRequest extends Request {
public AdminUsersListRequest body(Object value) {this.body=value;return this;}
public AdminUsersListRequest withSortOrder(String value) { query.put("sort_order", value);return this; }
public AdminUsersListRequest withIncludeDescendants(Boolean value) { query.put("include_descendants", value);return this; }
public AdminUsersListRequest withThirdPartyUserIds(java.util.List<String> value) { query.put("third_party_user_ids", value);return this; }
public AdminUsersListRequest withKeyword(String value) { query.put("keyword", value);return this; }
public AdminUsersListRequest withDepartmentId(String value) { query.put("department_id", value);return this; }
public AdminUsersListRequest withStatus(String value) { query.put("status", value);return this; }
public AdminUsersListRequest withSeatStatus(String value) { query.put("seat_status", value);return this; }
public AdminUsersListRequest withPage(Long value) { query.put("page", value);return this; }
public AdminUsersListRequest withPageSize(Long value) { query.put("page_size", value);return this; }
}
public Response list(AdminUsersListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIListUsers",request,options);}
public Response list(AdminUsersListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
public void iterate(AdminUsersListRequest request, RequestOptions options, java.util.function.Predicate<Object> consumer) throws IOException,InterruptedException {client.iterate("openAPIListUsers",request,options,consumer);}
public static class AdminUsersCreateRequest extends Request {
public AdminUsersCreateRequest body(Models.Admin_OpenapifacadeUserCreate value) {this.body=value;return this;}
public AdminUsersCreateRequest withIdempotencyKey(String value) { headers.put("Idempotency-Key", value);return this; }
}
public Response create(AdminUsersCreateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPICreateUser",request,options);}
public Response create(AdminUsersCreateRequest request) throws IOException,InterruptedException {return create(request,new RequestOptions());}
public static class AdminUsersUpdateRequest extends Request {
public AdminUsersUpdateRequest body(Models.Admin_OpenapifacadeUserPatch value) {this.body=value;return this;}
public AdminUsersUpdateRequest withUserId(String value) { path.put("userId", value);return this; }
public AdminUsersUpdateRequest withIdempotencyKey(String value) { headers.put("Idempotency-Key", value);return this; }
}
public Response update(AdminUsersUpdateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIUpdateUser",request,options);}
public Response update(AdminUsersUpdateRequest request) throws IOException,InterruptedException {return update(request,new RequestOptions());}
public static class AdminUsersDeleteRequest extends Request {
public AdminUsersDeleteRequest body(Object value) {this.body=value;return this;}
public AdminUsersDeleteRequest withUserId(String value) { path.put("userId", value);return this; }
public AdminUsersDeleteRequest withIdempotencyKey(String value) { headers.put("Idempotency-Key", value);return this; }
}
public Response delete(AdminUsersDeleteRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIDeleteUser",request,options);}
public Response delete(AdminUsersDeleteRequest request) throws IOException,InterruptedException {return delete(request,new RequestOptions());}
public static class AdminUsersActivateRequest extends Request {
public AdminUsersActivateRequest body(Object value) {this.body=value;return this;}
public AdminUsersActivateRequest withUserId(String value) { path.put("userId", value);return this; }
}
public Response activate(AdminUsersActivateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIActivateUser",request,options);}
public Response activate(AdminUsersActivateRequest request) throws IOException,InterruptedException {return activate(request,new RequestOptions());}
}
