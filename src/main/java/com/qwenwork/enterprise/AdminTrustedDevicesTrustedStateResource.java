package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminTrustedDevicesTrustedStateResource {
protected final Client client;
public AdminTrustedDevicesTrustedStateResource(Client client) {this.client=client;}
public static class AdminTrustedDevicesTrustedStateUpdateRequest extends Request {
public AdminTrustedDevicesTrustedStateUpdateRequest body(Models.Admin_OpenapifacadeTrustedDeviceTrustedStateUpdate value) {this.body=value;return this;}
public AdminTrustedDevicesTrustedStateUpdateRequest withId(String value) { path.put("id", value);return this; }
}
public Response update(AdminTrustedDevicesTrustedStateUpdateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPISetTrustedDeviceState",request,options);}
public Response update(AdminTrustedDevicesTrustedStateUpdateRequest request) throws IOException,InterruptedException {return update(request,new RequestOptions());}
}
