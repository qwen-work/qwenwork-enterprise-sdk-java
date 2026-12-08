package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminPersonalizationConfigsResource {
protected final Client client;
public AdminPersonalizationConfigsResource(Client client) {this.client=client;}
public AdminPersonalizationConfigsHomepageResource homepage() { return new AdminPersonalizationConfigsHomepageResource(client); }
public AdminPersonalizationConfigsInputPlaceholderResource inputPlaceholder() { return new AdminPersonalizationConfigsInputPlaceholderResource(client); }
public AdminPersonalizationConfigsLoginResource login() { return new AdminPersonalizationConfigsLoginResource(client); }
}
