package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminPersonalizationResource {
protected final Client client;
public AdminPersonalizationResource(Client client) {this.client=client;}
public AdminPersonalizationConfigsResource configs() { return new AdminPersonalizationConfigsResource(client); }
public AdminPersonalizationLoginBackgroundUploadSessionsResource loginBackgroundUploadSessions() { return new AdminPersonalizationLoginBackgroundUploadSessionsResource(client); }
public AdminPersonalizationPolicyGroupMatchesResource policyGroupMatches() { return new AdminPersonalizationPolicyGroupMatchesResource(client); }
public AdminPersonalizationPolicyGroupsResource policyGroups() { return new AdminPersonalizationPolicyGroupsResource(client); }
}
