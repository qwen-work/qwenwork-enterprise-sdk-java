package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AppAiAssetsBuiltinConnectorsConfigurationResource {
protected final Client client;
public AppAiAssetsBuiltinConnectorsConfigurationResource(Client client) {this.client=client;}
public static class AppAiAssetsBuiltinConnectorsConfigurationCreateRequest extends Request {
public AppAiAssetsBuiltinConnectorsConfigurationCreateRequest body(Models.Assets_WebassetsBuiltinConfigurationRequest value) {this.body=value;return this;}
public AppAiAssetsBuiltinConnectorsConfigurationCreateRequest withXQwenWorkCSRF(String value) { headers.put("X-QwenWork-CSRF", value);return this; }
public AppAiAssetsBuiltinConnectorsConfigurationCreateRequest withKey(String value) { path.put("key", value);return this; }
public AppAiAssetsBuiltinConnectorsConfigurationCreateRequest withIfMatch(String value) { headers.put("If-Match", value);return this; }
public AppAiAssetsBuiltinConnectorsConfigurationCreateRequest withIdempotencyKey(String value) { headers.put("Idempotency-Key", value);return this; }
}
public Response create(AppAiAssetsBuiltinConnectorsConfigurationCreateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("appConfigureBuiltinConnector",request,options);}
public Response create(AppAiAssetsBuiltinConnectorsConfigurationCreateRequest request) throws IOException,InterruptedException {return create(request,new RequestOptions());}
}
