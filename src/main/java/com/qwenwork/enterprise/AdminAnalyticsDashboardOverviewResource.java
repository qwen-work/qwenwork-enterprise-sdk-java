package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminAnalyticsDashboardOverviewResource {
protected final Client client;
public AdminAnalyticsDashboardOverviewResource(Client client) {this.client=client;}
public static class AdminAnalyticsDashboardOverviewRetrieveRequest extends Request {
public AdminAnalyticsDashboardOverviewRetrieveRequest body(Object value) {this.body=value;return this;}
public AdminAnalyticsDashboardOverviewRetrieveRequest withDs(String value) { query.put("ds", value);return this; }
public AdminAnalyticsDashboardOverviewRetrieveRequest withPeriod(String value) { query.put("period", value);return this; }
}
public Response retrieve(AdminAnalyticsDashboardOverviewRetrieveRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIGetAnalyticsOrgOverview",request,options);}
public Response retrieve(AdminAnalyticsDashboardOverviewRetrieveRequest request) throws IOException,InterruptedException {return retrieve(request,new RequestOptions());}
}
