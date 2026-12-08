package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminAnalyticsDashboardResource {
protected final Client client;
public AdminAnalyticsDashboardResource(Client client) {this.client=client;}
public AdminAnalyticsDashboardLatestDsResource latestDs() { return new AdminAnalyticsDashboardLatestDsResource(client); }
public AdminAnalyticsDashboardOverviewResource overview() { return new AdminAnalyticsDashboardOverviewResource(client); }
}
