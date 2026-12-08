package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AppAiAssetsSkillSubmissionsUploadCredentialsResource {
protected final Client client;
public AppAiAssetsSkillSubmissionsUploadCredentialsResource(Client client) {this.client=client;}
public static class AppAiAssetsSkillSubmissionsUploadCredentialsCreateRequest extends Request {
public AppAiAssetsSkillSubmissionsUploadCredentialsCreateRequest body(Models.Assets_UploadAppSubmissionCredentialsRequest value) {this.body=value;return this;}
public AppAiAssetsSkillSubmissionsUploadCredentialsCreateRequest withXQwenWorkCSRF(String value) { headers.put("X-QwenWork-CSRF", value);return this; }
}
public Response create(AppAiAssetsSkillSubmissionsUploadCredentialsCreateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("appCreateSkillSubmissionUpload",request,options);}
public Response create(AppAiAssetsSkillSubmissionsUploadCredentialsCreateRequest request) throws IOException,InterruptedException {return create(request,new RequestOptions());}
}
