package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AppNativeSessionsVoiceInputResource {
protected final Client client;
public AppNativeSessionsVoiceInputResource(Client client) {this.client=client;}
public static class AppNativeSessionsVoiceInputPolishRequest extends Request {
public AppNativeSessionsVoiceInputPolishRequest body(Models.Sessions_VoicePolishRequest value) {this.body=value;return this;}
}
public Response polish(AppNativeSessionsVoiceInputPolishRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("polish-voice-input",request,options);}
public Response polish(AppNativeSessionsVoiceInputPolishRequest request) throws IOException,InterruptedException {return polish(request,new RequestOptions());}
}
