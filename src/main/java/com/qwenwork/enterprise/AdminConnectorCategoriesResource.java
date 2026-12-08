package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminConnectorCategoriesResource {
protected final Client client;
public AdminConnectorCategoriesResource(Client client) {this.client=client;}
public static class AdminConnectorCategoriesListRequest extends Request {
public AdminConnectorCategoriesListRequest body(Object value) {this.body=value;return this;}
public AdminConnectorCategoriesListRequest withKeyword(String value) { query.put("keyword", value);return this; }
public AdminConnectorCategoriesListRequest withPage(Long value) { query.put("page", value);return this; }
public AdminConnectorCategoriesListRequest withPageSize(Long value) { query.put("page_size", value);return this; }
}
public Response list(AdminConnectorCategoriesListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIListConnectorCategories",request,options);}
public Response list(AdminConnectorCategoriesListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
public void iterate(AdminConnectorCategoriesListRequest request, RequestOptions options, java.util.function.Predicate<Object> consumer) throws IOException,InterruptedException {client.iterate("openAPIListConnectorCategories",request,options,consumer);}
public static class AdminConnectorCategoriesCreateRequest extends Request {
public AdminConnectorCategoriesCreateRequest body(Models.Admin_OpenapifacadeCategoryCreate value) {this.body=value;return this;}
public AdminConnectorCategoriesCreateRequest withIdempotencyKey(String value) { headers.put("Idempotency-Key", value);return this; }
}
public Response create(AdminConnectorCategoriesCreateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPICreateConnectorCategory",request,options);}
public Response create(AdminConnectorCategoriesCreateRequest request) throws IOException,InterruptedException {return create(request,new RequestOptions());}
public static class AdminConnectorCategoriesUpdateRequest extends Request {
public AdminConnectorCategoriesUpdateRequest body(Models.Admin_OpenapifacadeCategoryUpdate value) {this.body=value;return this;}
public AdminConnectorCategoriesUpdateRequest withCategoryId(String value) { path.put("categoryId", value);return this; }
}
public Response update(AdminConnectorCategoriesUpdateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIUpdateConnectorCategory",request,options);}
public Response update(AdminConnectorCategoriesUpdateRequest request) throws IOException,InterruptedException {return update(request,new RequestOptions());}
public static class AdminConnectorCategoriesDeleteRequest extends Request {
public AdminConnectorCategoriesDeleteRequest body(Object value) {this.body=value;return this;}
public AdminConnectorCategoriesDeleteRequest withCategoryId(String value) { path.put("categoryId", value);return this; }
}
public Response delete(AdminConnectorCategoriesDeleteRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIDeleteConnectorCategory",request,options);}
public Response delete(AdminConnectorCategoriesDeleteRequest request) throws IOException,InterruptedException {return delete(request,new RequestOptions());}
}
