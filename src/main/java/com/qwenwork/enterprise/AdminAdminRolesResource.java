package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminAdminRolesResource {
protected final Client client;
public AdminAdminRolesResource(Client client) {this.client=client;}
public static class AdminAdminRolesListRequest extends Request {
public AdminAdminRolesListRequest body(Object value) {this.body=value;return this;}
public AdminAdminRolesListRequest withKeyword(String value) { query.put("keyword", value);return this; }
public AdminAdminRolesListRequest withPage(Long value) { query.put("page", value);return this; }
public AdminAdminRolesListRequest withPageSize(Long value) { query.put("page_size", value);return this; }
}
public Response list(AdminAdminRolesListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIListAdminRoles",request,options);}
public Response list(AdminAdminRolesListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
public void iterate(AdminAdminRolesListRequest request, RequestOptions options, java.util.function.Predicate<Object> consumer) throws IOException,InterruptedException {client.iterate("openAPIListAdminRoles",request,options,consumer);}
public static class AdminAdminRolesCreateRequest extends Request {
public AdminAdminRolesCreateRequest body(Models.Admin_OpenapifacadeAdminRoleWrite value) {this.body=value;return this;}
public AdminAdminRolesCreateRequest withIdempotencyKey(String value) { headers.put("Idempotency-Key", value);return this; }
}
public Response create(AdminAdminRolesCreateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPICreateAdminRole",request,options);}
public Response create(AdminAdminRolesCreateRequest request) throws IOException,InterruptedException {return create(request,new RequestOptions());}
public static class AdminAdminRolesUpdateRequest extends Request {
public AdminAdminRolesUpdateRequest body(Models.Admin_OpenapifacadeAdminRoleWrite value) {this.body=value;return this;}
public AdminAdminRolesUpdateRequest withRoleId(String value) { path.put("roleId", value);return this; }
}
public Response update(AdminAdminRolesUpdateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIUpdateAdminRole",request,options);}
public Response update(AdminAdminRolesUpdateRequest request) throws IOException,InterruptedException {return update(request,new RequestOptions());}
public static class AdminAdminRolesDeleteRequest extends Request {
public AdminAdminRolesDeleteRequest body(Object value) {this.body=value;return this;}
public AdminAdminRolesDeleteRequest withRoleId(String value) { path.put("roleId", value);return this; }
}
public Response delete(AdminAdminRolesDeleteRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIDeleteAdminRole",request,options);}
public Response delete(AdminAdminRolesDeleteRequest request) throws IOException,InterruptedException {return delete(request,new RequestOptions());}
}
