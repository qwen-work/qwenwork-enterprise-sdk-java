package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminManagedAgentsResource {
protected final Client client;
public AdminManagedAgentsResource(Client client) {this.client=client;}
public AdminManagedAgentsOptionsResource options() { return new AdminManagedAgentsOptionsResource(client); }
public AdminManagedAgentsVersionsResource versions() { return new AdminManagedAgentsVersionsResource(client); }
public AdminManagedAgentsOfflineRequestsResource offlineRequests() { return new AdminManagedAgentsOfflineRequestsResource(client); }
public AdminManagedAgentsReleaseRequestsResource releaseRequests() { return new AdminManagedAgentsReleaseRequestsResource(client); }
public AdminManagedAgentsRollbackRequestsResource rollbackRequests() { return new AdminManagedAgentsRollbackRequestsResource(client); }
public static class AdminManagedAgentsListRequest extends Request {
public AdminManagedAgentsListRequest body(Object value) {this.body=value;return this;}
public AdminManagedAgentsListRequest withPage(String value) { query.put("page", value);return this; }
public AdminManagedAgentsListRequest withLimit(Long value) { query.put("limit", value);return this; }
public AdminManagedAgentsListRequest withIncludeArchived(Boolean value) { query.put("include_archived", value);return this; }
public AdminManagedAgentsListRequest withCreatedAtGte(String value) { query.put("created_at[gte]", value);return this; }
public AdminManagedAgentsListRequest withCreatedAtLte(String value) { query.put("created_at[lte]", value);return this; }
}
public Response list(AdminManagedAgentsListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIListManagedAgents",request,options);}
public Response list(AdminManagedAgentsListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
public void iterate(AdminManagedAgentsListRequest request, RequestOptions options, java.util.function.Predicate<Object> consumer) throws IOException,InterruptedException {client.iterate("openAPIListManagedAgents",request,options,consumer);}
public static class AdminManagedAgentsCreateRequest extends Request {
public AdminManagedAgentsCreateRequest body(Models.Admin_OpenapimanagedAgentCreateBody value) {this.body=value;return this;}
}
public Response create(AdminManagedAgentsCreateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPICreateManagedAgent",request,options);}
public Response create(AdminManagedAgentsCreateRequest request) throws IOException,InterruptedException {return create(request,new RequestOptions());}
public static class AdminManagedAgentsRetrieveRequest extends Request {
public AdminManagedAgentsRetrieveRequest body(Object value) {this.body=value;return this;}
public AdminManagedAgentsRetrieveRequest withId(String value) { path.put("id", value);return this; }
public AdminManagedAgentsRetrieveRequest withVersion(Long value) { query.put("version", value);return this; }
}
public Response retrieve(AdminManagedAgentsRetrieveRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIGetManagedAgent",request,options);}
public Response retrieve(AdminManagedAgentsRetrieveRequest request) throws IOException,InterruptedException {return retrieve(request,new RequestOptions());}
public static class AdminManagedAgentsUpdateRequest extends Request {
public AdminManagedAgentsUpdateRequest body(Models.Admin_OpenapimanagedAgentUpdateBody value) {this.body=value;return this;}
public AdminManagedAgentsUpdateRequest withId(String value) { path.put("id", value);return this; }
}
public Response update(AdminManagedAgentsUpdateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIUpdateManagedAgent",request,options);}
public Response update(AdminManagedAgentsUpdateRequest request) throws IOException,InterruptedException {return update(request,new RequestOptions());}
public static class AdminManagedAgentsArchiveRequest extends Request {
public AdminManagedAgentsArchiveRequest body(Object value) {this.body=value;return this;}
public AdminManagedAgentsArchiveRequest withId(String value) { path.put("id", value);return this; }
}
public Response archive(AdminManagedAgentsArchiveRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIArchiveManagedAgent",request,options);}
public Response archive(AdminManagedAgentsArchiveRequest request) throws IOException,InterruptedException {return archive(request,new RequestOptions());}
}
