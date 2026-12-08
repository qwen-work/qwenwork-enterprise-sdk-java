package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AppDriveDirectUploadsResource {
protected final Client client;
public AppDriveDirectUploadsResource(Client client) {this.client=client;}
public static class AppDriveDirectUploadsCreateRequest extends Request {
public AppDriveDirectUploadsCreateRequest body(java.util.Map<String,Object> value) {this.body=value;return this;}
public AppDriveDirectUploadsCreateRequest withIdempotencyKey(String value) { headers.put("Idempotency-Key", value);return this; }
public AppDriveDirectUploadsCreateRequest withXQwenWorkCSRF(String value) { headers.put("X-QwenWork-CSRF", value);return this; }
}
public Response create(AppDriveDirectUploadsCreateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("appCreateDriveDirectUpload",request,options);}
public Response create(AppDriveDirectUploadsCreateRequest request) throws IOException,InterruptedException {return create(request,new RequestOptions());}
public static class AppDriveDirectUploadsDeleteRequest extends Request {
public AppDriveDirectUploadsDeleteRequest body(Object value) {this.body=value;return this;}
public AppDriveDirectUploadsDeleteRequest withSessionId(String value) { path.put("session_id", value);return this; }
public AppDriveDirectUploadsDeleteRequest withXQwenWorkCSRF(String value) { headers.put("X-QwenWork-CSRF", value);return this; }
}
public Response delete(AppDriveDirectUploadsDeleteRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("appCancelDriveDirectUpload",request,options);}
public Response delete(AppDriveDirectUploadsDeleteRequest request) throws IOException,InterruptedException {return delete(request,new RequestOptions());}
public static class AppDriveDirectUploadsCompleteRequest extends Request {
public AppDriveDirectUploadsCompleteRequest body(Object value) {this.body=value;return this;}
public AppDriveDirectUploadsCompleteRequest withSessionId(String value) { path.put("session_id", value);return this; }
public AppDriveDirectUploadsCompleteRequest withXQwenWorkCSRF(String value) { headers.put("X-QwenWork-CSRF", value);return this; }
}
public Response complete(AppDriveDirectUploadsCompleteRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("appCompleteDriveDirectUpload",request,options);}
public Response complete(AppDriveDirectUploadsCompleteRequest request) throws IOException,InterruptedException {return complete(request,new RequestOptions());}
}
