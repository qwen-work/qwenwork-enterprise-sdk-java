package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminExpertSuitesResource {
protected final Client client;
public AdminExpertSuitesResource(Client client) {this.client=client;}
public static class AdminExpertSuitesListRequest extends Request {
public AdminExpertSuitesListRequest body(Object value) {this.body=value;return this;}
public AdminExpertSuitesListRequest withKeyword(String value) { query.put("keyword", value);return this; }
public AdminExpertSuitesListRequest withStatus(String value) { query.put("status", value);return this; }
public AdminExpertSuitesListRequest withOrigin(String value) { query.put("origin", value);return this; }
public AdminExpertSuitesListRequest withCategoryId(String value) { query.put("category_id", value);return this; }
public AdminExpertSuitesListRequest withMarketEnabled(Boolean value) { query.put("market_enabled", value);return this; }
public AdminExpertSuitesListRequest withPage(Long value) { query.put("page", value);return this; }
public AdminExpertSuitesListRequest withPageSize(Long value) { query.put("page_size", value);return this; }
}
public Response list(AdminExpertSuitesListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIListExpertSuites",request,options);}
public Response list(AdminExpertSuitesListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
public void iterate(AdminExpertSuitesListRequest request, RequestOptions options, java.util.function.Predicate<Object> consumer) throws IOException,InterruptedException {client.iterate("openAPIListExpertSuites",request,options,consumer);}
public static class AdminExpertSuitesCreateRequest extends Request {
public AdminExpertSuitesCreateRequest body(Models.Admin_OpenapifacadeExpertSuiteCreate value) {this.body=value;return this;}
public AdminExpertSuitesCreateRequest withIdempotencyKey(String value) { headers.put("Idempotency-Key", value);return this; }
}
public Response create(AdminExpertSuitesCreateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPICreateExpertSuite",request,options);}
public Response create(AdminExpertSuitesCreateRequest request) throws IOException,InterruptedException {return create(request,new RequestOptions());}
public static class AdminExpertSuitesUpdateRequest extends Request {
public AdminExpertSuitesUpdateRequest body(Models.Admin_OpenapifacadeExpertSuiteUpdate value) {this.body=value;return this;}
public AdminExpertSuitesUpdateRequest withResourceId(String value) { path.put("resourceId", value);return this; }
}
public Response update(AdminExpertSuitesUpdateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIUpdateExpertSuite",request,options);}
public Response update(AdminExpertSuitesUpdateRequest request) throws IOException,InterruptedException {return update(request,new RequestOptions());}
public static class AdminExpertSuitesDeleteRequest extends Request {
public AdminExpertSuitesDeleteRequest body(Object value) {this.body=value;return this;}
public AdminExpertSuitesDeleteRequest withResourceId(String value) { path.put("resourceId", value);return this; }
public AdminExpertSuitesDeleteRequest withRevision(Long value) { query.put("revision", value);return this; }
}
public Response delete(AdminExpertSuitesDeleteRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIDeleteExpertSuite",request,options);}
public Response delete(AdminExpertSuitesDeleteRequest request) throws IOException,InterruptedException {return delete(request,new RequestOptions());}
}
