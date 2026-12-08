package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminModelsCustomResource {
protected final Client client;
public AdminModelsCustomResource(Client client) {this.client=client;}
public static class AdminModelsCustomListRequest extends Request {
public AdminModelsCustomListRequest body(Object value) {this.body=value;return this;}
public AdminModelsCustomListRequest withPage(Long value) { query.put("page", value);return this; }
public AdminModelsCustomListRequest withPageSize(Long value) { query.put("page_size", value);return this; }
}
public Response list(AdminModelsCustomListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIListCustomModels",request,options);}
public Response list(AdminModelsCustomListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
public void iterate(AdminModelsCustomListRequest request, RequestOptions options, java.util.function.Predicate<Object> consumer) throws IOException,InterruptedException {client.iterate("openAPIListCustomModels",request,options,consumer);}
public static class AdminModelsCustomCreateRequest extends Request {
public AdminModelsCustomCreateRequest body(Models.Admin_ModelcontrolModelCreate value) {this.body=value;return this;}
public AdminModelsCustomCreateRequest withIdempotencyKey(String value) { headers.put("Idempotency-Key", value);return this; }
}
public Response create(AdminModelsCustomCreateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPICreateCustomModel",request,options);}
public Response create(AdminModelsCustomCreateRequest request) throws IOException,InterruptedException {return create(request,new RequestOptions());}
public static class AdminModelsCustomRetrieveRequest extends Request {
public AdminModelsCustomRetrieveRequest body(Object value) {this.body=value;return this;}
public AdminModelsCustomRetrieveRequest withId(String value) { path.put("id", value);return this; }
}
public Response retrieve(AdminModelsCustomRetrieveRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIGetCustomModel",request,options);}
public Response retrieve(AdminModelsCustomRetrieveRequest request) throws IOException,InterruptedException {return retrieve(request,new RequestOptions());}
public static class AdminModelsCustomUpdateRequest extends Request {
public AdminModelsCustomUpdateRequest body(Models.Admin_ModelcontrolModelPatch value) {this.body=value;return this;}
public AdminModelsCustomUpdateRequest withId(String value) { path.put("id", value);return this; }
public AdminModelsCustomUpdateRequest withIfMatch(Long value) { headers.put("If-Match", value);return this; }
}
public Response update(AdminModelsCustomUpdateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIUpdateCustomModel",request,options);}
public Response update(AdminModelsCustomUpdateRequest request) throws IOException,InterruptedException {return update(request,new RequestOptions());}
public static class AdminModelsCustomDeleteRequest extends Request {
public AdminModelsCustomDeleteRequest body(Object value) {this.body=value;return this;}
public AdminModelsCustomDeleteRequest withId(String value) { path.put("id", value);return this; }
public AdminModelsCustomDeleteRequest withIfMatch(Long value) { headers.put("If-Match", value);return this; }
}
public Response delete(AdminModelsCustomDeleteRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIDeleteCustomModel",request,options);}
public Response delete(AdminModelsCustomDeleteRequest request) throws IOException,InterruptedException {return delete(request,new RequestOptions());}
public static class AdminModelsCustomActivateRequest extends Request {
public AdminModelsCustomActivateRequest body(Object value) {this.body=value;return this;}
public AdminModelsCustomActivateRequest withId(String value) { path.put("id", value);return this; }
public AdminModelsCustomActivateRequest withIfMatch(Long value) { headers.put("If-Match", value);return this; }
}
public Response activate(AdminModelsCustomActivateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIActivateCustomModel",request,options);}
public Response activate(AdminModelsCustomActivateRequest request) throws IOException,InterruptedException {return activate(request,new RequestOptions());}
public static class AdminModelsCustomDisableRequest extends Request {
public AdminModelsCustomDisableRequest body(Object value) {this.body=value;return this;}
public AdminModelsCustomDisableRequest withId(String value) { path.put("id", value);return this; }
public AdminModelsCustomDisableRequest withIfMatch(Long value) { headers.put("If-Match", value);return this; }
}
public Response disable(AdminModelsCustomDisableRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIDisableCustomModel",request,options);}
public Response disable(AdminModelsCustomDisableRequest request) throws IOException,InterruptedException {return disable(request,new RequestOptions());}
}
