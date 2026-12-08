package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AppDriveSharesDownloadResource {
protected final Client client;
public AppDriveSharesDownloadResource(Client client) {this.client=client;}
public static class AppDriveSharesDownloadRetrieveRequest extends Request {
public AppDriveSharesDownloadRetrieveRequest body(Object value) {this.body=value;return this;}
public AppDriveSharesDownloadRetrieveRequest withShareId(String value) { path.put("share_id", value);return this; }
}
public Response retrieve(AppDriveSharesDownloadRetrieveRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("app-get-shares-share_id-download",request,options);}
public Response retrieve(AppDriveSharesDownloadRetrieveRequest request) throws IOException,InterruptedException {return retrieve(request,new RequestOptions());}
}
