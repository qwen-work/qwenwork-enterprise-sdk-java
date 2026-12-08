package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminMailTemplatesResource {
protected final Client client;
public AdminMailTemplatesResource(Client client) {this.client=client;}
public static class AdminMailTemplatesListRequest extends Request {
public AdminMailTemplatesListRequest body(Object value) {this.body=value;return this;}
public AdminMailTemplatesListRequest withPage(Long value) { query.put("page", value);return this; }
public AdminMailTemplatesListRequest withPageSize(Long value) { query.put("page_size", value);return this; }
}
public Response list(AdminMailTemplatesListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIListMailTemplates",request,options);}
public Response list(AdminMailTemplatesListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
public void iterate(AdminMailTemplatesListRequest request, RequestOptions options, java.util.function.Predicate<Object> consumer) throws IOException,InterruptedException {client.iterate("openAPIListMailTemplates",request,options,consumer);}
public static class AdminMailTemplatesUpdateRequest extends Request {
public AdminMailTemplatesUpdateRequest body(Models.Admin_OpenapifacadeMailTemplateWrite value) {this.body=value;return this;}
public AdminMailTemplatesUpdateRequest withTemplateId(String value) { path.put("template_id", value);return this; }
}
public Response update(AdminMailTemplatesUpdateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIUpdateMailTemplate",request,options);}
public Response update(AdminMailTemplatesUpdateRequest request) throws IOException,InterruptedException {return update(request,new RequestOptions());}
public static class AdminMailTemplatesPreviewRequest extends Request {
public AdminMailTemplatesPreviewRequest body(Models.Admin_OpenapifacadeMailContent value) {this.body=value;return this;}
public AdminMailTemplatesPreviewRequest withTemplateId(String value) { path.put("template_id", value);return this; }
}
public Response preview(AdminMailTemplatesPreviewRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIPreviewMailTemplate",request,options);}
public Response preview(AdminMailTemplatesPreviewRequest request) throws IOException,InterruptedException {return preview(request,new RequestOptions());}
}
