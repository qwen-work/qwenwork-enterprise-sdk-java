package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminMailTestsResource {
protected final Client client;
public AdminMailTestsResource(Client client) {this.client=client;}
public static class AdminMailTestsCreateRequest extends Request {
public AdminMailTestsCreateRequest body(Models.Admin_OpenapifacadeMailTestCreate value) {this.body=value;return this;}
public AdminMailTestsCreateRequest withIdempotencyKey(String value) { headers.put("Idempotency-Key", value);return this; }
}
public Response create(AdminMailTestsCreateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPICreateMailTest",request,options);}
public Response create(AdminMailTestsCreateRequest request) throws IOException,InterruptedException {return create(request,new RequestOptions());}
}
