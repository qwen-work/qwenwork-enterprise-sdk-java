package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminSeatRequestsResource {
protected final Client client;
public AdminSeatRequestsResource(Client client) {this.client=client;}
public static class AdminSeatRequestsListRequest extends Request {
public AdminSeatRequestsListRequest body(Object value) {this.body=value;return this;}
public AdminSeatRequestsListRequest withKeyword(String value) { query.put("keyword", value);return this; }
public AdminSeatRequestsListRequest withPage(Long value) { query.put("page", value);return this; }
public AdminSeatRequestsListRequest withPageSize(Long value) { query.put("page_size", value);return this; }
}
public Response list(AdminSeatRequestsListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIListSeatRequests",request,options);}
public Response list(AdminSeatRequestsListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
public void iterate(AdminSeatRequestsListRequest request, RequestOptions options, java.util.function.Predicate<Object> consumer) throws IOException,InterruptedException {client.iterate("openAPIListSeatRequests",request,options,consumer);}
public static class AdminSeatRequestsDecisionRequest extends Request {
public AdminSeatRequestsDecisionRequest body(Models.Admin_OpenapifacadeApprovalDecision value) {this.body=value;return this;}
public AdminSeatRequestsDecisionRequest withRequestId(String value) { path.put("requestId", value);return this; }
public AdminSeatRequestsDecisionRequest withIdempotencyKey(String value) { headers.put("Idempotency-Key", value);return this; }
}
public Response decision(AdminSeatRequestsDecisionRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIDecideSeatRequest",request,options);}
public Response decision(AdminSeatRequestsDecisionRequest request) throws IOException,InterruptedException {return decision(request,new RequestOptions());}
}
