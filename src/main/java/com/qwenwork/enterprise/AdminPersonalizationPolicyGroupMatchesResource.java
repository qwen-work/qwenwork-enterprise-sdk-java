package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminPersonalizationPolicyGroupMatchesResource {
protected final Client client;
public AdminPersonalizationPolicyGroupMatchesResource(Client client) {this.client=client;}
public static class AdminPersonalizationPolicyGroupMatchesRetrieveRequest extends Request {
public AdminPersonalizationPolicyGroupMatchesRetrieveRequest body(Object value) {this.body=value;return this;}
public AdminPersonalizationPolicyGroupMatchesRetrieveRequest withUserId(String value) { query.put("user_id", value);return this; }
}
public Response retrieve(AdminPersonalizationPolicyGroupMatchesRetrieveRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIMatchPersonalizationPolicyGroup",request,options);}
public Response retrieve(AdminPersonalizationPolicyGroupMatchesRetrieveRequest request) throws IOException,InterruptedException {return retrieve(request,new RequestOptions());}
}
