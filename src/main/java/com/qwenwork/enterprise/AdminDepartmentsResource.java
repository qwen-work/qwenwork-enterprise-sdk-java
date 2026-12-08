package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminDepartmentsResource {
protected final Client client;
public AdminDepartmentsResource(Client client) {this.client=client;}
public static class AdminDepartmentsListRequest extends Request {
public AdminDepartmentsListRequest body(Object value) {this.body=value;return this;}
public AdminDepartmentsListRequest withKeyword(String value) { query.put("keyword", value);return this; }
public AdminDepartmentsListRequest withParentId(String value) { query.put("parent_id", value);return this; }
public AdminDepartmentsListRequest withPage(Long value) { query.put("page", value);return this; }
public AdminDepartmentsListRequest withPageSize(Long value) { query.put("page_size", value);return this; }
}
public Response list(AdminDepartmentsListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIListDepartments",request,options);}
public Response list(AdminDepartmentsListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
public void iterate(AdminDepartmentsListRequest request, RequestOptions options, java.util.function.Predicate<Object> consumer) throws IOException,InterruptedException {client.iterate("openAPIListDepartments",request,options,consumer);}
public static class AdminDepartmentsCreateRequest extends Request {
public AdminDepartmentsCreateRequest body(Models.Admin_OpenapifacadeDepartmentCreate value) {this.body=value;return this;}
public AdminDepartmentsCreateRequest withIdempotencyKey(String value) { headers.put("Idempotency-Key", value);return this; }
}
public Response create(AdminDepartmentsCreateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPICreateDepartment",request,options);}
public Response create(AdminDepartmentsCreateRequest request) throws IOException,InterruptedException {return create(request,new RequestOptions());}
public static class AdminDepartmentsUpdateRequest extends Request {
public AdminDepartmentsUpdateRequest body(Models.Admin_OpenapifacadeDepartmentPatch value) {this.body=value;return this;}
public AdminDepartmentsUpdateRequest withDepartmentId(String value) { path.put("departmentId", value);return this; }
public AdminDepartmentsUpdateRequest withIdempotencyKey(String value) { headers.put("Idempotency-Key", value);return this; }
}
public Response update(AdminDepartmentsUpdateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIUpdateDepartment",request,options);}
public Response update(AdminDepartmentsUpdateRequest request) throws IOException,InterruptedException {return update(request,new RequestOptions());}
public static class AdminDepartmentsDeleteRequest extends Request {
public AdminDepartmentsDeleteRequest body(Object value) {this.body=value;return this;}
public AdminDepartmentsDeleteRequest withDepartmentId(String value) { path.put("departmentId", value);return this; }
public AdminDepartmentsDeleteRequest withIdempotencyKey(String value) { headers.put("Idempotency-Key", value);return this; }
}
public Response delete(AdminDepartmentsDeleteRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIDeleteDepartment",request,options);}
public Response delete(AdminDepartmentsDeleteRequest request) throws IOException,InterruptedException {return delete(request,new RequestOptions());}
}
