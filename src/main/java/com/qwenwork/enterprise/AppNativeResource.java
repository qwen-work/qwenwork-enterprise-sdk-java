package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AppNativeResource {
protected final Client client;
public AppNativeResource(Client client) {this.client=client;}
public AppNativeSessionsResource sessions() { return new AppNativeSessionsResource(client); }
}
