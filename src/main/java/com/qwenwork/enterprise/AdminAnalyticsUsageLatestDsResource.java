package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminAnalyticsUsageLatestDsResource {
protected final Client client;
public AdminAnalyticsUsageLatestDsResource(Client client) {this.client=client;}
public static class AdminAnalyticsUsageLatestDsRetrieveRequest extends Request {
public AdminAnalyticsUsageLatestDsRetrieveRequest body(Object value) {this.body=value;return this;}
}
public Response retrieve(AdminAnalyticsUsageLatestDsRetrieveRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIGetAnalyticsUsageLatestDS",request,options);}
public Response retrieve(AdminAnalyticsUsageLatestDsRetrieveRequest request) throws IOException,InterruptedException {return retrieve(request,new RequestOptions());}
}
