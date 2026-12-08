package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminAiLogsResource {
protected final Client client;
public AdminAiLogsResource(Client client) {this.client=client;}
public AdminAiLogsExportResource export() { return new AdminAiLogsExportResource(client); }
public static class AdminAiLogsListRequest extends Request {
public AdminAiLogsListRequest body(Object value) {this.body=value;return this;}
public AdminAiLogsListRequest withSource(String value) { query.put("source", value);return this; }
public AdminAiLogsListRequest withUserName(String value) { query.put("user_name", value);return this; }
public AdminAiLogsListRequest withAuxiliaryIdentifier(String value) { query.put("auxiliary_identifier", value);return this; }
public AdminAiLogsListRequest withAuxiliaryValue(String value) { query.put("auxiliary_value", value);return this; }
public AdminAiLogsListRequest withSessionId(String value) { query.put("session_id", value);return this; }
public AdminAiLogsListRequest withTurnId(String value) { query.put("turn_id", value);return this; }
public AdminAiLogsListRequest withConversationTitle(String value) { query.put("conversation_title", value);return this; }
public AdminAiLogsListRequest withQ(String value) { query.put("q", value);return this; }
public AdminAiLogsListRequest withResult(String value) { query.put("result", value);return this; }
public AdminAiLogsListRequest withRange(String value) { query.put("range", value);return this; }
public AdminAiLogsListRequest withFrom(String value) { query.put("from", value);return this; }
public AdminAiLogsListRequest withTo(String value) { query.put("to", value);return this; }
public AdminAiLogsListRequest withDepartmentId(String value) { query.put("department_id", value);return this; }
public AdminAiLogsListRequest withPage(Long value) { query.put("page", value);return this; }
public AdminAiLogsListRequest withPageSize(Long value) { query.put("page_size", value);return this; }
public AdminAiLogsListRequest withTimezone(String value) { query.put("timezone", value);return this; }
}
public Response list(AdminAiLogsListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIListAILogs",request,options);}
public Response list(AdminAiLogsListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
public void iterate(AdminAiLogsListRequest request, RequestOptions options, java.util.function.Predicate<Object> consumer) throws IOException,InterruptedException {client.iterate("openAPIListAILogs",request,options,consumer);}
public static class AdminAiLogsRetrieveRequest extends Request {
public AdminAiLogsRetrieveRequest body(Object value) {this.body=value;return this;}
public AdminAiLogsRetrieveRequest withTimezone(String value) { query.put("timezone", value);return this; }
public AdminAiLogsRetrieveRequest withEventId(String value) { path.put("event_id", value);return this; }
}
public Response retrieve(AdminAiLogsRetrieveRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIGetAILog",request,options);}
public Response retrieve(AdminAiLogsRetrieveRequest request) throws IOException,InterruptedException {return retrieve(request,new RequestOptions());}
}
