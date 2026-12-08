package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminTrustedDeviceRequestsTrustedDevicesResource {
protected final Client client;
public AdminTrustedDeviceRequestsTrustedDevicesResource(Client client) {this.client=client;}
public static class AdminTrustedDeviceRequestsTrustedDevicesListRequest extends Request {
public AdminTrustedDeviceRequestsTrustedDevicesListRequest body(Object value) {this.body=value;return this;}
public AdminTrustedDeviceRequestsTrustedDevicesListRequest withId(String value) { path.put("id", value);return this; }
}
public Response list(AdminTrustedDeviceRequestsTrustedDevicesListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIListTrustRequestDevices",request,options);}
public Response list(AdminTrustedDeviceRequestsTrustedDevicesListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
}
