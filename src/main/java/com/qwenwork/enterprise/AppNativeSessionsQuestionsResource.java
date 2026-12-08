package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AppNativeSessionsQuestionsResource {
protected final Client client;
public AppNativeSessionsQuestionsResource(Client client) {this.client=client;}
public static class AppNativeSessionsQuestionsRespondRequest extends Request {
public AppNativeSessionsQuestionsRespondRequest body(Models.Sessions_QuestionResponseRequest value) {this.body=value;return this;}
public AppNativeSessionsQuestionsRespondRequest withSessionId(String value) { path.put("session_id", value);return this; }
}
public Response respond(AppNativeSessionsQuestionsRespondRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("answer-question",request,options);}
public Response respond(AppNativeSessionsQuestionsRespondRequest request) throws IOException,InterruptedException {return respond(request,new RequestOptions());}
}
