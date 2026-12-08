package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AppAgentsResource {
protected final Client client;
public AppAgentsResource(Client client) {this.client=client;}
public static class AppAgentsListRequest extends Request {
public AppAgentsListRequest body(Object value) {this.body=value;return this;}
public AppAgentsListRequest withAnthropicVersion(String value) { headers.put("anthropic-version", value);return this; }
public AppAgentsListRequest withAnthropicBeta(String value) { headers.put("anthropic-beta", value);return this; }
public AppAgentsListRequest withPage(String value) { query.put("page", value);return this; }
public AppAgentsListRequest withLimit(Long value) { query.put("limit", value);return this; }
public AppAgentsListRequest withCreatedAtGte(String value) { query.put("created_at_gte", value);return this; }
public AppAgentsListRequest withCreatedAtLte(String value) { query.put("created_at_lte", value);return this; }
public AppAgentsListRequest withIncludeArchived(Boolean value) { query.put("include_archived", value);return this; }
}
public Response list(AppAgentsListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("appClaudeListAgents",request,options);}
public Response list(AppAgentsListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
public void iterate(AppAgentsListRequest request, RequestOptions options, java.util.function.Predicate<Object> consumer) throws IOException,InterruptedException {client.iterate("appClaudeListAgents",request,options,consumer);}
public static class AppAgentsRetrieveRequest extends Request {
public AppAgentsRetrieveRequest body(Object value) {this.body=value;return this;}
public AppAgentsRetrieveRequest withAnthropicVersion(String value) { headers.put("anthropic-version", value);return this; }
public AppAgentsRetrieveRequest withAnthropicBeta(String value) { headers.put("anthropic-beta", value);return this; }
public AppAgentsRetrieveRequest withAgentId(String value) { path.put("agent_id", value);return this; }
public AppAgentsRetrieveRequest withVersion(Long value) { query.put("version", value);return this; }
}
public Response retrieve(AppAgentsRetrieveRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("appClaudeGetAgent",request,options);}
public Response retrieve(AppAgentsRetrieveRequest request) throws IOException,InterruptedException {return retrieve(request,new RequestOptions());}
}
