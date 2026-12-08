package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminMailServersResource {
protected final Client client;
public AdminMailServersResource(Client client) {this.client=client;}
public AdminMailServersCurrentResource current() { return new AdminMailServersCurrentResource(client); }
}
