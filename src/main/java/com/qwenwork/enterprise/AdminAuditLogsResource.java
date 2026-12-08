package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminAuditLogsResource {
protected final Client client;
public AdminAuditLogsResource(Client client) {this.client=client;}
public AdminAuditLogsSearchResource search() { return new AdminAuditLogsSearchResource(client); }
public static class AdminAuditLogsListRequest extends Request {
public AdminAuditLogsListRequest body(Object value) {this.body=value;return this;}
public AdminAuditLogsListRequest withFrom(String value) { query.put("from", value);return this; }
public AdminAuditLogsListRequest withTo(String value) { query.put("to", value);return this; }
public AdminAuditLogsListRequest withCursor(String value) { query.put("cursor", value);return this; }
public AdminAuditLogsListRequest withPageSize(Long value) { query.put("page_size", value);return this; }
}
public Response list(AdminAuditLogsListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIPullAuditLogs",request,options);}
public Response list(AdminAuditLogsListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
public void iterate(AdminAuditLogsListRequest request, RequestOptions options, java.util.function.Predicate<Object> consumer) throws IOException,InterruptedException {client.iterate("openAPIPullAuditLogs",request,options,consumer);}
}
