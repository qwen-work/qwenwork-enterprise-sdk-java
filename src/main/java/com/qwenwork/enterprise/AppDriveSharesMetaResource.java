package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AppDriveSharesMetaResource {
protected final Client client;
public AppDriveSharesMetaResource(Client client) {this.client=client;}
public static class AppDriveSharesMetaRetrieveRequest extends Request {
public AppDriveSharesMetaRetrieveRequest body(Object value) {this.body=value;return this;}
public AppDriveSharesMetaRetrieveRequest withShareId(String value) { path.put("share_id", value);return this; }
}
public Response retrieve(AppDriveSharesMetaRetrieveRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("app-get-shares-share_id-meta",request,options);}
public Response retrieve(AppDriveSharesMetaRetrieveRequest request) throws IOException,InterruptedException {return retrieve(request,new RequestOptions());}
}
