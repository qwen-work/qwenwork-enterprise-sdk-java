package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AppAiAssetsExpertKitSubmissionsUploadCredentialsResource {
protected final Client client;
public AppAiAssetsExpertKitSubmissionsUploadCredentialsResource(Client client) {this.client=client;}
public static class AppAiAssetsExpertKitSubmissionsUploadCredentialsCreateRequest extends Request {
public AppAiAssetsExpertKitSubmissionsUploadCredentialsCreateRequest body(Models.Assets_UploadAppSubmissionCredentialsRequest value) {this.body=value;return this;}
public AppAiAssetsExpertKitSubmissionsUploadCredentialsCreateRequest withXQwenWorkCSRF(String value) { headers.put("X-QwenWork-CSRF", value);return this; }
}
public Response create(AppAiAssetsExpertKitSubmissionsUploadCredentialsCreateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("appCreateExpertKitSubmissionUpload",request,options);}
public Response create(AppAiAssetsExpertKitSubmissionsUploadCredentialsCreateRequest request) throws IOException,InterruptedException {return create(request,new RequestOptions());}
}
