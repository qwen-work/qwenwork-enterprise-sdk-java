package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminManagedAgentReleaseRequestsResource {
protected final Client client;
public AdminManagedAgentReleaseRequestsResource(Client client) {this.client=client;}
public static class AdminManagedAgentReleaseRequestsListRequest extends Request {
public AdminManagedAgentReleaseRequestsListRequest body(Object value) {this.body=value;return this;}
public AdminManagedAgentReleaseRequestsListRequest withPage(Long value) { query.put("page", value);return this; }
public AdminManagedAgentReleaseRequestsListRequest withPageSize(Long value) { query.put("page_size", value);return this; }
public AdminManagedAgentReleaseRequestsListRequest withStatus(String value) { query.put("status", value);return this; }
public AdminManagedAgentReleaseRequestsListRequest withKind(String value) { query.put("kind", value);return this; }
public AdminManagedAgentReleaseRequestsListRequest withAgentId(String value) { query.put("agent_id", value);return this; }
public AdminManagedAgentReleaseRequestsListRequest withRequestedBy(String value) { query.put("requested_by", value);return this; }
public AdminManagedAgentReleaseRequestsListRequest withSearch(String value) { query.put("search", value);return this; }
}
public Response list(AdminManagedAgentReleaseRequestsListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIListManagedAgentReleaseRequests",request,options);}
public Response list(AdminManagedAgentReleaseRequestsListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
public void iterate(AdminManagedAgentReleaseRequestsListRequest request, RequestOptions options, java.util.function.Predicate<Object> consumer) throws IOException,InterruptedException {client.iterate("openAPIListManagedAgentReleaseRequests",request,options,consumer);}
}
