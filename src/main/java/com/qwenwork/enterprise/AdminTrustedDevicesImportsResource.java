package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminTrustedDevicesImportsResource {
protected final Client client;
public AdminTrustedDevicesImportsResource(Client client) {this.client=client;}
public static class AdminTrustedDevicesImportsCreateRequest extends Request {
public AdminTrustedDevicesImportsCreateRequest body(java.util.Map<String,Object> value) {this.body=value;return this;}
public AdminTrustedDevicesImportsCreateRequest withIdempotencyKey(String value) { headers.put("Idempotency-Key", value);return this; }
}
public Response create(AdminTrustedDevicesImportsCreateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIImportTrustedDevices",request,options);}
public Response create(AdminTrustedDevicesImportsCreateRequest request) throws IOException,InterruptedException {return create(request,new RequestOptions());}
}
