package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminManagedAgentsReleaseRequestsResource {
protected final Client client;
public AdminManagedAgentsReleaseRequestsResource(Client client) {this.client=client;}
public AdminManagedAgentsReleaseRequestsDecisionsResource decisions() { return new AdminManagedAgentsReleaseRequestsDecisionsResource(client); }
}
