package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminAnalyticsDashboardLatestDsResource {
protected final Client client;
public AdminAnalyticsDashboardLatestDsResource(Client client) {this.client=client;}
public static class AdminAnalyticsDashboardLatestDsRetrieveRequest extends Request {
public AdminAnalyticsDashboardLatestDsRetrieveRequest body(Object value) {this.body=value;return this;}
}
public Response retrieve(AdminAnalyticsDashboardLatestDsRetrieveRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIGetAnalyticsDashboardLatestDS",request,options);}
public Response retrieve(AdminAnalyticsDashboardLatestDsRetrieveRequest request) throws IOException,InterruptedException {return retrieve(request,new RequestOptions());}
}
