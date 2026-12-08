package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminEnvironmentVariablesSystemResource {
protected final Client client;
public AdminEnvironmentVariablesSystemResource(Client client) {this.client=client;}
public AdminEnvironmentVariablesSystemEnabledResource enabled() { return new AdminEnvironmentVariablesSystemEnabledResource(client); }
}
