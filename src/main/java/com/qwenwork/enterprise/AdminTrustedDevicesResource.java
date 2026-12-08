package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminTrustedDevicesResource {
protected final Client client;
public AdminTrustedDevicesResource(Client client) {this.client=client;}
public AdminTrustedDevicesBatchDeletionsResource batchDeletions() { return new AdminTrustedDevicesBatchDeletionsResource(client); }
public AdminTrustedDevicesExportResource export() { return new AdminTrustedDevicesExportResource(client); }
public AdminTrustedDevicesImportTemplateResource importTemplate() { return new AdminTrustedDevicesImportTemplateResource(client); }
public AdminTrustedDevicesImportsResource imports() { return new AdminTrustedDevicesImportsResource(client); }
public AdminTrustedDevicesTrustedStateResource trustedState() { return new AdminTrustedDevicesTrustedStateResource(client); }
public static class AdminTrustedDevicesListRequest extends Request {
public AdminTrustedDevicesListRequest body(Object value) {this.body=value;return this;}
public AdminTrustedDevicesListRequest withPage(Long value) { query.put("page", value);return this; }
public AdminTrustedDevicesListRequest withPageSize(Long value) { query.put("page_size", value);return this; }
public AdminTrustedDevicesListRequest withKeyword(String value) { query.put("keyword", value);return this; }
public AdminTrustedDevicesListRequest withTrusted(String value) { query.put("trusted", value);return this; }
public AdminTrustedDevicesListRequest withCreatedFrom(String value) { query.put("created_from", value);return this; }
public AdminTrustedDevicesListRequest withCreatedTo(String value) { query.put("created_to", value);return this; }
}
public Response list(AdminTrustedDevicesListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIListTrustedDevices",request,options);}
public Response list(AdminTrustedDevicesListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
public void iterate(AdminTrustedDevicesListRequest request, RequestOptions options, java.util.function.Predicate<Object> consumer) throws IOException,InterruptedException {client.iterate("openAPIListTrustedDevices",request,options,consumer);}
public static class AdminTrustedDevicesCreateRequest extends Request {
public AdminTrustedDevicesCreateRequest body(Models.Admin_OpenapifacadeTrustedDeviceCreate value) {this.body=value;return this;}
public AdminTrustedDevicesCreateRequest withIdempotencyKey(String value) { headers.put("Idempotency-Key", value);return this; }
}
public Response create(AdminTrustedDevicesCreateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPICreateTrustedDevice",request,options);}
public Response create(AdminTrustedDevicesCreateRequest request) throws IOException,InterruptedException {return create(request,new RequestOptions());}
public static class AdminTrustedDevicesDeleteRequest extends Request {
public AdminTrustedDevicesDeleteRequest body(Object value) {this.body=value;return this;}
public AdminTrustedDevicesDeleteRequest withId(String value) { path.put("id", value);return this; }
public AdminTrustedDevicesDeleteRequest withVersion(Long value) { query.put("version", value);return this; }
}
public Response delete(AdminTrustedDevicesDeleteRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIDeleteTrustedDevice",request,options);}
public Response delete(AdminTrustedDevicesDeleteRequest request) throws IOException,InterruptedException {return delete(request,new RequestOptions());}
}
