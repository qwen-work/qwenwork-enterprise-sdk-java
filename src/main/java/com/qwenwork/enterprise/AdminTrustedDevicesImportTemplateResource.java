package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminTrustedDevicesImportTemplateResource {
protected final Client client;
public AdminTrustedDevicesImportTemplateResource(Client client) {this.client=client;}
public static class AdminTrustedDevicesImportTemplateRetrieveRequest extends Request {
public AdminTrustedDevicesImportTemplateRetrieveRequest body(Object value) {this.body=value;return this;}
public AdminTrustedDevicesImportTemplateRetrieveRequest withAcceptLanguage(String value) { headers.put("Accept-Language", value);return this; }
}
public Response retrieve(AdminTrustedDevicesImportTemplateRetrieveRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIDownloadTrustedDeviceImportTemplate",request,options);}
public Response retrieve(AdminTrustedDevicesImportTemplateRetrieveRequest request) throws IOException,InterruptedException {return retrieve(request,new RequestOptions());}
}
