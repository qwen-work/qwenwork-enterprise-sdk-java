package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminTrustedDeviceRequestsReviewsResource {
protected final Client client;
public AdminTrustedDeviceRequestsReviewsResource(Client client) {this.client=client;}
public static class AdminTrustedDeviceRequestsReviewsCreateRequest extends Request {
public AdminTrustedDeviceRequestsReviewsCreateRequest body(Models.Admin_OpenapifacadeTrustedDeviceTrustRequestReview value) {this.body=value;return this;}
}
public Response create(AdminTrustedDeviceRequestsReviewsCreateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIReviewTrustRequests",request,options);}
public Response create(AdminTrustedDeviceRequestsReviewsCreateRequest request) throws IOException,InterruptedException {return create(request,new RequestOptions());}
}
