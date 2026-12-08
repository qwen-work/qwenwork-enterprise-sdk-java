package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AppDriveSharesPreviewResource {
protected final Client client;
public AppDriveSharesPreviewResource(Client client) {this.client=client;}
public static class AppDriveSharesPreviewRetrieveRequest extends Request {
public AppDriveSharesPreviewRetrieveRequest body(Object value) {this.body=value;return this;}
public AppDriveSharesPreviewRetrieveRequest withShareId(String value) { path.put("share_id", value);return this; }
}
public Response retrieve(AppDriveSharesPreviewRetrieveRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("app-get-shares-share_id-preview",request,options);}
public Response retrieve(AppDriveSharesPreviewRetrieveRequest request) throws IOException,InterruptedException {return retrieve(request,new RequestOptions());}
}
