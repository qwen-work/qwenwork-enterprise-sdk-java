package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminExpertSuiteUploadReviewsResource {
protected final Client client;
public AdminExpertSuiteUploadReviewsResource(Client client) {this.client=client;}
public static class AdminExpertSuiteUploadReviewsListRequest extends Request {
public AdminExpertSuiteUploadReviewsListRequest body(Object value) {this.body=value;return this;}
public AdminExpertSuiteUploadReviewsListRequest withPage(Long value) { query.put("page", value);return this; }
public AdminExpertSuiteUploadReviewsListRequest withPageSize(Long value) { query.put("page_size", value);return this; }
public AdminExpertSuiteUploadReviewsListRequest withKeyword(String value) { query.put("keyword", value);return this; }
public AdminExpertSuiteUploadReviewsListRequest withStatus(String value) { query.put("status", value);return this; }
}
public Response list(AdminExpertSuiteUploadReviewsListRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIListExpertSuiteUploadReviews",request,options);}
public Response list(AdminExpertSuiteUploadReviewsListRequest request) throws IOException,InterruptedException {return list(request,new RequestOptions());}
public void iterate(AdminExpertSuiteUploadReviewsListRequest request, RequestOptions options, java.util.function.Predicate<Object> consumer) throws IOException,InterruptedException {client.iterate("openAPIListExpertSuiteUploadReviews",request,options,consumer);}
public static class AdminExpertSuiteUploadReviewsDecisionRequest extends Request {
public AdminExpertSuiteUploadReviewsDecisionRequest body(Models.Admin_OpenapifacadeUploadReviewDecision value) {this.body=value;return this;}
public AdminExpertSuiteUploadReviewsDecisionRequest withReviewId(String value) { path.put("reviewId", value);return this; }
public AdminExpertSuiteUploadReviewsDecisionRequest withIdempotencyKey(String value) { headers.put("Idempotency-Key", value);return this; }
}
public Response decision(AdminExpertSuiteUploadReviewsDecisionRequest request, RequestOptions options) throws IOException,InterruptedException {return client.request("openAPIDecideExpertSuiteUploadReview",request,options);}
public Response decision(AdminExpertSuiteUploadReviewsDecisionRequest request) throws IOException,InterruptedException {return decision(request,new RequestOptions());}
}
