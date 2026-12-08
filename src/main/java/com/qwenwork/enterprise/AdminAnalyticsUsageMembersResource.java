package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminAnalyticsUsageMembersResource {
protected final Client client;
public AdminAnalyticsUsageMembersResource(Client client) {this.client=client;}
public AdminAnalyticsUsageMembersDailyTrendResource dailyTrend() { return new AdminAnalyticsUsageMembersDailyTrendResource(client); }
public static class AdminAnalyticsUsageMembersListRequest extends Request {
public AdminAnalyticsUsageMembersListRequest body(Object value) {this.body=value;return this;}
public AdminAnalyticsUsageMembersListRequest withDs(String value) { query.put("ds", value);return this; }
public AdminAnalyticsUsageMembersListRequest withPeriod(String value) { query.put("period", value);return this; }
public AdminAnalyticsUsageMembersListRequest withKeyword(String value) { query.put("keyword", value);return this; }
public AdminAnalyticsUsageMembersListRequest withDepartmentId(String value) { query.put("department_id", value);return this; }
public AdminAnalyticsUsageMembersListRequest withSort(String value) { query.put("sort", value);return this; }
public AdminAnalyticsUsageMembersListRequest withOrder(String value) { query.put("order", value);return this; }
public AdminAnalyticsUsageMembersListRequest withPage(Long value) { query.put("page", value);return this; }
public AdminAnalyticsUsageMembersListRequest withPageSize(Long value) { query.put("page_size", value);return this; }
}
public Response list(AdminAnalyticsUsageMembersListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIListAnalyticsMemberUsage",request,options);}
public Response list(AdminAnalyticsUsageMembersListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
public void iterate(AdminAnalyticsUsageMembersListRequest request, RequestOptions options, java.util.function.Predicate<Object> consumer) throws IOException,InterruptedException {client.iterate("openAPIListAnalyticsMemberUsage",request,options,consumer);}
}
