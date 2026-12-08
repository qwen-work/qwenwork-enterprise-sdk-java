package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminResourceUploadsResource {
protected final Client client;
public AdminResourceUploadsResource(Client client) {this.client=client;}
public static class AdminResourceUploadsCreateRequest extends Request {
public AdminResourceUploadsCreateRequest body(Models.Admin_OpenapifacadeResourceUploadCreate value) {this.body=value;return this;}
public AdminResourceUploadsCreateRequest withIdempotencyKey(String value) { headers.put("Idempotency-Key", value);return this; }
}
public Response create(AdminResourceUploadsCreateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPICreateResourceUpload",request,options);}
public Response create(AdminResourceUploadsCreateRequest request) throws IOException,InterruptedException {return create(request,new RequestOptions());}
public static class AdminResourceUploadsRetrieveRequest extends Request {
public AdminResourceUploadsRetrieveRequest body(Object value) {this.body=value;return this;}
public AdminResourceUploadsRetrieveRequest withUploadId(String value) { path.put("uploadId", value);return this; }
}
public Response retrieve(AdminResourceUploadsRetrieveRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIGetResourceUpload",request,options);}
public Response retrieve(AdminResourceUploadsRetrieveRequest request) throws IOException,InterruptedException {return retrieve(request,new RequestOptions());}
public static class AdminResourceUploadsCompleteRequest extends Request {
public AdminResourceUploadsCompleteRequest body(Models.Admin_OpenapifacadeResourceUploadComplete value) {this.body=value;return this;}
public AdminResourceUploadsCompleteRequest withUploadId(String value) { path.put("uploadId", value);return this; }
}
public Response complete(AdminResourceUploadsCompleteRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPICompleteResourceUpload",request,options);}
public Response complete(AdminResourceUploadsCompleteRequest request) throws IOException,InterruptedException {return complete(request,new RequestOptions());}
}
