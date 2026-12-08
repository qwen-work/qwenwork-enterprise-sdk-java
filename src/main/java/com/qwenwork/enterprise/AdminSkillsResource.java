package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminSkillsResource {
protected final Client client;
public AdminSkillsResource(Client client) {this.client=client;}
public static class AdminSkillsListRequest extends Request {
public AdminSkillsListRequest body(Object value) {this.body=value;return this;}
public AdminSkillsListRequest withKeyword(String value) { query.put("keyword", value);return this; }
public AdminSkillsListRequest withStatus(String value) { query.put("status", value);return this; }
public AdminSkillsListRequest withOrigin(String value) { query.put("origin", value);return this; }
public AdminSkillsListRequest withCategoryId(String value) { query.put("category_id", value);return this; }
public AdminSkillsListRequest withPage(Long value) { query.put("page", value);return this; }
public AdminSkillsListRequest withPageSize(Long value) { query.put("page_size", value);return this; }
}
public Response list(AdminSkillsListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIListSkills",request,options);}
public Response list(AdminSkillsListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
public void iterate(AdminSkillsListRequest request, RequestOptions options, java.util.function.Predicate<Object> consumer) throws IOException,InterruptedException {client.iterate("openAPIListSkills",request,options,consumer);}
public static class AdminSkillsCreateRequest extends Request {
public AdminSkillsCreateRequest body(Models.Admin_OpenapifacadeSkillCreate value) {this.body=value;return this;}
public AdminSkillsCreateRequest withIdempotencyKey(String value) { headers.put("Idempotency-Key", value);return this; }
}
public Response create(AdminSkillsCreateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPICreateSkill",request,options);}
public Response create(AdminSkillsCreateRequest request) throws IOException,InterruptedException {return create(request,new RequestOptions());}
public static class AdminSkillsUpdateRequest extends Request {
public AdminSkillsUpdateRequest body(Models.Admin_OpenapifacadeSkillUpdate value) {this.body=value;return this;}
public AdminSkillsUpdateRequest withResourceId(String value) { path.put("resourceId", value);return this; }
}
public Response update(AdminSkillsUpdateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIUpdateSkill",request,options);}
public Response update(AdminSkillsUpdateRequest request) throws IOException,InterruptedException {return update(request,new RequestOptions());}
public static class AdminSkillsDeleteRequest extends Request {
public AdminSkillsDeleteRequest body(Object value) {this.body=value;return this;}
public AdminSkillsDeleteRequest withResourceId(String value) { path.put("resourceId", value);return this; }
public AdminSkillsDeleteRequest withRevision(Long value) { query.put("revision", value);return this; }
}
public Response delete(AdminSkillsDeleteRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIDeleteSkill",request,options);}
public Response delete(AdminSkillsDeleteRequest request) throws IOException,InterruptedException {return delete(request,new RequestOptions());}
}
