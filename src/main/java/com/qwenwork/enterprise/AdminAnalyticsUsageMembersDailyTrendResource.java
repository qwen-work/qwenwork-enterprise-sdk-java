package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminAnalyticsUsageMembersDailyTrendResource {
protected final Client client;
public AdminAnalyticsUsageMembersDailyTrendResource(Client client) {this.client=client;}
public static class AdminAnalyticsUsageMembersDailyTrendRetrieveRequest extends Request {
public AdminAnalyticsUsageMembersDailyTrendRetrieveRequest body(Object value) {this.body=value;return this;}
public AdminAnalyticsUsageMembersDailyTrendRetrieveRequest withUserId(String value) { path.put("user_id", value);return this; }
public AdminAnalyticsUsageMembersDailyTrendRetrieveRequest withDs(String value) { query.put("ds", value);return this; }
public AdminAnalyticsUsageMembersDailyTrendRetrieveRequest withDays(Long value) { query.put("days", value);return this; }
}
public Response retrieve(AdminAnalyticsUsageMembersDailyTrendRetrieveRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIGetAnalyticsMemberDailyTrend",request,options);}
public Response retrieve(AdminAnalyticsUsageMembersDailyTrendRetrieveRequest request) throws IOException,InterruptedException {return retrieve(request,new RequestOptions());}
}
