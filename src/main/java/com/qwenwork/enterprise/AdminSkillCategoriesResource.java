package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminSkillCategoriesResource {
protected final Client client;
public AdminSkillCategoriesResource(Client client) {this.client=client;}
public static class AdminSkillCategoriesListRequest extends Request {
public AdminSkillCategoriesListRequest body(Object value) {this.body=value;return this;}
public AdminSkillCategoriesListRequest withKeyword(String value) { query.put("keyword", value);return this; }
public AdminSkillCategoriesListRequest withPage(Long value) { query.put("page", value);return this; }
public AdminSkillCategoriesListRequest withPageSize(Long value) { query.put("page_size", value);return this; }
}
public Response list(AdminSkillCategoriesListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIListSkillCategories",request,options);}
public Response list(AdminSkillCategoriesListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
public void iterate(AdminSkillCategoriesListRequest request, RequestOptions options, java.util.function.Predicate<Object> consumer) throws IOException,InterruptedException {client.iterate("openAPIListSkillCategories",request,options,consumer);}
public static class AdminSkillCategoriesCreateRequest extends Request {
public AdminSkillCategoriesCreateRequest body(Models.Admin_OpenapifacadeCategoryCreate value) {this.body=value;return this;}
public AdminSkillCategoriesCreateRequest withIdempotencyKey(String value) { headers.put("Idempotency-Key", value);return this; }
}
public Response create(AdminSkillCategoriesCreateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPICreateSkillCategory",request,options);}
public Response create(AdminSkillCategoriesCreateRequest request) throws IOException,InterruptedException {return create(request,new RequestOptions());}
public static class AdminSkillCategoriesUpdateRequest extends Request {
public AdminSkillCategoriesUpdateRequest body(Models.Admin_OpenapifacadeCategoryUpdate value) {this.body=value;return this;}
public AdminSkillCategoriesUpdateRequest withCategoryId(String value) { path.put("categoryId", value);return this; }
}
public Response update(AdminSkillCategoriesUpdateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIUpdateSkillCategory",request,options);}
public Response update(AdminSkillCategoriesUpdateRequest request) throws IOException,InterruptedException {return update(request,new RequestOptions());}
public static class AdminSkillCategoriesDeleteRequest extends Request {
public AdminSkillCategoriesDeleteRequest body(Object value) {this.body=value;return this;}
public AdminSkillCategoriesDeleteRequest withCategoryId(String value) { path.put("categoryId", value);return this; }
}
public Response delete(AdminSkillCategoriesDeleteRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIDeleteSkillCategory",request,options);}
public Response delete(AdminSkillCategoriesDeleteRequest request) throws IOException,InterruptedException {return delete(request,new RequestOptions());}
}
