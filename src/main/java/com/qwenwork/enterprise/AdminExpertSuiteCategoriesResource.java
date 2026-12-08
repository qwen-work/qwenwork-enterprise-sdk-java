package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminExpertSuiteCategoriesResource {
protected final Client client;
public AdminExpertSuiteCategoriesResource(Client client) {this.client=client;}
public static class AdminExpertSuiteCategoriesListRequest extends Request {
public AdminExpertSuiteCategoriesListRequest body(Object value) {this.body=value;return this;}
public AdminExpertSuiteCategoriesListRequest withKeyword(String value) { query.put("keyword", value);return this; }
public AdminExpertSuiteCategoriesListRequest withPage(Long value) { query.put("page", value);return this; }
public AdminExpertSuiteCategoriesListRequest withPageSize(Long value) { query.put("page_size", value);return this; }
}
public Response list(AdminExpertSuiteCategoriesListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIListExpertSuiteCategories",request,options);}
public Response list(AdminExpertSuiteCategoriesListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
public void iterate(AdminExpertSuiteCategoriesListRequest request, RequestOptions options, java.util.function.Predicate<Object> consumer) throws IOException,InterruptedException {client.iterate("openAPIListExpertSuiteCategories",request,options,consumer);}
public static class AdminExpertSuiteCategoriesCreateRequest extends Request {
public AdminExpertSuiteCategoriesCreateRequest body(Models.Admin_OpenapifacadeCategoryCreate value) {this.body=value;return this;}
public AdminExpertSuiteCategoriesCreateRequest withIdempotencyKey(String value) { headers.put("Idempotency-Key", value);return this; }
}
public Response create(AdminExpertSuiteCategoriesCreateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPICreateExpertSuiteCategory",request,options);}
public Response create(AdminExpertSuiteCategoriesCreateRequest request) throws IOException,InterruptedException {return create(request,new RequestOptions());}
public static class AdminExpertSuiteCategoriesUpdateRequest extends Request {
public AdminExpertSuiteCategoriesUpdateRequest body(Models.Admin_OpenapifacadeCategoryUpdate value) {this.body=value;return this;}
public AdminExpertSuiteCategoriesUpdateRequest withCategoryId(String value) { path.put("categoryId", value);return this; }
}
public Response update(AdminExpertSuiteCategoriesUpdateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIUpdateExpertSuiteCategory",request,options);}
public Response update(AdminExpertSuiteCategoriesUpdateRequest request) throws IOException,InterruptedException {return update(request,new RequestOptions());}
public static class AdminExpertSuiteCategoriesDeleteRequest extends Request {
public AdminExpertSuiteCategoriesDeleteRequest body(Object value) {this.body=value;return this;}
public AdminExpertSuiteCategoriesDeleteRequest withCategoryId(String value) { path.put("categoryId", value);return this; }
}
public Response delete(AdminExpertSuiteCategoriesDeleteRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIDeleteExpertSuiteCategory",request,options);}
public Response delete(AdminExpertSuiteCategoriesDeleteRequest request) throws IOException,InterruptedException {return delete(request,new RequestOptions());}
}
