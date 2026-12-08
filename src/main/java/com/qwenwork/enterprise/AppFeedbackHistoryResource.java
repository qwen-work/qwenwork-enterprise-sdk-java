package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AppFeedbackHistoryResource {
protected final Client client;
public AppFeedbackHistoryResource(Client client) {this.client=client;}
public static class AppFeedbackHistoryListRequest extends Request {
public AppFeedbackHistoryListRequest body(Object value) {this.body=value;return this;}
public AppFeedbackHistoryListRequest withPage(Long value) { query.put("page", value);return this; }
public AppFeedbackHistoryListRequest withPageSize(Long value) { query.put("page_size", value);return this; }
}
public Response list(AppFeedbackHistoryListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("appListFeedbackHistory",request,options);}
public Response list(AppFeedbackHistoryListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
public void iterate(AppFeedbackHistoryListRequest request, RequestOptions options, java.util.function.Predicate<Object> consumer) throws IOException,InterruptedException {client.iterate("appListFeedbackHistory",request,options,consumer);}
}
