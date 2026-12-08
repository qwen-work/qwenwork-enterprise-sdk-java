package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AppAiAssetsInstallationsResource {
protected final Client client;
public AppAiAssetsInstallationsResource(Client client) {this.client=client;}
public static class AppAiAssetsInstallationsListRequest extends Request {
public AppAiAssetsInstallationsListRequest body(Object value) {this.body=value;return this;}
public AppAiAssetsInstallationsListRequest withKeyword(String value) { query.put("keyword", value);return this; }
public AppAiAssetsInstallationsListRequest withPage(Long value) { query.put("page", value);return this; }
public AppAiAssetsInstallationsListRequest withPageSize(Long value) { query.put("page_size", value);return this; }
public AppAiAssetsInstallationsListRequest withResourceType(String value) { query.put("resource_type", value);return this; }
}
public Response list(AppAiAssetsInstallationsListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("appListAIAssetInstallations",request,options);}
public Response list(AppAiAssetsInstallationsListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
public void iterate(AppAiAssetsInstallationsListRequest request, RequestOptions options, java.util.function.Predicate<Object> consumer) throws IOException,InterruptedException {client.iterate("appListAIAssetInstallations",request,options,consumer);}
public static class AppAiAssetsInstallationsCreateRequest extends Request {
public AppAiAssetsInstallationsCreateRequest body(Models.Assets_WebassetsInstallRequest value) {this.body=value;return this;}
public AppAiAssetsInstallationsCreateRequest withXQwenWorkCSRF(String value) { headers.put("X-QwenWork-CSRF", value);return this; }
public AppAiAssetsInstallationsCreateRequest withIfMatch(String value) { headers.put("If-Match", value);return this; }
public AppAiAssetsInstallationsCreateRequest withIdempotencyKey(String value) { headers.put("Idempotency-Key", value);return this; }
}
public Response create(AppAiAssetsInstallationsCreateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("appInstallAIAsset",request,options);}
public Response create(AppAiAssetsInstallationsCreateRequest request) throws IOException,InterruptedException {return create(request,new RequestOptions());}
public static class AppAiAssetsInstallationsDeleteRequest extends Request {
public AppAiAssetsInstallationsDeleteRequest body(Object value) {this.body=value;return this;}
public AppAiAssetsInstallationsDeleteRequest withXQwenWorkCSRF(String value) { headers.put("X-QwenWork-CSRF", value);return this; }
public AppAiAssetsInstallationsDeleteRequest withResourceType(String value) { path.put("resource_type", value);return this; }
public AppAiAssetsInstallationsDeleteRequest withOrigin(String value) { path.put("origin", value);return this; }
public AppAiAssetsInstallationsDeleteRequest withId(String value) { path.put("id", value);return this; }
public AppAiAssetsInstallationsDeleteRequest withIfMatch(String value) { headers.put("If-Match", value);return this; }
public AppAiAssetsInstallationsDeleteRequest withIdempotencyKey(String value) { headers.put("Idempotency-Key", value);return this; }
}
public Response delete(AppAiAssetsInstallationsDeleteRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("appUninstallAIAsset",request,options);}
public Response delete(AppAiAssetsInstallationsDeleteRequest request) throws IOException,InterruptedException {return delete(request,new RequestOptions());}
}
