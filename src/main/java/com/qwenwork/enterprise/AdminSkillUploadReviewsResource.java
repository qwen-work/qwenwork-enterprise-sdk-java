package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminSkillUploadReviewsResource {
protected final Client client;
public AdminSkillUploadReviewsResource(Client client) {this.client=client;}
public static class AdminSkillUploadReviewsListRequest extends Request {
public AdminSkillUploadReviewsListRequest body(Object value) {this.body=value;return this;}
public AdminSkillUploadReviewsListRequest withPage(Long value) { query.put("page", value);return this; }
public AdminSkillUploadReviewsListRequest withPageSize(Long value) { query.put("page_size", value);return this; }
}
public Response list(AdminSkillUploadReviewsListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIListSkillUploadReviews",request,options);}
public Response list(AdminSkillUploadReviewsListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
public void iterate(AdminSkillUploadReviewsListRequest request, RequestOptions options, java.util.function.Predicate<Object> consumer) throws IOException,InterruptedException {client.iterate("openAPIListSkillUploadReviews",request,options,consumer);}
public static class AdminSkillUploadReviewsDecisionRequest extends Request {
public AdminSkillUploadReviewsDecisionRequest body(Models.Admin_OpenapifacadeUploadReviewDecision value) {this.body=value;return this;}
public AdminSkillUploadReviewsDecisionRequest withReviewId(String value) { path.put("reviewId", value);return this; }
public AdminSkillUploadReviewsDecisionRequest withIdempotencyKey(String value) { headers.put("Idempotency-Key", value);return this; }
}
public Response decision(AdminSkillUploadReviewsDecisionRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIDecideSkillUploadReview",request,options);}
public Response decision(AdminSkillUploadReviewsDecisionRequest request) throws IOException,InterruptedException {return decision(request,new RequestOptions());}
}
