package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AppAiAssetsExpertKitsResource {
protected final Client client;
public AppAiAssetsExpertKitsResource(Client client) {this.client=client;}
public static class AppAiAssetsExpertKitsListRequest extends Request {
public AppAiAssetsExpertKitsListRequest body(Object value) {this.body=value;return this;}
public AppAiAssetsExpertKitsListRequest withKeyword(String value) { query.put("keyword", value);return this; }
public AppAiAssetsExpertKitsListRequest withPage(Long value) { query.put("page", value);return this; }
public AppAiAssetsExpertKitsListRequest withPageSize(Long value) { query.put("page_size", value);return this; }
}
public Response list(AppAiAssetsExpertKitsListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("appListAIAssetExpertKits",request,options);}
public Response list(AppAiAssetsExpertKitsListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
public void iterate(AppAiAssetsExpertKitsListRequest request, RequestOptions options, java.util.function.Predicate<Object> consumer) throws IOException,InterruptedException {client.iterate("appListAIAssetExpertKits",request,options,consumer);}
public static class AppAiAssetsExpertKitsRetrieveRequest extends Request {
public AppAiAssetsExpertKitsRetrieveRequest body(Object value) {this.body=value;return this;}
public AppAiAssetsExpertKitsRetrieveRequest withOrigin(String value) { path.put("origin", value);return this; }
public AppAiAssetsExpertKitsRetrieveRequest withId(String value) { path.put("id", value);return this; }
}
public Response retrieve(AppAiAssetsExpertKitsRetrieveRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("appGetAIAssetExpertKits",request,options);}
public Response retrieve(AppAiAssetsExpertKitsRetrieveRequest request) throws IOException,InterruptedException {return retrieve(request,new RequestOptions());}
}
