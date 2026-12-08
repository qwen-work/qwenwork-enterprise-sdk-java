package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminUsersStatusResource {
protected final Client client;
public AdminUsersStatusResource(Client client) {this.client=client;}
public static class AdminUsersStatusUpdateRequest extends Request {
public AdminUsersStatusUpdateRequest body(Models.Admin_OpenapifacadeUserStatusUpdate value) {this.body=value;return this;}
public AdminUsersStatusUpdateRequest withUserId(String value) { path.put("userId", value);return this; }
}
public Response update(AdminUsersStatusUpdateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIUpdateUserStatus",request,options);}
public Response update(AdminUsersStatusUpdateRequest request) throws IOException,InterruptedException {return update(request,new RequestOptions());}
}
