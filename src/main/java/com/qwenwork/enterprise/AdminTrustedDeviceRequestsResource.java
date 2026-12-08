package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminTrustedDeviceRequestsResource {
protected final Client client;
public AdminTrustedDeviceRequestsResource(Client client) {this.client=client;}
public AdminTrustedDeviceRequestsReviewsResource reviews() { return new AdminTrustedDeviceRequestsReviewsResource(client); }
public AdminTrustedDeviceRequestsTrustedDevicesResource trustedDevices() { return new AdminTrustedDeviceRequestsTrustedDevicesResource(client); }
public static class AdminTrustedDeviceRequestsListRequest extends Request {
public AdminTrustedDeviceRequestsListRequest body(Object value) {this.body=value;return this;}
public AdminTrustedDeviceRequestsListRequest withKeyword(String value) { query.put("keyword", value);return this; }
public AdminTrustedDeviceRequestsListRequest withStatus(String value) { query.put("status", value);return this; }
}
public Response list(AdminTrustedDeviceRequestsListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIListTrustRequests",request,options);}
public Response list(AdminTrustedDeviceRequestsListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
public static class AdminTrustedDeviceRequestsInspectionsRequest extends Request {
public AdminTrustedDeviceRequestsInspectionsRequest body(Object value) {this.body=value;return this;}
public AdminTrustedDeviceRequestsInspectionsRequest withId(String value) { path.put("id", value);return this; }
}
public Response inspections(AdminTrustedDeviceRequestsInspectionsRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIInspectTrustRequest",request,options);}
public Response inspections(AdminTrustedDeviceRequestsInspectionsRequest request) throws IOException,InterruptedException {return inspections(request,new RequestOptions());}
}
