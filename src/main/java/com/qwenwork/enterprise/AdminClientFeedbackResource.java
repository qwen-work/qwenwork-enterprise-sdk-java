package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminClientFeedbackResource {
protected final Client client;
public AdminClientFeedbackResource(Client client) {this.client=client;}
public AdminClientFeedbackReadResource read() { return new AdminClientFeedbackReadResource(client); }
public static class AdminClientFeedbackListRequest extends Request {
public AdminClientFeedbackListRequest body(Object value) {this.body=value;return this;}
public AdminClientFeedbackListRequest withFeedbackIds(String value) { query.put("feedback_ids", value);return this; }
public AdminClientFeedbackListRequest withFrom(String value) { query.put("from", value);return this; }
public AdminClientFeedbackListRequest withTo(String value) { query.put("to", value);return this; }
public AdminClientFeedbackListRequest withCursor(String value) { query.put("cursor", value);return this; }
public AdminClientFeedbackListRequest withPageSize(Long value) { query.put("page_size", value);return this; }
public AdminClientFeedbackListRequest withPage(Long value) { query.put("page", value);return this; }
public AdminClientFeedbackListRequest withKeyword(String value) { query.put("keyword", value);return this; }
public AdminClientFeedbackListRequest withStatus(String value) { query.put("status", value);return this; }
}
public Response list(AdminClientFeedbackListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIPullFeedback",request,options);}
public Response list(AdminClientFeedbackListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
public void iterate(AdminClientFeedbackListRequest request, RequestOptions options, java.util.function.Predicate<Object> consumer) throws IOException,InterruptedException {client.iterate("openAPIPullFeedback",request,options,consumer);}
}
