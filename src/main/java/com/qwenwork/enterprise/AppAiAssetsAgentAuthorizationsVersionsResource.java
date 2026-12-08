package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AppAiAssetsAgentAuthorizationsVersionsResource {
protected final Client client;
public AppAiAssetsAgentAuthorizationsVersionsResource(Client client) {this.client=client;}
public AppAiAssetsAgentAuthorizationsVersionsConnectorsResource connectors() { return new AppAiAssetsAgentAuthorizationsVersionsConnectorsResource(client); }
}
