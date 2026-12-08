package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminJoinRequestsResource {
protected final Client client;
public AdminJoinRequestsResource(Client client) {this.client=client;}
public static class AdminJoinRequestsListRequest extends Request {
public AdminJoinRequestsListRequest body(Object value) {this.body=value;return this;}
public AdminJoinRequestsListRequest withKeyword(String value) { query.put("keyword", value);return this; }
public AdminJoinRequestsListRequest withPage(Long value) { query.put("page", value);return this; }
public AdminJoinRequestsListRequest withPageSize(Long value) { query.put("page_size", value);return this; }
}
public Response list(AdminJoinRequestsListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIListJoinRequests",request,options);}
public Response list(AdminJoinRequestsListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
public void iterate(AdminJoinRequestsListRequest request, RequestOptions options, java.util.function.Predicate<Object> consumer) throws IOException,InterruptedException {client.iterate("openAPIListJoinRequests",request,options,consumer);}
public static class AdminJoinRequestsDecisionRequest extends Request {
public AdminJoinRequestsDecisionRequest body(Models.Admin_OpenapifacadeApprovalDecision value) {this.body=value;return this;}
public AdminJoinRequestsDecisionRequest withRequestId(String value) { path.put("requestId", value);return this; }
public AdminJoinRequestsDecisionRequest withIdempotencyKey(String value) { headers.put("Idempotency-Key", value);return this; }
}
public Response decision(AdminJoinRequestsDecisionRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIDecideJoinRequest",request,options);}
public Response decision(AdminJoinRequestsDecisionRequest request) throws IOException,InterruptedException {return decision(request,new RequestOptions());}
}
