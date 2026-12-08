package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AppResource {
protected final Client client;
public AppResource(Client client) {this.client=client;}
public AppNativeResource native_() { return new AppNativeResource(client); }
public AppSchedulerResource scheduler() { return new AppSchedulerResource(client); }
public AppAiAssetsResource aiAssets() { return new AppAiAssetsResource(client); }
public AppBillingsResource billings() { return new AppBillingsResource(client); }
public AppQuotaResource quota() { return new AppQuotaResource(client); }
public AppDriveResource drive() { return new AppDriveResource(client); }
public AppFeedbackResource feedback() { return new AppFeedbackResource(client); }
public AppAgentsResource agents() { return new AppAgentsResource(client); }
public AppSessionsResource sessions() { return new AppSessionsResource(client); }
}
