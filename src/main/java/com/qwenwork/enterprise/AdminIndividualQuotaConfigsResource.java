package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminIndividualQuotaConfigsResource {
protected final Client client;
public AdminIndividualQuotaConfigsResource(Client client) {this.client=client;}
public static class AdminIndividualQuotaConfigsListRequest extends Request {
public AdminIndividualQuotaConfigsListRequest body(Object value) {this.body=value;return this;}
public AdminIndividualQuotaConfigsListRequest withKeyword(String value) { query.put("keyword", value);return this; }
public AdminIndividualQuotaConfigsListRequest withPage(Long value) { query.put("page", value);return this; }
public AdminIndividualQuotaConfigsListRequest withPageSize(Long value) { query.put("page_size", value);return this; }
}
public Response list(AdminIndividualQuotaConfigsListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIListIndividualQuotas",request,options);}
public Response list(AdminIndividualQuotaConfigsListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
public void iterate(AdminIndividualQuotaConfigsListRequest request, RequestOptions options, java.util.function.Predicate<Object> consumer) throws IOException,InterruptedException {client.iterate("openAPIListIndividualQuotas",request,options,consumer);}
public static class AdminIndividualQuotaConfigsCreateRequest extends Request {
public AdminIndividualQuotaConfigsCreateRequest body(Models.Admin_OpenapifacadeIndividualQuotaCreate value) {this.body=value;return this;}
}
public Response create(AdminIndividualQuotaConfigsCreateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPICreateIndividualQuota",request,options);}
public Response create(AdminIndividualQuotaConfigsCreateRequest request) throws IOException,InterruptedException {return create(request,new RequestOptions());}
public static class AdminIndividualQuotaConfigsRetrieveRequest extends Request {
public AdminIndividualQuotaConfigsRetrieveRequest body(Object value) {this.body=value;return this;}
public AdminIndividualQuotaConfigsRetrieveRequest withUserId(String value) { path.put("user_id", value);return this; }
}
public Response retrieve(AdminIndividualQuotaConfigsRetrieveRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIGetIndividualQuota",request,options);}
public Response retrieve(AdminIndividualQuotaConfigsRetrieveRequest request) throws IOException,InterruptedException {return retrieve(request,new RequestOptions());}
public static class AdminIndividualQuotaConfigsUpdateRequest extends Request {
public AdminIndividualQuotaConfigsUpdateRequest body(Models.Admin_OpenapifacadeIndividualQuotaPatch value) {this.body=value;return this;}
public AdminIndividualQuotaConfigsUpdateRequest withUserId(String value) { path.put("user_id", value);return this; }
}
public Response update(AdminIndividualQuotaConfigsUpdateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIUpdateIndividualQuota",request,options);}
public Response update(AdminIndividualQuotaConfigsUpdateRequest request) throws IOException,InterruptedException {return update(request,new RequestOptions());}
public static class AdminIndividualQuotaConfigsDeleteRequest extends Request {
public AdminIndividualQuotaConfigsDeleteRequest body(Object value) {this.body=value;return this;}
public AdminIndividualQuotaConfigsDeleteRequest withUserId(String value) { path.put("user_id", value);return this; }
}
public Response delete(AdminIndividualQuotaConfigsDeleteRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIDeleteIndividualQuota",request,options);}
public Response delete(AdminIndividualQuotaConfigsDeleteRequest request) throws IOException,InterruptedException {return delete(request,new RequestOptions());}
}
