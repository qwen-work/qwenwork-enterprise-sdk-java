package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminUsersSeatResource {
protected final Client client;
public AdminUsersSeatResource(Client client) {this.client=client;}
public static class AdminUsersSeatUpdateRequest extends Request {
public AdminUsersSeatUpdateRequest body(Models.Admin_OpenapifacadeUserSeatUpdate value) {this.body=value;return this;}
public AdminUsersSeatUpdateRequest withUserId(String value) { path.put("userId", value);return this; }
}
public Response update(AdminUsersSeatUpdateRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIUpdateUserSeat",request,options);}
public Response update(AdminUsersSeatUpdateRequest request) throws IOException,InterruptedException {return update(request,new RequestOptions());}
}
