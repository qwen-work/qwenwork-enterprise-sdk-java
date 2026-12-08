package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminTrustedDevicesBatchDeletionsResource {
protected final Client client;
public AdminTrustedDevicesBatchDeletionsResource(Client client) {this.client=client;}
public static class AdminTrustedDevicesBatchDeletionsCreateRequest extends Request {
public AdminTrustedDevicesBatchDeletionsCreateRequest body(Models.Admin_OpenapifacadeTrustedDeviceBatchDeleteRequest value) {this.body=value;return this;}
}
public Response create(AdminTrustedDevicesBatchDeletionsCreateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIBatchDeleteTrustedDevices",request,options);}
public Response create(AdminTrustedDevicesBatchDeletionsCreateRequest request) throws IOException,InterruptedException {return create(request,new RequestOptions());}
}
