package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminModelsResource {
protected final Client client;
public AdminModelsResource(Client client) {this.client=client;}
public AdminModelsConnectionTestsResource connectionTests() { return new AdminModelsConnectionTestsResource(client); }
public AdminModelsCustomResource custom() { return new AdminModelsCustomResource(client); }
public AdminModelsSystemResource system() { return new AdminModelsSystemResource(client); }
}
