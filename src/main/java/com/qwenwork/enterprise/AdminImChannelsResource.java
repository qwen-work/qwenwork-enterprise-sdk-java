package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminImChannelsResource {
protected final Client client;
public AdminImChannelsResource(Client client) {this.client=client;}
public static class AdminImChannelsListRequest extends Request {
public AdminImChannelsListRequest body(Object value) {this.body=value;return this;}
public AdminImChannelsListRequest withPage(Long value) { query.put("page", value);return this; }
public AdminImChannelsListRequest withPageSize(Long value) { query.put("page_size", value);return this; }
}
public Response list(AdminImChannelsListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIListIMChannels",request,options);}
public Response list(AdminImChannelsListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
public void iterate(AdminImChannelsListRequest request, RequestOptions options, java.util.function.Predicate<Object> consumer) throws IOException,InterruptedException {client.iterate("openAPIListIMChannels",request,options,consumer);}
public static class AdminImChannelsUpdateRequest extends Request {
public AdminImChannelsUpdateRequest body(Models.Admin_OpenapifacadeEnabledUpdate value) {this.body=value;return this;}
public AdminImChannelsUpdateRequest withChannelId(String value) { path.put("channelId", value);return this; }
}
public Response update(AdminImChannelsUpdateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIUpdateIMChannel",request,options);}
public Response update(AdminImChannelsUpdateRequest request) throws IOException,InterruptedException {return update(request,new RequestOptions());}
}
