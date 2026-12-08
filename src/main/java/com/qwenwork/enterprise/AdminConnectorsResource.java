package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminConnectorsResource {
protected final Client client;
public AdminConnectorsResource(Client client) {this.client=client;}
public static class AdminConnectorsListRequest extends Request {
public AdminConnectorsListRequest body(Object value) {this.body=value;return this;}
public AdminConnectorsListRequest withKeyword(String value) { query.put("keyword", value);return this; }
public AdminConnectorsListRequest withStatus(String value) { query.put("status", value);return this; }
public AdminConnectorsListRequest withOrigin(String value) { query.put("origin", value);return this; }
public AdminConnectorsListRequest withCategoryId(String value) { query.put("category_id", value);return this; }
public AdminConnectorsListRequest withPage(Long value) { query.put("page", value);return this; }
public AdminConnectorsListRequest withPageSize(Long value) { query.put("page_size", value);return this; }
}
public Response list(AdminConnectorsListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIListConnectors",request,options);}
public Response list(AdminConnectorsListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
public void iterate(AdminConnectorsListRequest request, RequestOptions options, java.util.function.Predicate<Object> consumer) throws IOException,InterruptedException {client.iterate("openAPIListConnectors",request,options,consumer);}
public static class AdminConnectorsCreateRequest extends Request {
public AdminConnectorsCreateRequest body(Models.Admin_OpenapifacadeConnectorCreate value) {this.body=value;return this;}
public AdminConnectorsCreateRequest withIdempotencyKey(String value) { headers.put("Idempotency-Key", value);return this; }
}
public Response create(AdminConnectorsCreateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPICreateConnector",request,options);}
public Response create(AdminConnectorsCreateRequest request) throws IOException,InterruptedException {return create(request,new RequestOptions());}
public static class AdminConnectorsUpdateRequest extends Request {
public AdminConnectorsUpdateRequest body(Models.Admin_OpenapifacadeConnectorUpdate value) {this.body=value;return this;}
public AdminConnectorsUpdateRequest withResourceId(String value) { path.put("resourceId", value);return this; }
}
public Response update(AdminConnectorsUpdateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIUpdateConnector",request,options);}
public Response update(AdminConnectorsUpdateRequest request) throws IOException,InterruptedException {return update(request,new RequestOptions());}
public static class AdminConnectorsDeleteRequest extends Request {
public AdminConnectorsDeleteRequest body(Object value) {this.body=value;return this;}
public AdminConnectorsDeleteRequest withResourceId(String value) { path.put("resourceId", value);return this; }
public AdminConnectorsDeleteRequest withRevision(Long value) { query.put("revision", value);return this; }
}
public Response delete(AdminConnectorsDeleteRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIDeleteConnector",request,options);}
public Response delete(AdminConnectorsDeleteRequest request) throws IOException,InterruptedException {return delete(request,new RequestOptions());}
}
