package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AppSchedulerResource {
protected final Client client;
public AppSchedulerResource(Client client) {this.client=client;}
public AppSchedulerExecutionsResource executions() { return new AppSchedulerExecutionsResource(client); }
public AppSchedulerSessionGroupsResource sessionGroups() { return new AppSchedulerSessionGroupsResource(client); }
public AppSchedulerTasksResource tasks() { return new AppSchedulerTasksResource(client); }
}
