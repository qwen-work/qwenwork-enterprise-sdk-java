package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminSeatsResource {
protected final Client client;
public AdminSeatsResource(Client client) {this.client=client;}
public static class AdminSeatsListRequest extends Request {
public AdminSeatsListRequest body(Object value) {this.body=value;return this;}
}
public Response list(AdminSeatsListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIListSeats",request,options);}
public Response list(AdminSeatsListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
}
