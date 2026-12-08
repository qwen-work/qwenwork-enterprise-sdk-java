package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminUserLogsResource {
protected final Client client;
public AdminUserLogsResource(Client client) {this.client=client;}
public AdminUserLogsExportResource export() { return new AdminUserLogsExportResource(client); }
public static class AdminUserLogsListRequest extends Request {
public AdminUserLogsListRequest body(Object value) {this.body=value;return this;}
public AdminUserLogsListRequest withSource(String value) { query.put("source", value);return this; }
public AdminUserLogsListRequest withUserName(String value) { query.put("user_name", value);return this; }
public AdminUserLogsListRequest withAuxiliaryIdentifier(String value) { query.put("auxiliary_identifier", value);return this; }
public AdminUserLogsListRequest withAuxiliaryValue(String value) { query.put("auxiliary_value", value);return this; }
public AdminUserLogsListRequest withAction(String value) { query.put("action", value);return this; }
public AdminUserLogsListRequest withDescription(String value) { query.put("description", value);return this; }
public AdminUserLogsListRequest withSourceIp(String value) { query.put("source_ip", value);return this; }
public AdminUserLogsListRequest withQ(String value) { query.put("q", value);return this; }
public AdminUserLogsListRequest withResult(String value) { query.put("result", value);return this; }
public AdminUserLogsListRequest withRange(String value) { query.put("range", value);return this; }
public AdminUserLogsListRequest withFrom(String value) { query.put("from", value);return this; }
public AdminUserLogsListRequest withTo(String value) { query.put("to", value);return this; }
public AdminUserLogsListRequest withDepartmentId(String value) { query.put("department_id", value);return this; }
public AdminUserLogsListRequest withPage(Long value) { query.put("page", value);return this; }
public AdminUserLogsListRequest withPageSize(Long value) { query.put("page_size", value);return this; }
public AdminUserLogsListRequest withTimezone(String value) { query.put("timezone", value);return this; }
}
public Response list(AdminUserLogsListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIListUserLogs",request,options);}
public Response list(AdminUserLogsListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
public void iterate(AdminUserLogsListRequest request, RequestOptions options, java.util.function.Predicate<Object> consumer) throws IOException,InterruptedException {client.iterate("openAPIListUserLogs",request,options,consumer);}
public static class AdminUserLogsRetrieveRequest extends Request {
public AdminUserLogsRetrieveRequest body(Object value) {this.body=value;return this;}
public AdminUserLogsRetrieveRequest withTimezone(String value) { query.put("timezone", value);return this; }
public AdminUserLogsRetrieveRequest withEventId(String value) { path.put("event_id", value);return this; }
}
public Response retrieve(AdminUserLogsRetrieveRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIGetUserLog",request,options);}
public Response retrieve(AdminUserLogsRetrieveRequest request) throws IOException,InterruptedException {return retrieve(request,new RequestOptions());}
}
