package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AppAiAssetsResource {
protected final Client client;
public AppAiAssetsResource(Client client) {this.client=client;}
public AppAiAssetsAgentAuthorizationsResource agentAuthorizations() { return new AppAiAssetsAgentAuthorizationsResource(client); }
public AppAiAssetsAgentsResource agents() { return new AppAiAssetsAgentsResource(client); }
public AppAiAssetsBuiltinConnectorsResource builtinConnectors() { return new AppAiAssetsBuiltinConnectorsResource(client); }
public AppAiAssetsConnectorsResource connectors() { return new AppAiAssetsConnectorsResource(client); }
public AppAiAssetsExpertKitSubmissionsResource expertKitSubmissions() { return new AppAiAssetsExpertKitSubmissionsResource(client); }
public AppAiAssetsExpertKitsResource expertKits() { return new AppAiAssetsExpertKitsResource(client); }
public AppAiAssetsInstallationsResource installations() { return new AppAiAssetsInstallationsResource(client); }
public AppAiAssetsPreferencesResource preferences() { return new AppAiAssetsPreferencesResource(client); }
public AppAiAssetsSkillSubmissionsResource skillSubmissions() { return new AppAiAssetsSkillSubmissionsResource(client); }
public AppAiAssetsSkillsResource skills() { return new AppAiAssetsSkillsResource(client); }
}
