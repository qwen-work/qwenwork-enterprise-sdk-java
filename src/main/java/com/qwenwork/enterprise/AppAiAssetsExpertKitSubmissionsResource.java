package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AppAiAssetsExpertKitSubmissionsResource {
protected final Client client;
public AppAiAssetsExpertKitSubmissionsResource(Client client) {this.client=client;}
public AppAiAssetsExpertKitSubmissionsUploadCredentialsResource uploadCredentials() { return new AppAiAssetsExpertKitSubmissionsUploadCredentialsResource(client); }
public static class AppAiAssetsExpertKitSubmissionsListRequest extends Request {
public AppAiAssetsExpertKitSubmissionsListRequest body(Object value) {this.body=value;return this;}
public AppAiAssetsExpertKitSubmissionsListRequest withPage(Long value) { query.put("page", value);return this; }
public AppAiAssetsExpertKitSubmissionsListRequest withPageSize(Long value) { query.put("page_size", value);return this; }
public AppAiAssetsExpertKitSubmissionsListRequest withQ(String value) { query.put("q", value);return this; }
public AppAiAssetsExpertKitSubmissionsListRequest withStatus(String value) { query.put("status", value);return this; }
public AppAiAssetsExpertKitSubmissionsListRequest withCursor(String value) { query.put("cursor", value);return this; }
public AppAiAssetsExpertKitSubmissionsListRequest withLimit(Long value) { query.put("limit", value);return this; }
}
public Response list(AppAiAssetsExpertKitSubmissionsListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("appListExpertKitSubmissions",request,options);}
public Response list(AppAiAssetsExpertKitSubmissionsListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
public void iterate(AppAiAssetsExpertKitSubmissionsListRequest request, RequestOptions options, java.util.function.Predicate<Object> consumer) throws IOException,InterruptedException {client.iterate("appListExpertKitSubmissions",request,options,consumer);}
public static class AppAiAssetsExpertKitSubmissionsCreateRequest extends Request {
public AppAiAssetsExpertKitSubmissionsCreateRequest body(Models.Assets_SubmissionCompatiblePluginCreateRequest value) {this.body=value;return this;}
public AppAiAssetsExpertKitSubmissionsCreateRequest withXQwenWorkCSRF(String value) { headers.put("X-QwenWork-CSRF", value);return this; }
}
public Response create(AppAiAssetsExpertKitSubmissionsCreateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("appCreateExpertKitSubmission",request,options);}
public Response create(AppAiAssetsExpertKitSubmissionsCreateRequest request) throws IOException,InterruptedException {return create(request,new RequestOptions());}
public static class AppAiAssetsExpertKitSubmissionsRetrieveRequest extends Request {
public AppAiAssetsExpertKitSubmissionsRetrieveRequest body(Object value) {this.body=value;return this;}
public AppAiAssetsExpertKitSubmissionsRetrieveRequest withId(String value) { path.put("id", value);return this; }
}
public Response retrieve(AppAiAssetsExpertKitSubmissionsRetrieveRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("appGetExpertKitSubmission",request,options);}
public Response retrieve(AppAiAssetsExpertKitSubmissionsRetrieveRequest request) throws IOException,InterruptedException {return retrieve(request,new RequestOptions());}
public static class AppAiAssetsExpertKitSubmissionsCancelRequest extends Request {
public AppAiAssetsExpertKitSubmissionsCancelRequest body(Object value) {this.body=value;return this;}
public AppAiAssetsExpertKitSubmissionsCancelRequest withXQwenWorkCSRF(String value) { headers.put("X-QwenWork-CSRF", value);return this; }
public AppAiAssetsExpertKitSubmissionsCancelRequest withId(String value) { path.put("id", value);return this; }
}
public Response cancel(AppAiAssetsExpertKitSubmissionsCancelRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("appCancelExpertKitSubmission",request,options);}
public Response cancel(AppAiAssetsExpertKitSubmissionsCancelRequest request) throws IOException,InterruptedException {return cancel(request,new RequestOptions());}
}
