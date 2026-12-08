package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminAnalyticsUsageResource {
protected final Client client;
public AdminAnalyticsUsageResource(Client client) {this.client=client;}
public AdminAnalyticsUsageDepartmentsResource departments() { return new AdminAnalyticsUsageDepartmentsResource(client); }
public AdminAnalyticsUsageLatestDsResource latestDs() { return new AdminAnalyticsUsageLatestDsResource(client); }
public AdminAnalyticsUsageMemberExportResource memberExport() { return new AdminAnalyticsUsageMemberExportResource(client); }
public AdminAnalyticsUsageMembersResource members() { return new AdminAnalyticsUsageMembersResource(client); }
}
