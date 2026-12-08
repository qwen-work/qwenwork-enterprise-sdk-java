package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminAuditLogsSearchResource {
protected final Client client;
public AdminAuditLogsSearchResource(Client client) {this.client=client;}
public static class AdminAuditLogsSearchRetrieveRequest extends Request {
public AdminAuditLogsSearchRetrieveRequest body(Object value) {this.body=value;return this;}
public AdminAuditLogsSearchRetrieveRequest withQ(String value) { query.put("q", value);return this; }
public AdminAuditLogsSearchRetrieveRequest withActionCodes(java.util.List<String> value) { query.put("action_codes", value);return this; }
public AdminAuditLogsSearchRetrieveRequest withCategory(String value) { query.put("category", value);return this; }
public AdminAuditLogsSearchRetrieveRequest withResult(String value) { query.put("result", value);return this; }
public AdminAuditLogsSearchRetrieveRequest withRange(String value) { query.put("range", value);return this; }
public AdminAuditLogsSearchRetrieveRequest withTimezone(String value) { query.put("timezone", value);return this; }
public AdminAuditLogsSearchRetrieveRequest withFrom(String value) { query.put("from", value);return this; }
public AdminAuditLogsSearchRetrieveRequest withTo(String value) { query.put("to", value);return this; }
public AdminAuditLogsSearchRetrieveRequest withPage(Long value) { query.put("page", value);return this; }
public AdminAuditLogsSearchRetrieveRequest withPageSize(Long value) { query.put("page_size", value);return this; }
}
public Response retrieve(AdminAuditLogsSearchRetrieveRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPISearchAuditLogs",request,options);}
public Response retrieve(AdminAuditLogsSearchRetrieveRequest request) throws IOException,InterruptedException {return retrieve(request,new RequestOptions());}
}
