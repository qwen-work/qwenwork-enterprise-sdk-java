package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AppAiAssetsSkillSubmissionsResource {
protected final Client client;
public AppAiAssetsSkillSubmissionsResource(Client client) {this.client=client;}
public AppAiAssetsSkillSubmissionsUploadCredentialsResource uploadCredentials() { return new AppAiAssetsSkillSubmissionsUploadCredentialsResource(client); }
public static class AppAiAssetsSkillSubmissionsListRequest extends Request {
public AppAiAssetsSkillSubmissionsListRequest body(Object value) {this.body=value;return this;}
public AppAiAssetsSkillSubmissionsListRequest withPage(Long value) { query.put("page", value);return this; }
public AppAiAssetsSkillSubmissionsListRequest withPageSize(Long value) { query.put("page_size", value);return this; }
public AppAiAssetsSkillSubmissionsListRequest withQ(String value) { query.put("q", value);return this; }
public AppAiAssetsSkillSubmissionsListRequest withStatus(String value) { query.put("status", value);return this; }
public AppAiAssetsSkillSubmissionsListRequest withCursor(String value) { query.put("cursor", value);return this; }
public AppAiAssetsSkillSubmissionsListRequest withLimit(Long value) { query.put("limit", value);return this; }
}
public Response list(AppAiAssetsSkillSubmissionsListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("appListSkillSubmissions",request,options);}
public Response list(AppAiAssetsSkillSubmissionsListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
public void iterate(AppAiAssetsSkillSubmissionsListRequest request, RequestOptions options, java.util.function.Predicate<Object> consumer) throws IOException,InterruptedException {client.iterate("appListSkillSubmissions",request,options,consumer);}
public static class AppAiAssetsSkillSubmissionsCreateRequest extends Request {
public AppAiAssetsSkillSubmissionsCreateRequest body(Models.Assets_SubmissionCompatibleSkillCreateRequest value) {this.body=value;return this;}
public AppAiAssetsSkillSubmissionsCreateRequest withXQwenWorkCSRF(String value) { headers.put("X-QwenWork-CSRF", value);return this; }
}
public Response create(AppAiAssetsSkillSubmissionsCreateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("appCreateSkillSubmission",request,options);}
public Response create(AppAiAssetsSkillSubmissionsCreateRequest request) throws IOException,InterruptedException {return create(request,new RequestOptions());}
public static class AppAiAssetsSkillSubmissionsRetrieveRequest extends Request {
public AppAiAssetsSkillSubmissionsRetrieveRequest body(Object value) {this.body=value;return this;}
public AppAiAssetsSkillSubmissionsRetrieveRequest withId(String value) { path.put("id", value);return this; }
}
public Response retrieve(AppAiAssetsSkillSubmissionsRetrieveRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("appGetSkillSubmission",request,options);}
public Response retrieve(AppAiAssetsSkillSubmissionsRetrieveRequest request) throws IOException,InterruptedException {return retrieve(request,new RequestOptions());}
public static class AppAiAssetsSkillSubmissionsCancelRequest extends Request {
public AppAiAssetsSkillSubmissionsCancelRequest body(Object value) {this.body=value;return this;}
public AppAiAssetsSkillSubmissionsCancelRequest withXQwenWorkCSRF(String value) { headers.put("X-QwenWork-CSRF", value);return this; }
public AppAiAssetsSkillSubmissionsCancelRequest withId(String value) { path.put("id", value);return this; }
}
public Response cancel(AppAiAssetsSkillSubmissionsCancelRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("appCancelSkillSubmission",request,options);}
public Response cancel(AppAiAssetsSkillSubmissionsCancelRequest request) throws IOException,InterruptedException {return cancel(request,new RequestOptions());}
}
