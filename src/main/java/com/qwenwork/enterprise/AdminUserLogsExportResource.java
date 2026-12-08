package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminUserLogsExportResource {
protected final Client client;
public AdminUserLogsExportResource(Client client) {this.client=client;}
public static class AdminUserLogsExportRetrieveRequest extends Request {
public AdminUserLogsExportRetrieveRequest body(Object value) {this.body=value;return this;}
public AdminUserLogsExportRetrieveRequest withSource(String value) { query.put("source", value);return this; }
public AdminUserLogsExportRetrieveRequest withUserName(String value) { query.put("user_name", value);return this; }
public AdminUserLogsExportRetrieveRequest withAuxiliaryIdentifier(String value) { query.put("auxiliary_identifier", value);return this; }
public AdminUserLogsExportRetrieveRequest withAuxiliaryValue(String value) { query.put("auxiliary_value", value);return this; }
public AdminUserLogsExportRetrieveRequest withAction(String value) { query.put("action", value);return this; }
public AdminUserLogsExportRetrieveRequest withDescription(String value) { query.put("description", value);return this; }
public AdminUserLogsExportRetrieveRequest withSourceIp(String value) { query.put("source_ip", value);return this; }
public AdminUserLogsExportRetrieveRequest withQ(String value) { query.put("q", value);return this; }
public AdminUserLogsExportRetrieveRequest withResult(String value) { query.put("result", value);return this; }
public AdminUserLogsExportRetrieveRequest withRange(String value) { query.put("range", value);return this; }
public AdminUserLogsExportRetrieveRequest withFrom(String value) { query.put("from", value);return this; }
public AdminUserLogsExportRetrieveRequest withTo(String value) { query.put("to", value);return this; }
public AdminUserLogsExportRetrieveRequest withDepartmentId(String value) { query.put("department_id", value);return this; }
public AdminUserLogsExportRetrieveRequest withTimezone(String value) { query.put("timezone", value);return this; }
public AdminUserLogsExportRetrieveRequest withLocale(String value) { query.put("locale", value);return this; }
}
public Response retrieve(AdminUserLogsExportRetrieveRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIExportUserLogs",request,options);}
public Response retrieve(AdminUserLogsExportRetrieveRequest request) throws IOException,InterruptedException {return retrieve(request,new RequestOptions());}
}
