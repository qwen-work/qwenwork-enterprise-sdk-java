package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminOpenPlatformResource {
protected final Client client;
public AdminOpenPlatformResource(Client client) {this.client=client;}
public AdminOpenPlatformAppsResource apps() { return new AdminOpenPlatformAppsResource(client); }
}
