package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminAnalyticsResource {
protected final Client client;
public AdminAnalyticsResource(Client client) {this.client=client;}
public AdminAnalyticsDashboardResource dashboard() { return new AdminAnalyticsDashboardResource(client); }
public AdminAnalyticsUsageResource usage() { return new AdminAnalyticsUsageResource(client); }
}
