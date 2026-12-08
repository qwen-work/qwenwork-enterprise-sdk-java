package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminClientAppVersionsResource {
protected final Client client;
public AdminClientAppVersionsResource(Client client) {this.client=client;}
public static class AdminClientAppVersionsListRequest extends Request {
public AdminClientAppVersionsListRequest body(Object value) {this.body=value;return this;}
public AdminClientAppVersionsListRequest withPage(Long value) { query.put("page", value);return this; }
public AdminClientAppVersionsListRequest withPageSize(Long value) { query.put("page_size", value);return this; }
public AdminClientAppVersionsListRequest withQ(String value) { query.put("q", value);return this; }
public AdminClientAppVersionsListRequest withPlatform(String value) { query.put("platform", value);return this; }
public AdminClientAppVersionsListRequest withArch(String value) { query.put("arch", value);return this; }
public AdminClientAppVersionsListRequest withEnabled(String value) { query.put("enabled", value);return this; }
public AdminClientAppVersionsListRequest withId(String value) { query.put("id", value);return this; }
public AdminClientAppVersionsListRequest withTypedOnly(Boolean value) { query.put("typed_only", value);return this; }
public AdminClientAppVersionsListRequest withReleaseStatus(String value) { query.put("release_status", value);return this; }
public AdminClientAppVersionsListRequest withIncludeLinuxDistributions(Boolean value) { query.put("include_linux_distributions", value);return this; }
}
public Response list(AdminClientAppVersionsListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIListClientAppVersions",request,options);}
public Response list(AdminClientAppVersionsListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
public void iterate(AdminClientAppVersionsListRequest request, RequestOptions options, java.util.function.Predicate<Object> consumer) throws IOException,InterruptedException {client.iterate("openAPIListClientAppVersions",request,options,consumer);}
}
