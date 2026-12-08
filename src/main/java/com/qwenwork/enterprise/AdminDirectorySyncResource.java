package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminDirectorySyncResource {
protected final Client client;
public AdminDirectorySyncResource(Client client) {this.client=client;}
public AdminDirectorySyncRunsResource runs() { return new AdminDirectorySyncRunsResource(client); }
public AdminDirectorySyncSourcesResource sources() { return new AdminDirectorySyncSourcesResource(client); }
}
