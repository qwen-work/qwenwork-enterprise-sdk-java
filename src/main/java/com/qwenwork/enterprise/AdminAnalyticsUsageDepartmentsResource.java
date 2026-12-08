package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminAnalyticsUsageDepartmentsResource {
protected final Client client;
public AdminAnalyticsUsageDepartmentsResource(Client client) {this.client=client;}
public static class AdminAnalyticsUsageDepartmentsListRequest extends Request {
public AdminAnalyticsUsageDepartmentsListRequest body(Object value) {this.body=value;return this;}
public AdminAnalyticsUsageDepartmentsListRequest withDs(String value) { query.put("ds", value);return this; }
public AdminAnalyticsUsageDepartmentsListRequest withPeriod(String value) { query.put("period", value);return this; }
public AdminAnalyticsUsageDepartmentsListRequest withDepartmentId(java.util.List<String> value) { query.put("department_id", value);return this; }
}
public Response list(AdminAnalyticsUsageDepartmentsListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIListAnalyticsDepartmentUsage",request,options);}
public Response list(AdminAnalyticsUsageDepartmentsListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
}
