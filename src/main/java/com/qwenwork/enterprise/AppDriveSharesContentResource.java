package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AppDriveSharesContentResource {
protected final Client client;
public AppDriveSharesContentResource(Client client) {this.client=client;}
public static class AppDriveSharesContentRetrieveRequest extends Request {
public AppDriveSharesContentRetrieveRequest body(Object value) {this.body=value;return this;}
public AppDriveSharesContentRetrieveRequest withShareId(String value) { path.put("share_id", value);return this; }
public AppDriveSharesContentRetrieveRequest withDisposition(String value) { query.put("disposition", value);return this; }
public AppDriveSharesContentRetrieveRequest withSize(String value) { query.put("size", value);return this; }
}
public Response retrieve(AppDriveSharesContentRetrieveRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("app-get-shares-share_id-content",request,options);}
public Response retrieve(AppDriveSharesContentRetrieveRequest request) throws IOException,InterruptedException {return retrieve(request,new RequestOptions());}
}
