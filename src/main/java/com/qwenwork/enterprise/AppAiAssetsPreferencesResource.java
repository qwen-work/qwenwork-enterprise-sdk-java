package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AppAiAssetsPreferencesResource {
protected final Client client;
public AppAiAssetsPreferencesResource(Client client) {this.client=client;}
public static class AppAiAssetsPreferencesRetrieveRequest extends Request {
public AppAiAssetsPreferencesRetrieveRequest body(Object value) {this.body=value;return this;}
public AppAiAssetsPreferencesRetrieveRequest withResourceType(String value) { path.put("resource_type", value);return this; }
public AppAiAssetsPreferencesRetrieveRequest withOrigin(String value) { path.put("origin", value);return this; }
public AppAiAssetsPreferencesRetrieveRequest withId(String value) { path.put("id", value);return this; }
}
public Response retrieve(AppAiAssetsPreferencesRetrieveRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("appGetAIAssetPreference",request,options);}
public Response retrieve(AppAiAssetsPreferencesRetrieveRequest request) throws IOException,InterruptedException {return retrieve(request,new RequestOptions());}
public static class AppAiAssetsPreferencesUpdateRequest extends Request {
public AppAiAssetsPreferencesUpdateRequest body(Models.Assets_WebassetsPreferenceRequest value) {this.body=value;return this;}
public AppAiAssetsPreferencesUpdateRequest withXQwenWorkCSRF(String value) { headers.put("X-QwenWork-CSRF", value);return this; }
public AppAiAssetsPreferencesUpdateRequest withResourceType(String value) { path.put("resource_type", value);return this; }
public AppAiAssetsPreferencesUpdateRequest withOrigin(String value) { path.put("origin", value);return this; }
public AppAiAssetsPreferencesUpdateRequest withId(String value) { path.put("id", value);return this; }
public AppAiAssetsPreferencesUpdateRequest withIfMatch(String value) { headers.put("If-Match", value);return this; }
public AppAiAssetsPreferencesUpdateRequest withIdempotencyKey(String value) { headers.put("Idempotency-Key", value);return this; }
}
public Response update(AppAiAssetsPreferencesUpdateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("appSetAIAssetPreference",request,options);}
public Response update(AppAiAssetsPreferencesUpdateRequest request) throws IOException,InterruptedException {return update(request,new RequestOptions());}
}
