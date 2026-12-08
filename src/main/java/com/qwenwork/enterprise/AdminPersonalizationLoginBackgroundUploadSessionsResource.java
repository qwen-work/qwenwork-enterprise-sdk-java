package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminPersonalizationLoginBackgroundUploadSessionsResource {
protected final Client client;
public AdminPersonalizationLoginBackgroundUploadSessionsResource(Client client) {this.client=client;}
public static class AdminPersonalizationLoginBackgroundUploadSessionsCreateRequest extends Request {
public AdminPersonalizationLoginBackgroundUploadSessionsCreateRequest body(Models.Admin_PersonalizationLoginBackgroundUploadSessionRequest value) {this.body=value;return this;}
public AdminPersonalizationLoginBackgroundUploadSessionsCreateRequest withIdempotencyKey(String value) { headers.put("Idempotency-Key", value);return this; }
}
public Response create(AdminPersonalizationLoginBackgroundUploadSessionsCreateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPICreateLoginBackgroundUploadSession",request,options);}
public Response create(AdminPersonalizationLoginBackgroundUploadSessionsCreateRequest request) throws IOException,InterruptedException {return create(request,new RequestOptions());}
}
