package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AppAiAssetsAgentAuthorizationsResource {
protected final Client client;
public AppAiAssetsAgentAuthorizationsResource(Client client) {this.client=client;}
public AppAiAssetsAgentAuthorizationsVersionsResource versions() { return new AppAiAssetsAgentAuthorizationsVersionsResource(client); }
}
