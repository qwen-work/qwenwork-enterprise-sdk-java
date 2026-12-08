package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminEnvironmentPackagesResource {
protected final Client client;
public AdminEnvironmentPackagesResource(Client client) {this.client=client;}
public AdminEnvironmentPackagesUploadsResource uploads() { return new AdminEnvironmentPackagesUploadsResource(client); }
public AdminEnvironmentPackagesEnabledResource enabled() { return new AdminEnvironmentPackagesEnabledResource(client); }
public static class AdminEnvironmentPackagesListRequest extends Request {
public AdminEnvironmentPackagesListRequest body(Object value) {this.body=value;return this;}
public AdminEnvironmentPackagesListRequest withQ(String value) { query.put("q", value);return this; }
public AdminEnvironmentPackagesListRequest withEnabled(Boolean value) { query.put("enabled", value);return this; }
public AdminEnvironmentPackagesListRequest withDependency(String value) { query.put("dependency", value);return this; }
public AdminEnvironmentPackagesListRequest withPlatform(String value) { query.put("platform", value);return this; }
public AdminEnvironmentPackagesListRequest withArch(String value) { query.put("arch", value);return this; }
public AdminEnvironmentPackagesListRequest withPage(Long value) { query.put("page", value);return this; }
public AdminEnvironmentPackagesListRequest withPageSize(Long value) { query.put("page_size", value);return this; }
}
public Response list(AdminEnvironmentPackagesListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIListEnvironmentPackages",request,options);}
public Response list(AdminEnvironmentPackagesListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
public void iterate(AdminEnvironmentPackagesListRequest request, RequestOptions options, java.util.function.Predicate<Object> consumer) throws IOException,InterruptedException {client.iterate("openAPIListEnvironmentPackages",request,options,consumer);}
public static class AdminEnvironmentPackagesCreateRequest extends Request {
public AdminEnvironmentPackagesCreateRequest body(Models.Admin_EnvironmentpackagesUploadedPackageWrite value) {this.body=value;return this;}
}
public Response create(AdminEnvironmentPackagesCreateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPICreateEnvironmentPackage",request,options);}
public Response create(AdminEnvironmentPackagesCreateRequest request) throws IOException,InterruptedException {return create(request,new RequestOptions());}
public static class AdminEnvironmentPackagesUpdateRequest extends Request {
public AdminEnvironmentPackagesUpdateRequest body(Models.Admin_EnvironmentpackagesUploadedPackageWrite value) {this.body=value;return this;}
public AdminEnvironmentPackagesUpdateRequest withId(String value) { path.put("id", value);return this; }
}
public Response update(AdminEnvironmentPackagesUpdateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIReplaceEnvironmentPackage",request,options);}
public Response update(AdminEnvironmentPackagesUpdateRequest request) throws IOException,InterruptedException {return update(request,new RequestOptions());}
public static class AdminEnvironmentPackagesDeleteRequest extends Request {
public AdminEnvironmentPackagesDeleteRequest body(Object value) {this.body=value;return this;}
public AdminEnvironmentPackagesDeleteRequest withId(String value) { path.put("id", value);return this; }
public AdminEnvironmentPackagesDeleteRequest withExpectedRevision(Long value) { query.put("expected_revision", value);return this; }
}
public Response delete(AdminEnvironmentPackagesDeleteRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIDeleteEnvironmentPackage",request,options);}
public Response delete(AdminEnvironmentPackagesDeleteRequest request) throws IOException,InterruptedException {return delete(request,new RequestOptions());}
}
