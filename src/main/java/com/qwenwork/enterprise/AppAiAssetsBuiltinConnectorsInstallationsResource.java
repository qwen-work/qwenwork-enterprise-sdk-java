package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AppAiAssetsBuiltinConnectorsInstallationsResource {
protected final Client client;
public AppAiAssetsBuiltinConnectorsInstallationsResource(Client client) {this.client=client;}
public static class AppAiAssetsBuiltinConnectorsInstallationsCreateRequest extends Request {
public AppAiAssetsBuiltinConnectorsInstallationsCreateRequest body(Object value) {this.body=value;return this;}
public AppAiAssetsBuiltinConnectorsInstallationsCreateRequest withXQwenWorkCSRF(String value) { headers.put("X-QwenWork-CSRF", value);return this; }
public AppAiAssetsBuiltinConnectorsInstallationsCreateRequest withKey(String value) { path.put("key", value);return this; }
public AppAiAssetsBuiltinConnectorsInstallationsCreateRequest withIfMatch(String value) { headers.put("If-Match", value);return this; }
public AppAiAssetsBuiltinConnectorsInstallationsCreateRequest withIdempotencyKey(String value) { headers.put("Idempotency-Key", value);return this; }
}
public Response create(AppAiAssetsBuiltinConnectorsInstallationsCreateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("appInstallBuiltinConnector",request,options);}
public Response create(AppAiAssetsBuiltinConnectorsInstallationsCreateRequest request) throws IOException,InterruptedException {return create(request,new RequestOptions());}
public static class AppAiAssetsBuiltinConnectorsInstallationsDeleteRequest extends Request {
public AppAiAssetsBuiltinConnectorsInstallationsDeleteRequest body(Object value) {this.body=value;return this;}
public AppAiAssetsBuiltinConnectorsInstallationsDeleteRequest withXQwenWorkCSRF(String value) { headers.put("X-QwenWork-CSRF", value);return this; }
public AppAiAssetsBuiltinConnectorsInstallationsDeleteRequest withKey(String value) { path.put("key", value);return this; }
public AppAiAssetsBuiltinConnectorsInstallationsDeleteRequest withIfMatch(String value) { headers.put("If-Match", value);return this; }
public AppAiAssetsBuiltinConnectorsInstallationsDeleteRequest withIdempotencyKey(String value) { headers.put("Idempotency-Key", value);return this; }
}
public Response delete(AppAiAssetsBuiltinConnectorsInstallationsDeleteRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("appUninstallBuiltinConnector",request,options);}
public Response delete(AppAiAssetsBuiltinConnectorsInstallationsDeleteRequest request) throws IOException,InterruptedException {return delete(request,new RequestOptions());}
}
