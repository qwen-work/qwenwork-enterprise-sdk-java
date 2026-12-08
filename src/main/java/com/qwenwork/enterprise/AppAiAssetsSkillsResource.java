package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AppAiAssetsSkillsResource {
protected final Client client;
public AppAiAssetsSkillsResource(Client client) {this.client=client;}
public static class AppAiAssetsSkillsListRequest extends Request {
public AppAiAssetsSkillsListRequest body(Object value) {this.body=value;return this;}
public AppAiAssetsSkillsListRequest withKeyword(String value) { query.put("keyword", value);return this; }
public AppAiAssetsSkillsListRequest withPage(Long value) { query.put("page", value);return this; }
public AppAiAssetsSkillsListRequest withPageSize(Long value) { query.put("page_size", value);return this; }
}
public Response list(AppAiAssetsSkillsListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("appListAIAssetSkills",request,options);}
public Response list(AppAiAssetsSkillsListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
public void iterate(AppAiAssetsSkillsListRequest request, RequestOptions options, java.util.function.Predicate<Object> consumer) throws IOException,InterruptedException {client.iterate("appListAIAssetSkills",request,options,consumer);}
public static class AppAiAssetsSkillsRetrieveRequest extends Request {
public AppAiAssetsSkillsRetrieveRequest body(Object value) {this.body=value;return this;}
public AppAiAssetsSkillsRetrieveRequest withOrigin(String value) { path.put("origin", value);return this; }
public AppAiAssetsSkillsRetrieveRequest withId(String value) { path.put("id", value);return this; }
}
public Response retrieve(AppAiAssetsSkillsRetrieveRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("appGetAIAssetSkills",request,options);}
public Response retrieve(AppAiAssetsSkillsRetrieveRequest request) throws IOException,InterruptedException {return retrieve(request,new RequestOptions());}
}
