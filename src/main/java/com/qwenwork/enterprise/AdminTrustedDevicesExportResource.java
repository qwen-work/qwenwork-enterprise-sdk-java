package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminTrustedDevicesExportResource {
protected final Client client;
public AdminTrustedDevicesExportResource(Client client) {this.client=client;}
public static class AdminTrustedDevicesExportRetrieveRequest extends Request {
public AdminTrustedDevicesExportRetrieveRequest body(Object value) {this.body=value;return this;}
public AdminTrustedDevicesExportRetrieveRequest withKeyword(String value) { query.put("keyword", value);return this; }
public AdminTrustedDevicesExportRetrieveRequest withTrusted(String value) { query.put("trusted", value);return this; }
public AdminTrustedDevicesExportRetrieveRequest withCreatedFrom(String value) { query.put("created_from", value);return this; }
public AdminTrustedDevicesExportRetrieveRequest withCreatedTo(String value) { query.put("created_to", value);return this; }
public AdminTrustedDevicesExportRetrieveRequest withAcceptLanguage(String value) { headers.put("Accept-Language", value);return this; }
}
public Response retrieve(AdminTrustedDevicesExportRetrieveRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIExportTrustedDevices",request,options);}
public Response retrieve(AdminTrustedDevicesExportRetrieveRequest request) throws IOException,InterruptedException {return retrieve(request,new RequestOptions());}
}
