package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminAnalyticsUsageMemberExportResource {
protected final Client client;
public AdminAnalyticsUsageMemberExportResource(Client client) {this.client=client;}
public static class AdminAnalyticsUsageMemberExportCreateRequest extends Request {
public AdminAnalyticsUsageMemberExportCreateRequest body(Models.Admin_OpenapifacadeAnalyticsExportRequest value) {this.body=value;return this;}
}
public Response create(AdminAnalyticsUsageMemberExportCreateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIExportAnalyticsMemberUsage",request,options);}
public Response create(AdminAnalyticsUsageMemberExportCreateRequest request) throws IOException,InterruptedException {return create(request,new RequestOptions());}
}
