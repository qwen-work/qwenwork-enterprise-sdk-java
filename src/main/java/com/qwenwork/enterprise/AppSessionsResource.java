package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AppSessionsResource {
protected final Client client;
public AppSessionsResource(Client client) {this.client=client;}
public AppSessionsEventsResource events() { return new AppSessionsEventsResource(client); }
public static class AppSessionsListRequest extends Request {
public AppSessionsListRequest body(Object value) {this.body=value;return this;}
public AppSessionsListRequest withLimit(Long value) { query.put("limit", value);return this; }
public AppSessionsListRequest withPage(String value) { query.put("page", value);return this; }
public AppSessionsListRequest withAgentId(String value) { query.put("agent_id", value);return this; }
public AppSessionsListRequest withAgentVersion(Long value) { query.put("agent_version", value);return this; }
public AppSessionsListRequest withOrder(String value) { query.put("order", value);return this; }
public AppSessionsListRequest withIncludeArchived(Boolean value) { query.put("include_archived", value);return this; }
public AppSessionsListRequest withStatuses(java.util.List<String> value) { query.put("statuses", value);return this; }
public AppSessionsListRequest withCreatedAtGt(String value) { query.put("created_at[gt]", value);return this; }
public AppSessionsListRequest withCreatedAtGte(String value) { query.put("created_at[gte]", value);return this; }
public AppSessionsListRequest withCreatedAtLt(String value) { query.put("created_at[lt]", value);return this; }
public AppSessionsListRequest withCreatedAtLte(String value) { query.put("created_at[lte]", value);return this; }
public AppSessionsListRequest withAnthropicVersion(String value) { headers.put("anthropic-version", value);return this; }
public AppSessionsListRequest withAnthropicBeta(String value) { headers.put("anthropic-beta", value);return this; }
}
public Response list(AppSessionsListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("appClaudeListSessions",request,options);}
public Response list(AppSessionsListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
public void iterate(AppSessionsListRequest request, RequestOptions options, java.util.function.Predicate<Object> consumer) throws IOException,InterruptedException {client.iterate("appClaudeListSessions",request,options,consumer);}
public static class AppSessionsCreateRequest extends Request {
public AppSessionsCreateRequest body(Models.ManagedSessions_CreateRequest value) {this.body=value;return this;}
public AppSessionsCreateRequest withAnthropicVersion(String value) { headers.put("anthropic-version", value);return this; }
public AppSessionsCreateRequest withAnthropicBeta(String value) { headers.put("anthropic-beta", value);return this; }
}
public Response create(AppSessionsCreateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("appClaudeCreateSession",request,options);}
public Response create(AppSessionsCreateRequest request) throws IOException,InterruptedException {return create(request,new RequestOptions());}
public static class AppSessionsDeleteRequest extends Request {
public AppSessionsDeleteRequest body(Object value) {this.body=value;return this;}
public AppSessionsDeleteRequest withSessionId(String value) { path.put("session_id", value);return this; }
public AppSessionsDeleteRequest withAnthropicVersion(String value) { headers.put("anthropic-version", value);return this; }
public AppSessionsDeleteRequest withAnthropicBeta(String value) { headers.put("anthropic-beta", value);return this; }
}
public Response delete(AppSessionsDeleteRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("appClaudeDeleteSession",request,options);}
public Response delete(AppSessionsDeleteRequest request) throws IOException,InterruptedException {return delete(request,new RequestOptions());}
public static class AppSessionsRetrieveRequest extends Request {
public AppSessionsRetrieveRequest body(Object value) {this.body=value;return this;}
public AppSessionsRetrieveRequest withSessionId(String value) { path.put("session_id", value);return this; }
public AppSessionsRetrieveRequest withAnthropicVersion(String value) { headers.put("anthropic-version", value);return this; }
public AppSessionsRetrieveRequest withAnthropicBeta(String value) { headers.put("anthropic-beta", value);return this; }
}
public Response retrieve(AppSessionsRetrieveRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("appClaudeGetSession",request,options);}
public Response retrieve(AppSessionsRetrieveRequest request) throws IOException,InterruptedException {return retrieve(request,new RequestOptions());}
public static class AppSessionsUpdateRequest extends Request {
public AppSessionsUpdateRequest body(Models.ManagedSessions_UpdateBody value) {this.body=value;return this;}
public AppSessionsUpdateRequest withAnthropicVersion(String value) { headers.put("anthropic-version", value);return this; }
public AppSessionsUpdateRequest withAnthropicBeta(String value) { headers.put("anthropic-beta", value);return this; }
public AppSessionsUpdateRequest withSessionId(String value) { path.put("session_id", value);return this; }
}
public Response update(AppSessionsUpdateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("appClaudeUpdateSession",request,options);}
public Response update(AppSessionsUpdateRequest request) throws IOException,InterruptedException {return update(request,new RequestOptions());}
}
