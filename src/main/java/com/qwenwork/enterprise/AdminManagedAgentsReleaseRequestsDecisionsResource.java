package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminManagedAgentsReleaseRequestsDecisionsResource {
protected final Client client;
public AdminManagedAgentsReleaseRequestsDecisionsResource(Client client) {this.client=client;}
public static class AdminManagedAgentsReleaseRequestsDecisionsCreateRequest extends Request {
public AdminManagedAgentsReleaseRequestsDecisionsCreateRequest body(Models.Admin_OpenapifacadeManagedAgentReleaseReview value) {this.body=value;return this;}
public AdminManagedAgentsReleaseRequestsDecisionsCreateRequest withId(String value) { path.put("id", value);return this; }
public AdminManagedAgentsReleaseRequestsDecisionsCreateRequest withRequestId(String value) { path.put("request_id", value);return this; }
}
public Response create(AdminManagedAgentsReleaseRequestsDecisionsCreateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIReviewManagedAgentRelease",request,options);}
public Response create(AdminManagedAgentsReleaseRequestsDecisionsCreateRequest request) throws IOException,InterruptedException {return create(request,new RequestOptions());}
}
