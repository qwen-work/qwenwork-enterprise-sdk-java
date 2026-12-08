package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminAiLogsExportResource {
protected final Client client;
public AdminAiLogsExportResource(Client client) {this.client=client;}
public static class AdminAiLogsExportRetrieveRequest extends Request {
public AdminAiLogsExportRetrieveRequest body(Object value) {this.body=value;return this;}
public AdminAiLogsExportRetrieveRequest withSource(String value) { query.put("source", value);return this; }
public AdminAiLogsExportRetrieveRequest withUserName(String value) { query.put("user_name", value);return this; }
public AdminAiLogsExportRetrieveRequest withAuxiliaryIdentifier(String value) { query.put("auxiliary_identifier", value);return this; }
public AdminAiLogsExportRetrieveRequest withAuxiliaryValue(String value) { query.put("auxiliary_value", value);return this; }
public AdminAiLogsExportRetrieveRequest withSessionId(String value) { query.put("session_id", value);return this; }
public AdminAiLogsExportRetrieveRequest withTurnId(String value) { query.put("turn_id", value);return this; }
public AdminAiLogsExportRetrieveRequest withConversationTitle(String value) { query.put("conversation_title", value);return this; }
public AdminAiLogsExportRetrieveRequest withQ(String value) { query.put("q", value);return this; }
public AdminAiLogsExportRetrieveRequest withResult(String value) { query.put("result", value);return this; }
public AdminAiLogsExportRetrieveRequest withRange(String value) { query.put("range", value);return this; }
public AdminAiLogsExportRetrieveRequest withFrom(String value) { query.put("from", value);return this; }
public AdminAiLogsExportRetrieveRequest withTo(String value) { query.put("to", value);return this; }
public AdminAiLogsExportRetrieveRequest withDepartmentId(String value) { query.put("department_id", value);return this; }
public AdminAiLogsExportRetrieveRequest withTimezone(String value) { query.put("timezone", value);return this; }
public AdminAiLogsExportRetrieveRequest withLocale(String value) { query.put("locale", value);return this; }
}
public Response retrieve(AdminAiLogsExportRetrieveRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIExportAILogs",request,options);}
public Response retrieve(AdminAiLogsExportRetrieveRequest request) throws IOException,InterruptedException {return retrieve(request,new RequestOptions());}
}
