package com.qwenwork.enterprise;
import java.util.*;
public final class Models { private Models() {}
public static class Admin_OpenapifacadeAdminMenuPermissionList extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeAdminMenuPermissionList withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeAdminMenuPermissionList withMenus(java.util.List<Models.Admin_OpenapifacadeAdminMenu> value) { put("menus",value);return this; }
public Admin_OpenapifacadeAdminMenuPermissionList withPermissions(java.util.List<Models.Admin_OpenapifacadeAdminMenuPermission> value) { put("permissions",value);return this; }
}
public static class Admin_OpenapifacadeAdminMenu extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeAdminMenu withCode(String value) { put("code",value);return this; }
public Admin_OpenapifacadeAdminMenu withDisplayOrder(Long value) { put("display_order",value);return this; }
public Admin_OpenapifacadeAdminMenu withParentCode(String value) { put("parent_code",value);return this; }
}
public static class Admin_OpenapifacadeAdminMenuPermission extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeAdminMenuPermission withAction(String value) { put("action",value);return this; }
public Admin_OpenapifacadeAdminMenuPermission withCode(String value) { put("code",value);return this; }
public Admin_OpenapifacadeAdminMenuPermission withDescription(String value) { put("description",value);return this; }
public Admin_OpenapifacadeAdminMenuPermission withMenuCode(String value) { put("menu_code",value);return this; }
public Admin_OpenapifacadeAdminMenuPermission withResource(String value) { put("resource",value);return this; }
}
public static class Admin_OpenapiadmissionErrorBody extends LinkedHashMap<String,Object> {
public Admin_OpenapiadmissionErrorBody withCode(String value) { put("code",value);return this; }
public Admin_OpenapiadmissionErrorBody withDetail(String value) { put("detail",value);return this; }
public Admin_OpenapiadmissionErrorBody withError(String value) { put("error",value);return this; }
public Admin_OpenapiadmissionErrorBody withRequestId(String value) { put("request_id",value);return this; }
}
public static class Admin_OpenapiErrorResponse extends LinkedHashMap<String,Object> {
public Admin_OpenapiErrorResponse withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapiErrorResponse withCode(String value) { put("code",value);return this; }
public Admin_OpenapiErrorResponse withDetail(String value) { put("detail",value);return this; }
public Admin_OpenapiErrorResponse withDetails(Models.Admin_OpenapiErrorDetails value) { put("details",value);return this; }
public Admin_OpenapiErrorResponse withError(String value) { put("error",value);return this; }
}
public static class Admin_OpenapiErrorDetails extends LinkedHashMap<String,Object> {
public Admin_OpenapiErrorDetails withField(String value) { put("field",value);return this; }
public Admin_OpenapiErrorDetails withReason(String value) { put("reason",value);return this; }
public Admin_OpenapiErrorDetails withSuggestion(String value) { put("suggestion",value);return this; }
}
public static class Admin_OpenapifacadeAdminRoleList extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeAdminRoleList withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeAdminRoleList withItems(java.util.List<Models.Admin_OpenapifacadeAdminRole> value) { put("items",value);return this; }
public Admin_OpenapifacadeAdminRoleList withPage(Long value) { put("page",value);return this; }
public Admin_OpenapifacadeAdminRoleList withPageSize(Long value) { put("page_size",value);return this; }
public Admin_OpenapifacadeAdminRoleList withTotalItems(Long value) { put("total_items",value);return this; }
public Admin_OpenapifacadeAdminRoleList withTotalPages(Long value) { put("total_pages",value);return this; }
}
public static class Admin_OpenapifacadeAdminRole extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeAdminRole withCreatedAt(String value) { put("created_at",value);return this; }
public Admin_OpenapifacadeAdminRole withDescription(String value) { put("description",value);return this; }
public Admin_OpenapifacadeAdminRole withId(String value) { put("id",value);return this; }
public Admin_OpenapifacadeAdminRole withMemberCount(Long value) { put("member_count",value);return this; }
public Admin_OpenapifacadeAdminRole withName(String value) { put("name",value);return this; }
public Admin_OpenapifacadeAdminRole withPermissionCount(Long value) { put("permission_count",value);return this; }
public Admin_OpenapifacadeAdminRole withSystem(Boolean value) { put("system",value);return this; }
public Admin_OpenapifacadeAdminRole withUpdatedAt(String value) { put("updated_at",value);return this; }
}
public static class Admin_OpenapifacadeAdminRoleWrite extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeAdminRoleWrite withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeAdminRoleWrite withDescription(String value) { put("description",value);return this; }
public Admin_OpenapifacadeAdminRoleWrite withMemberIds(java.util.List<String> value) { put("member_ids",value);return this; }
public Admin_OpenapifacadeAdminRoleWrite withName(String value) { put("name",value);return this; }
public Admin_OpenapifacadeAdminRoleWrite withPermissions(java.util.List<String> value) { put("permissions",value);return this; }
public Admin_OpenapifacadeAdminRoleWrite withScopes(java.util.List<Models.Admin_OpenapifacadeAdminRoleScope> value) { put("scopes",value);return this; }
}
public static class Admin_OpenapifacadeAdminRoleScope extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeAdminRoleScope withIncludeDescendants(Boolean value) { put("include_descendants",value);return this; }
public Admin_OpenapifacadeAdminRoleScope withSubjectId(String value) { put("subject_id",value);return this; }
public Admin_OpenapifacadeAdminRoleScope withSubjectType(String value) { put("subject_type",value);return this; }
}
public static class Admin_OpenapifacadeAdminRoleMutation extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeAdminRoleMutation withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeAdminRoleMutation withCreatedAt(String value) { put("created_at",value);return this; }
public Admin_OpenapifacadeAdminRoleMutation withDescription(String value) { put("description",value);return this; }
public Admin_OpenapifacadeAdminRoleMutation withId(String value) { put("id",value);return this; }
public Admin_OpenapifacadeAdminRoleMutation withMemberIds(java.util.List<String> value) { put("member_ids",value);return this; }
public Admin_OpenapifacadeAdminRoleMutation withName(String value) { put("name",value);return this; }
public Admin_OpenapifacadeAdminRoleMutation withPermissions(java.util.List<String> value) { put("permissions",value);return this; }
public Admin_OpenapifacadeAdminRoleMutation withScopes(java.util.List<Models.Admin_OpenapifacadeAdminRoleScope> value) { put("scopes",value);return this; }
public Admin_OpenapifacadeAdminRoleMutation withSystem(Boolean value) { put("system",value);return this; }
public Admin_OpenapifacadeAdminRoleMutation withUpdatedAt(String value) { put("updated_at",value);return this; }
}
public static class Admin_OpenapifacadeClientLogAIListResponse extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeClientLogAIListResponse withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeClientLogAIListResponse withEffectiveFrom(String value) { put("effective_from",value);return this; }
public Admin_OpenapifacadeClientLogAIListResponse withEffectiveTo(String value) { put("effective_to",value);return this; }
public Admin_OpenapifacadeClientLogAIListResponse withItems(java.util.List<Models.Admin_OpenapifacadeClientLogAIListItem> value) { put("items",value);return this; }
public Admin_OpenapifacadeClientLogAIListResponse withPage(Long value) { put("page",value);return this; }
public Admin_OpenapifacadeClientLogAIListResponse withPageSize(Long value) { put("page_size",value);return this; }
public Admin_OpenapifacadeClientLogAIListResponse withTotal(Long value) { put("total",value);return this; }
}
public static class Admin_OpenapifacadeClientLogAIListItem extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeClientLogAIListItem withAction(String value) { put("action",value);return this; }
public Admin_OpenapifacadeClientLogAIListItem withData(Models.Admin_OpenapifacadeClientLogAIData value) { put("data",value);return this; }
public Admin_OpenapifacadeClientLogAIListItem withDepartmentIdSnapshot(String value) { put("department_id_snapshot",value);return this; }
public Admin_OpenapifacadeClientLogAIListItem withDepartmentNameSnapshot(String value) { put("department_name_snapshot",value);return this; }
public Admin_OpenapifacadeClientLogAIListItem withDepartmentPathSnapshot(String value) { put("department_path_snapshot",value);return this; }
public Admin_OpenapifacadeClientLogAIListItem withDepartmentSnapshots(java.util.List<Models.Admin_OpenapifacadeClientLogDepartment> value) { put("department_snapshots",value);return this; }
public Admin_OpenapifacadeClientLogAIListItem withEventId(String value) { put("event_id",value);return this; }
public Admin_OpenapifacadeClientLogAIListItem withEventName(String value) { put("event_name",value);return this; }
public Admin_OpenapifacadeClientLogAIListItem withEventTime(String value) { put("event_time",value);return this; }
public Admin_OpenapifacadeClientLogAIListItem withEventType(String value) { put("event_type",value);return this; }
public Admin_OpenapifacadeClientLogAIListItem withResult(String value) { put("result",value);return this; }
public Admin_OpenapifacadeClientLogAIListItem withSessionId(String value) { put("session_id",value);return this; }
public Admin_OpenapifacadeClientLogAIListItem withSource(String value) { put("source",value);return this; }
public Admin_OpenapifacadeClientLogAIListItem withSourceIp(String value) { put("source_ip",value);return this; }
public Admin_OpenapifacadeClientLogAIListItem withTurnId(String value) { put("turn_id",value);return this; }
public Admin_OpenapifacadeClientLogAIListItem withUserEmailSnapshot(String value) { put("user_email_snapshot",value);return this; }
public Admin_OpenapifacadeClientLogAIListItem withUserId(String value) { put("user_id",value);return this; }
public Admin_OpenapifacadeClientLogAIListItem withUserNameSnapshot(String value) { put("user_name_snapshot",value);return this; }
}
public static class Admin_OpenapifacadeClientLogAIData extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeClientLogAIData withArtifacts(java.util.List<String> value) { put("artifacts",value);return this; }
public Admin_OpenapifacadeClientLogAIData withCalls(java.util.List<Models.Admin_OpenapifacadeClientLogCall> value) { put("calls",value);return this; }
public Admin_OpenapifacadeClientLogAIData withConversationTitle(String value) { put("conversation_title",value);return this; }
public Admin_OpenapifacadeClientLogAIData withExtensions(java.util.Map<String,Object> value) { put("extensions",value);return this; }
public Admin_OpenapifacadeClientLogAIData withModel(String value) { put("model",value);return this; }
public Admin_OpenapifacadeClientLogAIData withUploadedFileNames(java.util.List<String> value) { put("uploaded_file_names",value);return this; }
}
public static class Admin_OpenapifacadeClientLogCall extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeClientLogCall withName(String value) { put("name",value);return this; }
public Admin_OpenapifacadeClientLogCall withResult(String value) { put("result",value);return this; }
public Admin_OpenapifacadeClientLogCall withType(String value) { put("type",value);return this; }
}
public static class Admin_OpenapifacadeClientLogDepartment extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeClientLogDepartment withId(String value) { put("id",value);return this; }
public Admin_OpenapifacadeClientLogDepartment withName(String value) { put("name",value);return this; }
public Admin_OpenapifacadeClientLogDepartment withPath(String value) { put("path",value);return this; }
}
public static class Admin_OpenapifacadeClientLogAIDetailResponse extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeClientLogAIDetailResponse withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeClientLogAIDetailResponse withAction(String value) { put("action",value);return this; }
public Admin_OpenapifacadeClientLogAIDetailResponse withData(Models.Admin_OpenapifacadeClientLogAIData value) { put("data",value);return this; }
public Admin_OpenapifacadeClientLogAIDetailResponse withDepartmentIdSnapshot(String value) { put("department_id_snapshot",value);return this; }
public Admin_OpenapifacadeClientLogAIDetailResponse withDepartmentNameSnapshot(String value) { put("department_name_snapshot",value);return this; }
public Admin_OpenapifacadeClientLogAIDetailResponse withDepartmentPathSnapshot(String value) { put("department_path_snapshot",value);return this; }
public Admin_OpenapifacadeClientLogAIDetailResponse withDepartmentSnapshots(java.util.List<Models.Admin_OpenapifacadeClientLogDepartment> value) { put("department_snapshots",value);return this; }
public Admin_OpenapifacadeClientLogAIDetailResponse withEventId(String value) { put("event_id",value);return this; }
public Admin_OpenapifacadeClientLogAIDetailResponse withEventName(String value) { put("event_name",value);return this; }
public Admin_OpenapifacadeClientLogAIDetailResponse withEventTime(String value) { put("event_time",value);return this; }
public Admin_OpenapifacadeClientLogAIDetailResponse withEventType(String value) { put("event_type",value);return this; }
public Admin_OpenapifacadeClientLogAIDetailResponse withOrgId(String value) { put("org_id",value);return this; }
public Admin_OpenapifacadeClientLogAIDetailResponse withReceivedAt(String value) { put("received_at",value);return this; }
public Admin_OpenapifacadeClientLogAIDetailResponse withResult(String value) { put("result",value);return this; }
public Admin_OpenapifacadeClientLogAIDetailResponse withSchemaVersion(Long value) { put("schema_version",value);return this; }
public Admin_OpenapifacadeClientLogAIDetailResponse withSessionId(String value) { put("session_id",value);return this; }
public Admin_OpenapifacadeClientLogAIDetailResponse withSource(String value) { put("source",value);return this; }
public Admin_OpenapifacadeClientLogAIDetailResponse withSourceIp(String value) { put("source_ip",value);return this; }
public Admin_OpenapifacadeClientLogAIDetailResponse withTurnId(String value) { put("turn_id",value);return this; }
public Admin_OpenapifacadeClientLogAIDetailResponse withUserEmailSnapshot(String value) { put("user_email_snapshot",value);return this; }
public Admin_OpenapifacadeClientLogAIDetailResponse withUserId(String value) { put("user_id",value);return this; }
public Admin_OpenapifacadeClientLogAIDetailResponse withUserNameSnapshot(String value) { put("user_name_snapshot",value);return this; }
}
public static class Admin_OpenapifacadeAnalyticsLatestDS extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeAnalyticsLatestDS withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeAnalyticsLatestDS withDs(String value) { put("ds",value);return this; }
}
public static class Admin_OpenapifacadeAnalyticsOverview extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeAnalyticsOverview withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeAnalyticsOverview withDailyTrend(java.util.List<Models.Admin_OpenapifacadeAnalyticsPoint> value) { put("daily_trend",value);return this; }
public Admin_OpenapifacadeAnalyticsOverview withDs(String value) { put("ds",value);return this; }
public Admin_OpenapifacadeAnalyticsOverview withLastDataUpdateTime(String value) { put("last_data_update_time",value);return this; }
public Admin_OpenapifacadeAnalyticsOverview withMetrics(Object value) { put("metrics",value);return this; }
public Admin_OpenapifacadeAnalyticsOverview withOrgId(String value) { put("org_id",value);return this; }
public Admin_OpenapifacadeAnalyticsOverview withPeriod(Object value) { put("period",value);return this; }
public Admin_OpenapifacadeAnalyticsOverview withQuotaSnapshot(Models.Admin_OpenapifacadeAnalyticsQuotaSnapshot value) { put("quota_snapshot",value);return this; }
public Admin_OpenapifacadeAnalyticsOverview withRetentionDays(Long value) { put("retention_days",value);return this; }
public Admin_OpenapifacadeAnalyticsOverview withSubscribed(Boolean value) { put("subscribed",value);return this; }
public Admin_OpenapifacadeAnalyticsOverview withTimezone(String value) { put("timezone",value);return this; }
}
public static class Admin_OpenapifacadeAnalyticsPoint extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeAnalyticsPoint withCredits(Double value) { put("credits",value);return this; }
public Admin_OpenapifacadeAnalyticsPoint withDate(String value) { put("date",value);return this; }
}
public static class Admin_OpenapifacadeAnalyticsMetrics extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeAnalyticsMetrics withActiveMemberCount(Long value) { put("active_member_count",value);return this; }
public Admin_OpenapifacadeAnalyticsMetrics withActiveMemberRate(Double value) { put("active_member_rate",value);return this; }
public Admin_OpenapifacadeAnalyticsMetrics withDailyAverageCredits(Double value) { put("daily_average_credits",value);return this; }
public Admin_OpenapifacadeAnalyticsMetrics withSeatCount(Long value) { put("seat_count",value);return this; }
public Admin_OpenapifacadeAnalyticsMetrics withTotalCreditsUsed(Double value) { put("total_credits_used",value);return this; }
}
public static class Admin_OpenapifacadeAnalyticsPeriod extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeAnalyticsPeriod withDays(Long value) { put("days",value);return this; }
public Admin_OpenapifacadeAnalyticsPeriod withEndDate(String value) { put("end_date",value);return this; }
public Admin_OpenapifacadeAnalyticsPeriod withKey(String value) { put("key",value);return this; }
public Admin_OpenapifacadeAnalyticsPeriod withLabel(String value) { put("label",value);return this; }
public Admin_OpenapifacadeAnalyticsPeriod withStartDate(String value) { put("start_date",value);return this; }
}
public static class Admin_OpenapifacadeAnalyticsQuotaSnapshot extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeAnalyticsQuotaSnapshot withCycleEndDate(String value) { put("cycle_end_date",value);return this; }
public Admin_OpenapifacadeAnalyticsQuotaSnapshot withCycleStartDate(String value) { put("cycle_start_date",value);return this; }
public Admin_OpenapifacadeAnalyticsQuotaSnapshot withNextResetDate(String value) { put("next_reset_date",value);return this; }
public Admin_OpenapifacadeAnalyticsQuotaSnapshot withRemainingCredits(Double value) { put("remaining_credits",value);return this; }
}
public static class Admin_OpenapifacadeAnalyticsDepartmentList extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeAnalyticsDepartmentList withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeAnalyticsDepartmentList withItems(java.util.List<Models.Admin_OpenapifacadeAnalyticsDepartment> value) { put("items",value);return this; }
public Admin_OpenapifacadeAnalyticsDepartmentList withLastDataUpdateTime(String value) { put("last_data_update_time",value);return this; }
}
public static class Admin_OpenapifacadeAnalyticsDepartment extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeAnalyticsDepartment withDepartmentId(String value) { put("department_id",value);return this; }
public Admin_OpenapifacadeAnalyticsDepartment withMemberCount(Long value) { put("member_count",value);return this; }
public Admin_OpenapifacadeAnalyticsDepartment withUsedCredits(Double value) { put("used_credits",value);return this; }
}
public static class Admin_OpenapifacadeAnalyticsExportRequest extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeAnalyticsExportRequest withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeAnalyticsExportRequest withDs(String value) { put("ds",value);return this; }
public Admin_OpenapifacadeAnalyticsExportRequest withIncludeConversationCounts(Boolean value) { put("include_conversation_counts",value);return this; }
public Admin_OpenapifacadeAnalyticsExportRequest withPeriod(String value) { put("period",value);return this; }
}
public static class Admin_OpenapifacadeAnalyticsMemberList extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeAnalyticsMemberList withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeAnalyticsMemberList withHasMore(Boolean value) { put("has_more",value);return this; }
public Admin_OpenapifacadeAnalyticsMemberList withItems(java.util.List<Models.Admin_OpenapifacadeAnalyticsMember> value) { put("items",value);return this; }
public Admin_OpenapifacadeAnalyticsMemberList withLastDataUpdateTime(String value) { put("last_data_update_time",value);return this; }
public Admin_OpenapifacadeAnalyticsMemberList withNextResetDate(String value) { put("next_reset_date",value);return this; }
public Admin_OpenapifacadeAnalyticsMemberList withPage(Long value) { put("page",value);return this; }
public Admin_OpenapifacadeAnalyticsMemberList withPageSize(Long value) { put("page_size",value);return this; }
public Admin_OpenapifacadeAnalyticsMemberList withTotal(Long value) { put("total",value);return this; }
}
public static class Admin_OpenapifacadeAnalyticsMember extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeAnalyticsMember withAvatar(String value) { put("avatar",value);return this; }
public Admin_OpenapifacadeAnalyticsMember withCycleQuotaCredits(Double value) { put("cycle_quota_credits",value);return this; }
public Admin_OpenapifacadeAnalyticsMember withCycleUsedCredits(Double value) { put("cycle_used_credits",value);return this; }
public Admin_OpenapifacadeAnalyticsMember withDepartmentName(String value) { put("department_name",value);return this; }
public Admin_OpenapifacadeAnalyticsMember withEmail(String value) { put("email",value);return this; }
public Admin_OpenapifacadeAnalyticsMember withLastUsedAt(String value) { put("last_used_at",value);return this; }
public Admin_OpenapifacadeAnalyticsMember withQuotaUsageRate(Double value) { put("quota_usage_rate",value);return this; }
public Admin_OpenapifacadeAnalyticsMember withSessionCount(Long value) { put("session_count",value);return this; }
public Admin_OpenapifacadeAnalyticsMember withStatus(String value) { put("status",value);return this; }
public Admin_OpenapifacadeAnalyticsMember withTurnCount(Long value) { put("turn_count",value);return this; }
public Admin_OpenapifacadeAnalyticsMember withUsedCredits(Double value) { put("used_credits",value);return this; }
public Admin_OpenapifacadeAnalyticsMember withUserId(String value) { put("user_id",value);return this; }
public Admin_OpenapifacadeAnalyticsMember withUserName(String value) { put("user_name",value);return this; }
}
public static class Admin_OpenapifacadeAnalyticsMemberTrend extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeAnalyticsMemberTrend withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeAnalyticsMemberTrend withEndDate(String value) { put("end_date",value);return this; }
public Admin_OpenapifacadeAnalyticsMemberTrend withLastDataUpdateTime(String value) { put("last_data_update_time",value);return this; }
public Admin_OpenapifacadeAnalyticsMemberTrend withPoints(java.util.List<Models.Admin_OpenapifacadeAnalyticsMemberTrendPoint> value) { put("points",value);return this; }
public Admin_OpenapifacadeAnalyticsMemberTrend withStartDate(String value) { put("start_date",value);return this; }
public Admin_OpenapifacadeAnalyticsMemberTrend withUserId(String value) { put("user_id",value);return this; }
public Admin_OpenapifacadeAnalyticsMemberTrend withUserName(String value) { put("user_name",value);return this; }
}
public static class Admin_OpenapifacadeAnalyticsMemberTrendPoint extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeAnalyticsMemberTrendPoint withCredits(Double value) { put("credits",value);return this; }
public Admin_OpenapifacadeAnalyticsMemberTrendPoint withDate(String value) { put("date",value);return this; }
public Admin_OpenapifacadeAnalyticsMemberTrendPoint withSessionCount(Long value) { put("session_count",value);return this; }
public Admin_OpenapifacadeAnalyticsMemberTrendPoint withTurnCount(Long value) { put("turn_count",value);return this; }
}
public static class Admin_OpenapifacadeAppUserTokenIssue extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeAppUserTokenIssue withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeAppUserTokenIssue withQid(String value) { put("qid",value);return this; }
}
public static class Admin_OpenapifacadeAppUserToken extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeAppUserToken withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeAppUserToken withAccessToken(String value) { put("access_token",value);return this; }
public Admin_OpenapifacadeAppUserToken withExpiresIn(Long value) { put("expires_in",value);return this; }
public Admin_OpenapifacadeAppUserToken withTokenType(String value) { put("token_type",value);return this; }
}
public static class Admin_OpenapifacadeAuditLogPage extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeAuditLogPage withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeAuditLogPage withHasMore(Boolean value) { put("has_more",value);return this; }
public Admin_OpenapifacadeAuditLogPage withItems(java.util.List<Models.Admin_OpenapifacadeAuditLog> value) { put("items",value);return this; }
public Admin_OpenapifacadeAuditLogPage withNextCursor(String value) { put("next_cursor",value);return this; }
}
public static class Admin_OpenapifacadeAuditLog extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeAuditLog withActionCode(String value) { put("action_code",value);return this; }
public Admin_OpenapifacadeAuditLog withActorAuxiliaryIdentifierSnapshot(String value) { put("actor_auxiliary_identifier_snapshot",value);return this; }
public Admin_OpenapifacadeAuditLog withActorAuxiliaryValueSnapshot(String value) { put("actor_auxiliary_value_snapshot",value);return this; }
public Admin_OpenapifacadeAuditLog withActorEmailSnapshot(String value) { put("actor_email_snapshot",value);return this; }
public Admin_OpenapifacadeAuditLog withActorNameSnapshot(String value) { put("actor_name_snapshot",value);return this; }
public Admin_OpenapifacadeAuditLog withActorQidSnapshot(String value) { put("actor_qid_snapshot",value);return this; }
public Admin_OpenapifacadeAuditLog withActorUserId(String value) { put("actor_user_id",value);return this; }
public Admin_OpenapifacadeAuditLog withAfterDisplay(String value) { put("after_display",value);return this; }
public Admin_OpenapifacadeAuditLog withBeforeDisplay(String value) { put("before_display",value);return this; }
public Admin_OpenapifacadeAuditLog withCategory(String value) { put("category",value);return this; }
public Admin_OpenapifacadeAuditLog withDetailAttributes(java.util.Map<String,Object> value) { put("detail_attributes",value);return this; }
public Admin_OpenapifacadeAuditLog withDetailCode(String value) { put("detail_code",value);return this; }
public Admin_OpenapifacadeAuditLog withDetailText(String value) { put("detail_text",value);return this; }
public Admin_OpenapifacadeAuditLog withEventId(String value) { put("event_id",value);return this; }
public Admin_OpenapifacadeAuditLog withHttpMethod(String value) { put("http_method",value);return this; }
public Admin_OpenapifacadeAuditLog withOccurredAt(String value) { put("occurred_at",value);return this; }
public Admin_OpenapifacadeAuditLog withOperationId(String value) { put("operation_id",value);return this; }
public Admin_OpenapifacadeAuditLog withOrgId(String value) { put("org_id",value);return this; }
public Admin_OpenapifacadeAuditLog withPayloadHash(String value) { put("payload_hash",value);return this; }
public Admin_OpenapifacadeAuditLog withReplayOfEventId(String value) { put("replay_of_event_id",value);return this; }
public Admin_OpenapifacadeAuditLog withRequestId(String value) { put("request_id",value);return this; }
public Admin_OpenapifacadeAuditLog withResourceId(String value) { put("resource_id",value);return this; }
public Admin_OpenapifacadeAuditLog withResourceLabel(String value) { put("resource_label",value);return this; }
public Admin_OpenapifacadeAuditLog withResourceType(String value) { put("resource_type",value);return this; }
public Admin_OpenapifacadeAuditLog withResult(String value) { put("result",value);return this; }
public Admin_OpenapifacadeAuditLog withRouteTemplate(String value) { put("route_template",value);return this; }
public Admin_OpenapifacadeAuditLog withSchemaVersion(Long value) { put("schema_version",value);return this; }
public Admin_OpenapifacadeAuditLog withSource(String value) { put("source",value);return this; }
public Admin_OpenapifacadeAuditLog withSourceIp(String value) { put("source_ip",value);return this; }
public Admin_OpenapifacadeAuditLog withSourceService(String value) { put("source_service",value);return this; }
public Admin_OpenapifacadeAuditLog withSuccessCount(Long value) { put("success_count",value);return this; }
public Admin_OpenapifacadeAuditLog withTargetCount(Long value) { put("target_count",value);return this; }
public Admin_OpenapifacadeAuditLog withTraceId(String value) { put("trace_id",value);return this; }
}
public static class Admin_OpenapifacadeAuditSearchResponse extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeAuditSearchResponse withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeAuditSearchResponse withEffectiveFrom(String value) { put("effective_from",value);return this; }
public Admin_OpenapifacadeAuditSearchResponse withEffectiveTo(String value) { put("effective_to",value);return this; }
public Admin_OpenapifacadeAuditSearchResponse withItems(java.util.List<Models.Admin_OpenapifacadeAuditSearchItem> value) { put("items",value);return this; }
public Admin_OpenapifacadeAuditSearchResponse withPage(Long value) { put("page",value);return this; }
public Admin_OpenapifacadeAuditSearchResponse withPageSize(Long value) { put("page_size",value);return this; }
public Admin_OpenapifacadeAuditSearchResponse withTotal(Long value) { put("total",value);return this; }
}
public static class Admin_OpenapifacadeAuditSearchItem extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeAuditSearchItem withActionCode(String value) { put("action_code",value);return this; }
public Admin_OpenapifacadeAuditSearchItem withActorEmailSnapshot(String value) { put("actor_email_snapshot",value);return this; }
public Admin_OpenapifacadeAuditSearchItem withActorNameSnapshot(String value) { put("actor_name_snapshot",value);return this; }
public Admin_OpenapifacadeAuditSearchItem withActorQidSnapshot(String value) { put("actor_qid_snapshot",value);return this; }
public Admin_OpenapifacadeAuditSearchItem withActorUserId(String value) { put("actor_user_id",value);return this; }
public Admin_OpenapifacadeAuditSearchItem withAfterDisplay(String value) { put("after_display",value);return this; }
public Admin_OpenapifacadeAuditSearchItem withBeforeDisplay(String value) { put("before_display",value);return this; }
public Admin_OpenapifacadeAuditSearchItem withCategory(String value) { put("category",value);return this; }
public Admin_OpenapifacadeAuditSearchItem withDetailAttributes(java.util.Map<String,Object> value) { put("detail_attributes",value);return this; }
public Admin_OpenapifacadeAuditSearchItem withDetailCode(String value) { put("detail_code",value);return this; }
public Admin_OpenapifacadeAuditSearchItem withDetailText(String value) { put("detail_text",value);return this; }
public Admin_OpenapifacadeAuditSearchItem withEventId(String value) { put("event_id",value);return this; }
public Admin_OpenapifacadeAuditSearchItem withOccurredAt(String value) { put("occurred_at",value);return this; }
public Admin_OpenapifacadeAuditSearchItem withResourceId(String value) { put("resource_id",value);return this; }
public Admin_OpenapifacadeAuditSearchItem withResourceLabel(String value) { put("resource_label",value);return this; }
public Admin_OpenapifacadeAuditSearchItem withResourceType(String value) { put("resource_type",value);return this; }
public Admin_OpenapifacadeAuditSearchItem withResult(String value) { put("result",value);return this; }
public Admin_OpenapifacadeAuditSearchItem withSource(String value) { put("source",value);return this; }
public Admin_OpenapifacadeAuditSearchItem withSourceIp(String value) { put("source_ip",value);return this; }
public Admin_OpenapifacadeAuditSearchItem withSuccessCount(Long value) { put("success_count",value);return this; }
public Admin_OpenapifacadeAuditSearchItem withTargetCount(Long value) { put("target_count",value);return this; }
public Admin_OpenapifacadeAuditSearchItem withTraceId(String value) { put("trace_id",value);return this; }
}
public static class Admin_OpenapifacadeClientAppVersionList extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeClientAppVersionList withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeClientAppVersionList withItems(java.util.List<Models.Admin_OpenapifacadeClientAppVersion> value) { put("items",value);return this; }
public Admin_OpenapifacadeClientAppVersionList withPage(Long value) { put("page",value);return this; }
public Admin_OpenapifacadeClientAppVersionList withPageSize(Long value) { put("page_size",value);return this; }
public Admin_OpenapifacadeClientAppVersionList withTotal(Long value) { put("total",value);return this; }
}
public static class Admin_OpenapifacadeClientAppVersion extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeClientAppVersion withActiveTaskId(String value) { put("active_task_id",value);return this; }
public Admin_OpenapifacadeClientAppVersion withArch(String value) { put("arch",value);return this; }
public Admin_OpenapifacadeClientAppVersion withCentralMinimumVersion(String value) { put("central_minimum_version",value);return this; }
public Admin_OpenapifacadeClientAppVersion withCreatedAt(String value) { put("created_at",value);return this; }
public Admin_OpenapifacadeClientAppVersion withDownloadPlatforms(java.util.List<String> value) { put("download_platforms",value);return this; }
public Admin_OpenapifacadeClientAppVersion withDownloadVersion(Boolean value) { put("download_version",value);return this; }
public Admin_OpenapifacadeClientAppVersion withEnabled(Boolean value) { put("enabled",value);return this; }
public Admin_OpenapifacadeClientAppVersion withId(String value) { put("id",value);return this; }
public Admin_OpenapifacadeClientAppVersion withIsCentralMinimum(Boolean value) { put("is_central_minimum",value);return this; }
public Admin_OpenapifacadeClientAppVersion withMinimumCompatibleVersion(String value) { put("minimum_compatible_version",value);return this; }
public Admin_OpenapifacadeClientAppVersion withPackages(java.util.List<Models.Admin_OpenapifacadeClientAppPackage> value) { put("packages",value);return this; }
public Admin_OpenapifacadeClientAppVersion withPlatform(String value) { put("platform",value);return this; }
public Admin_OpenapifacadeClientAppVersion withPlatforms(java.util.List<String> value) { put("platforms",value);return this; }
public Admin_OpenapifacadeClientAppVersion withPublishBlockedReason(String value) { put("publish_blocked_reason",value);return this; }
public Admin_OpenapifacadeClientAppVersion withReleaseNote(String value) { put("release_note",value);return this; }
public Admin_OpenapifacadeClientAppVersion withReleaseStatus(String value) { put("release_status",value);return this; }
public Admin_OpenapifacadeClientAppVersion withTitle(String value) { put("title",value);return this; }
public Admin_OpenapifacadeClientAppVersion withUpdatedAt(String value) { put("updated_at",value);return this; }
public Admin_OpenapifacadeClientAppVersion withVersion(String value) { put("version",value);return this; }
}
public static class Admin_OpenapifacadeClientAppPackage extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeClientAppPackage withArch(String value) { put("arch",value);return this; }
public Admin_OpenapifacadeClientAppPackage withChecksumMd5(String value) { put("checksum_md5",value);return this; }
public Admin_OpenapifacadeClientAppPackage withDeltaFromVersion(String value) { put("delta_from_version",value);return this; }
public Admin_OpenapifacadeClientAppPackage withDownloadLink(String value) { put("download_link",value);return this; }
public Admin_OpenapifacadeClientAppPackage withDownloadUrl(String value) { put("download_url",value);return this; }
public Admin_OpenapifacadeClientAppPackage withId(String value) { put("id",value);return this; }
public Admin_OpenapifacadeClientAppPackage withManagedUpload(Boolean value) { put("managed_upload",value);return this; }
public Admin_OpenapifacadeClientAppPackage withPackageKind(String value) { put("package_kind",value);return this; }
public Admin_OpenapifacadeClientAppPackage withPackagePurpose(String value) { put("package_purpose",value);return this; }
public Admin_OpenapifacadeClientAppPackage withPlatform(String value) { put("platform",value);return this; }
public Admin_OpenapifacadeClientAppPackage withSizeBytes(Long value) { put("size_bytes",value);return this; }
}
public static class Admin_OpenapifacadeClientDownloadList extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeClientDownloadList withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeClientDownloadList withItems(java.util.List<Models.Admin_OpenapifacadeClientDownloadVersion> value) { put("items",value);return this; }
}
public static class Admin_OpenapifacadeClientDownloadVersion extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeClientDownloadVersion withPackages(java.util.List<Models.Admin_OpenapifacadeClientDownloadPackage> value) { put("packages",value);return this; }
public Admin_OpenapifacadeClientDownloadVersion withPlatform(String value) { put("platform",value);return this; }
public Admin_OpenapifacadeClientDownloadVersion withReleaseNote(String value) { put("release_note",value);return this; }
public Admin_OpenapifacadeClientDownloadVersion withTitle(String value) { put("title",value);return this; }
public Admin_OpenapifacadeClientDownloadVersion withUpdatedAt(String value) { put("updated_at",value);return this; }
public Admin_OpenapifacadeClientDownloadVersion withVersion(String value) { put("version",value);return this; }
}
public static class Admin_OpenapifacadeClientDownloadPackage extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeClientDownloadPackage withArch(String value) { put("arch",value);return this; }
public Admin_OpenapifacadeClientDownloadPackage withChecksumMd5(String value) { put("checksum_md5",value);return this; }
public Admin_OpenapifacadeClientDownloadPackage withDownloadUrl(String value) { put("download_url",value);return this; }
public Admin_OpenapifacadeClientDownloadPackage withSizeBytes(Long value) { put("size_bytes",value);return this; }
public Admin_OpenapifacadeClientDownloadPackage withVersion(String value) { put("version",value);return this; }
}
public static class Admin_OpenapifacadeFeedbackPage extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeFeedbackPage withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeFeedbackPage withHasMore(Boolean value) { put("has_more",value);return this; }
public Admin_OpenapifacadeFeedbackPage withItems(java.util.List<Models.Admin_OpenapifacadeFeedbackRecord> value) { put("items",value);return this; }
public Admin_OpenapifacadeFeedbackPage withNextCursor(String value) { put("next_cursor",value);return this; }
public Admin_OpenapifacadeFeedbackPage withOfficialReportingEnabled(Boolean value) { put("official_reporting_enabled",value);return this; }
public Admin_OpenapifacadeFeedbackPage withPage(Long value) { put("page",value);return this; }
public Admin_OpenapifacadeFeedbackPage withPageSize(Long value) { put("page_size",value);return this; }
public Admin_OpenapifacadeFeedbackPage withTotal(Long value) { put("total",value);return this; }
}
public static class Admin_OpenapifacadeFeedbackRecord extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeFeedbackRecord withCanReport(Boolean value) { put("can_report",value);return this; }
public Admin_OpenapifacadeFeedbackRecord withCreatedAt(String value) { put("created_at",value);return this; }
public Admin_OpenapifacadeFeedbackRecord withDescription(String value) { put("description",value);return this; }
public Admin_OpenapifacadeFeedbackRecord withDiagnostic(Object value) { put("diagnostic",value);return this; }
public Admin_OpenapifacadeFeedbackRecord withDiagnosticAvailable(Boolean value) { put("diagnostic_available",value);return this; }
public Admin_OpenapifacadeFeedbackRecord withDiagnosticFilename(String value) { put("diagnostic_filename",value);return this; }
public Admin_OpenapifacadeFeedbackRecord withId(String value) { put("id",value);return this; }
public Admin_OpenapifacadeFeedbackRecord withOfficialIssueId(String value) { put("official_issue_id",value);return this; }
public Admin_OpenapifacadeFeedbackRecord withOrgId(String value) { put("org_id",value);return this; }
public Admin_OpenapifacadeFeedbackRecord withReadAt(String value) { put("read_at",value);return this; }
public Admin_OpenapifacadeFeedbackRecord withReadBy(String value) { put("read_by",value);return this; }
public Admin_OpenapifacadeFeedbackRecord withReportId(String value) { put("report_id",value);return this; }
public Admin_OpenapifacadeFeedbackRecord withReportStatus(String value) { put("report_status",value);return this; }
public Admin_OpenapifacadeFeedbackRecord withReportedAt(String value) { put("reported_at",value);return this; }
public Admin_OpenapifacadeFeedbackRecord withReportingAutomatic(Boolean value) { put("reporting_automatic",value);return this; }
public Admin_OpenapifacadeFeedbackRecord withScreenshots(java.util.List<Models.Admin_OpenapifacadeFeedbackAttachment> value) { put("screenshots",value);return this; }
public Admin_OpenapifacadeFeedbackRecord withStatus(String value) { put("status",value);return this; }
public Admin_OpenapifacadeFeedbackRecord withUpdatedAt(String value) { put("updated_at",value);return this; }
public Admin_OpenapifacadeFeedbackRecord withUpdatedBy(String value) { put("updated_by",value);return this; }
public Admin_OpenapifacadeFeedbackRecord withUpdatedByEmail(String value) { put("updated_by_email",value);return this; }
public Admin_OpenapifacadeFeedbackRecord withUpdatedByName(String value) { put("updated_by_name",value);return this; }
public Admin_OpenapifacadeFeedbackRecord withUserEmail(String value) { put("user_email",value);return this; }
public Admin_OpenapifacadeFeedbackRecord withUserId(String value) { put("user_id",value);return this; }
public Admin_OpenapifacadeFeedbackRecord withUserName(String value) { put("user_name",value);return this; }
}
public static class Admin_OpenapifacadeFeedbackAttachment extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeFeedbackAttachment withDownloadUrl(String value) { put("download_url",value);return this; }
public Admin_OpenapifacadeFeedbackAttachment withExpiresAt(String value) { put("expires_at",value);return this; }
public Admin_OpenapifacadeFeedbackAttachment withName(String value) { put("name",value);return this; }
public Admin_OpenapifacadeFeedbackAttachment withUrl(String value) { put("url",value);return this; }
}
public static class Admin_OpenapifacadeFeedbackReadReceipt extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeFeedbackReadReceipt withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeFeedbackReadReceipt withId(String value) { put("id",value);return this; }
public Admin_OpenapifacadeFeedbackReadReceipt withReadAt(String value) { put("read_at",value);return this; }
public Admin_OpenapifacadeFeedbackReadReceipt withReadBy(String value) { put("read_by",value);return this; }
public Admin_OpenapifacadeFeedbackReadReceipt withStatus(String value) { put("status",value);return this; }
}
public static class Admin_OpenapifacadeConnectorAccessPolicy extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeConnectorAccessPolicy withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeConnectorAccessPolicy withMode(String value) { put("mode",value);return this; }
public Admin_OpenapifacadeConnectorAccessPolicy withRevision(Long value) { put("revision",value);return this; }
public Admin_OpenapifacadeConnectorAccessPolicy withRules(java.util.List<Models.Admin_OpenapifacadeConnectorAccessPolicyRule> value) { put("rules",value);return this; }
public Admin_OpenapifacadeConnectorAccessPolicy withUpdatedAt(String value) { put("updated_at",value);return this; }
}
public static class Admin_OpenapifacadeConnectorAccessPolicyRule extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeConnectorAccessPolicyRule withEnabled(Boolean value) { put("enabled",value);return this; }
public Admin_OpenapifacadeConnectorAccessPolicyRule withExpression(String value) { put("expression",value);return this; }
public Admin_OpenapifacadeConnectorAccessPolicyRule withMatchObject(String value) { put("match_object",value);return this; }
public Admin_OpenapifacadeConnectorAccessPolicyRule withRuleId(String value) { put("rule_id",value);return this; }
}
public static class Admin_OpenapifacadeConnectorAccessPolicyUpdate extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeConnectorAccessPolicyUpdate withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeConnectorAccessPolicyUpdate withExpectedRevision(Long value) { put("expected_revision",value);return this; }
public Admin_OpenapifacadeConnectorAccessPolicyUpdate withMode(String value) { put("mode",value);return this; }
public Admin_OpenapifacadeConnectorAccessPolicyUpdate withRules(java.util.List<Models.Admin_OpenapifacadeConnectorAccessPolicyRuleWrite> value) { put("rules",value);return this; }
}
public static class Admin_OpenapifacadeConnectorAccessPolicyRuleWrite extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeConnectorAccessPolicyRuleWrite withEnabled(Boolean value) { put("enabled",value);return this; }
public Admin_OpenapifacadeConnectorAccessPolicyRuleWrite withExpression(String value) { put("expression",value);return this; }
public Admin_OpenapifacadeConnectorAccessPolicyRuleWrite withMatchObject(String value) { put("match_object",value);return this; }
public Admin_OpenapifacadeConnectorAccessPolicyRuleWrite withRuleId(String value) { put("rule_id",value);return this; }
}
public static class Admin_OpenapifacadeCategoryList extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeCategoryList withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeCategoryList withItems(java.util.List<Models.Admin_OpenapifacadeCategoryResponse> value) { put("items",value);return this; }
public Admin_OpenapifacadeCategoryList withPage(Long value) { put("page",value);return this; }
public Admin_OpenapifacadeCategoryList withPageSize(Long value) { put("page_size",value);return this; }
public Admin_OpenapifacadeCategoryList withTotal(Long value) { put("total",value);return this; }
}
public static class Admin_OpenapifacadeCategoryResponse extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeCategoryResponse withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeCategoryResponse withCategoryId(String value) { put("category_id",value);return this; }
public Admin_OpenapifacadeCategoryResponse withCreatedAt(String value) { put("created_at",value);return this; }
public Admin_OpenapifacadeCategoryResponse withDisplayNameI18n(java.util.Map<String,Object> value) { put("display_name_i18n",value);return this; }
public Admin_OpenapifacadeCategoryResponse withItemCount(Long value) { put("item_count",value);return this; }
public Admin_OpenapifacadeCategoryResponse withName(String value) { put("name",value);return this; }
public Admin_OpenapifacadeCategoryResponse withOrder(Long value) { put("order",value);return this; }
public Admin_OpenapifacadeCategoryResponse withParentId(String value) { put("parent_id",value);return this; }
public Admin_OpenapifacadeCategoryResponse withResourceScope(String value) { put("resource_scope",value);return this; }
public Admin_OpenapifacadeCategoryResponse withResourceType(String value) { put("resource_type",value);return this; }
public Admin_OpenapifacadeCategoryResponse withRevision(Long value) { put("revision",value);return this; }
public Admin_OpenapifacadeCategoryResponse withUpdatedAt(String value) { put("updated_at",value);return this; }
}
public static class Admin_OpenapifacadeCategoryCreate extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeCategoryCreate withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeCategoryCreate withName(String value) { put("name",value);return this; }
public Admin_OpenapifacadeCategoryCreate withOrder(Long value) { put("order",value);return this; }
}
public static class Admin_OpenapifacadeCategoryUpdate extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeCategoryUpdate withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeCategoryUpdate withExpectedRevision(Long value) { put("expected_revision",value);return this; }
public Admin_OpenapifacadeCategoryUpdate withName(String value) { put("name",value);return this; }
public Admin_OpenapifacadeCategoryUpdate withOrder(Long value) { put("order",value);return this; }
}
public static class Admin_OpenapifacadePolicyGroupList extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadePolicyGroupList withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadePolicyGroupList withItems(java.util.List<Models.Admin_OpenapifacadePolicyGroup> value) { put("items",value);return this; }
public Admin_OpenapifacadePolicyGroupList withPage(Long value) { put("page",value);return this; }
public Admin_OpenapifacadePolicyGroupList withPageSize(Long value) { put("page_size",value);return this; }
public Admin_OpenapifacadePolicyGroupList withTotalItems(Long value) { put("total_items",value);return this; }
public Admin_OpenapifacadePolicyGroupList withTotalPages(Long value) { put("total_pages",value);return this; }
}
public static class Admin_OpenapifacadePolicyGroup extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadePolicyGroup withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadePolicyGroup withCreatedAt(String value) { put("created_at",value);return this; }
public Admin_OpenapifacadePolicyGroup withCreatedByName(String value) { put("created_by_name",value);return this; }
public Admin_OpenapifacadePolicyGroup withDefault(Boolean value) { put("default",value);return this; }
public Admin_OpenapifacadePolicyGroup withDescription(String value) { put("description",value);return this; }
public Admin_OpenapifacadePolicyGroup withDisplayOrder(Long value) { put("display_order",value);return this; }
public Admin_OpenapifacadePolicyGroup withId(String value) { put("id",value);return this; }
public Admin_OpenapifacadePolicyGroup withMode(String value) { put("mode",value);return this; }
public Admin_OpenapifacadePolicyGroup withModelTargets(Models.Admin_OpenapifacadeModelTargets value) { put("model_targets",value);return this; }
public Admin_OpenapifacadePolicyGroup withModifiedByName(String value) { put("modified_by_name",value);return this; }
public Admin_OpenapifacadePolicyGroup withName(String value) { put("name",value);return this; }
public Admin_OpenapifacadePolicyGroup withOrgId(String value) { put("org_id",value);return this; }
public Admin_OpenapifacadePolicyGroup withPolicyType(String value) { put("policy_type",value);return this; }
public Admin_OpenapifacadePolicyGroup withResourceCount(Long value) { put("resource_count",value);return this; }
public Admin_OpenapifacadePolicyGroup withResourceIds(java.util.List<String> value) { put("resource_ids",value);return this; }
public Admin_OpenapifacadePolicyGroup withResourceScope(String value) { put("resource_scope",value);return this; }
public Admin_OpenapifacadePolicyGroup withStatus(String value) { put("status",value);return this; }
public Admin_OpenapifacadePolicyGroup withSubjectCount(Long value) { put("subject_count",value);return this; }
public Admin_OpenapifacadePolicyGroup withSubjectCounts(Models.Admin_OpenapifacadePolicySubjectCounts value) { put("subject_counts",value);return this; }
public Admin_OpenapifacadePolicyGroup withSubjectScope(String value) { put("subject_scope",value);return this; }
public Admin_OpenapifacadePolicyGroup withSubjects(java.util.List<Models.Admin_OpenapifacadePolicySubject> value) { put("subjects",value);return this; }
public Admin_OpenapifacadePolicyGroup withSurfaces(java.util.List<String> value) { put("surfaces",value);return this; }
public Admin_OpenapifacadePolicyGroup withUpdatedAt(String value) { put("updated_at",value);return this; }
public Admin_OpenapifacadePolicyGroup withValidFrom(String value) { put("valid_from",value);return this; }
public Admin_OpenapifacadePolicyGroup withValidTo(String value) { put("valid_to",value);return this; }
}
public static class Admin_OpenapifacadeModelTargets extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeModelTargets withByModel(java.util.Map<String,Object> value) { put("by_model",value);return this; }
public Admin_OpenapifacadeModelTargets withCustom(java.util.List<String> value) { put("custom",value);return this; }
public Admin_OpenapifacadeModelTargets withOfficial(java.util.List<String> value) { put("official",value);return this; }
}
public static class Admin_OpenapifacadePolicySubjectCounts extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadePolicySubjectCounts withOrgUnits(Long value) { put("org_units",value);return this; }
public Admin_OpenapifacadePolicySubjectCounts withUserGroups(Long value) { put("user_groups",value);return this; }
public Admin_OpenapifacadePolicySubjectCounts withUsers(Long value) { put("users",value);return this; }
}
public static class Admin_OpenapifacadePolicySubject extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadePolicySubject withIncludeDescendants(Boolean value) { put("include_descendants",value);return this; }
public Admin_OpenapifacadePolicySubject withSubjectId(String value) { put("subject_id",value);return this; }
public Admin_OpenapifacadePolicySubject withSubjectType(String value) { put("subject_type",value);return this; }
}
public static class Admin_OpenapifacadePolicyWrite extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadePolicyWrite withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadePolicyWrite withDescription(String value) { put("description",value);return this; }
public Admin_OpenapifacadePolicyWrite withDisplayOrder(Long value) { put("display_order",value);return this; }
public Admin_OpenapifacadePolicyWrite withMode(String value) { put("mode",value);return this; }
public Admin_OpenapifacadePolicyWrite withModelTargets(Models.Admin_OpenapifacadeModelTargets value) { put("model_targets",value);return this; }
public Admin_OpenapifacadePolicyWrite withName(String value) { put("name",value);return this; }
public Admin_OpenapifacadePolicyWrite withResourceIds(java.util.List<String> value) { put("resource_ids",value);return this; }
public Admin_OpenapifacadePolicyWrite withResourceScope(String value) { put("resource_scope",value);return this; }
public Admin_OpenapifacadePolicyWrite withStatus(String value) { put("status",value);return this; }
public Admin_OpenapifacadePolicyWrite withSubjectScope(String value) { put("subject_scope",value);return this; }
public Admin_OpenapifacadePolicyWrite withSubjects(java.util.List<Models.Admin_OpenapifacadePolicySubject> value) { put("subjects",value);return this; }
public Admin_OpenapifacadePolicyWrite withSurfaces(java.util.List<String> value) { put("surfaces",value);return this; }
public Admin_OpenapifacadePolicyWrite withValidFrom(String value) { put("valid_from",value);return this; }
public Admin_OpenapifacadePolicyWrite withValidTo(String value) { put("valid_to",value);return this; }
}
public static class Admin_OpenapifacadeConnectorList extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeConnectorList withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeConnectorList withItems(java.util.List<Models.Admin_OpenapifacadeConnector> value) { put("items",value);return this; }
public Admin_OpenapifacadeConnectorList withNextCursor(String value) { put("next_cursor",value);return this; }
public Admin_OpenapifacadeConnectorList withPage(Long value) { put("page",value);return this; }
public Admin_OpenapifacadeConnectorList withPageSize(Long value) { put("page_size",value);return this; }
public Admin_OpenapifacadeConnectorList withTotalPages(Long value) { put("total_pages",value);return this; }
public Admin_OpenapifacadeConnectorList withTotalRows(Long value) { put("total_rows",value);return this; }
}
public static class Admin_OpenapifacadeConnector extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeConnector withApiKey(Models.Admin_OpenapifacadeConnectorAPIKeyConfig value) { put("api_key",value);return this; }
public Admin_OpenapifacadeConnector withAuthType(String value) { put("auth_type",value);return this; }
public Admin_OpenapifacadeConnector withClients(java.util.List<String> value) { put("clients",value);return this; }
public Admin_OpenapifacadeConnector withCommand(String value) { put("command",value);return this; }
public Admin_OpenapifacadeConnector withCreatedAt(String value) { put("created_at",value);return this; }
public Admin_OpenapifacadeConnector withCreatedBy(String value) { put("created_by",value);return this; }
public Admin_OpenapifacadeConnector withCreatedByEmail(String value) { put("created_by_email",value);return this; }
public Admin_OpenapifacadeConnector withCreatedByName(String value) { put("created_by_name",value);return this; }
public Admin_OpenapifacadeConnector withDescription(String value) { put("description",value);return this; }
public Admin_OpenapifacadeConnector withDescriptionCn(String value) { put("description_cn",value);return this; }
public Admin_OpenapifacadeConnector withDisplayName(String value) { put("display_name",value);return this; }
public Admin_OpenapifacadeConnector withDisplayNameCn(String value) { put("display_name_cn",value);return this; }
public Admin_OpenapifacadeConnector withIconUrl(String value) { put("icon_url",value);return this; }
public Admin_OpenapifacadeConnector withId(String value) { put("id",value);return this; }
public Admin_OpenapifacadeConnector withOauthClientRegistration(String value) { put("oauth_client_registration",value);return this; }
public Admin_OpenapifacadeConnector withOauthScopes(String value) { put("oauth_scopes",value);return this; }
public Admin_OpenapifacadeConnector withOrigin(String value) { put("origin",value);return this; }
public Admin_OpenapifacadeConnector withRevision(Long value) { put("revision",value);return this; }
public Admin_OpenapifacadeConnector withServerKey(String value) { put("server_key",value);return this; }
public Admin_OpenapifacadeConnector withSourceType(String value) { put("source_type",value);return this; }
public Admin_OpenapifacadeConnector withStatus(String value) { put("status",value);return this; }
public Admin_OpenapifacadeConnector withTransport(String value) { put("transport",value);return this; }
public Admin_OpenapifacadeConnector withUpdatedAt(String value) { put("updated_at",value);return this; }
public Admin_OpenapifacadeConnector withUpdatedBy(String value) { put("updated_by",value);return this; }
public Admin_OpenapifacadeConnector withUpdatedByEmail(String value) { put("updated_by_email",value);return this; }
public Admin_OpenapifacadeConnector withUpdatedByName(String value) { put("updated_by_name",value);return this; }
public Admin_OpenapifacadeConnector withUrl(String value) { put("url",value);return this; }
public Admin_OpenapifacadeConnector withVersion(String value) { put("version",value);return this; }
}
public static class Admin_OpenapifacadeConnectorAPIKeyConfig extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeConnectorAPIKeyConfig withHeaderName(String value) { put("header_name",value);return this; }
public Admin_OpenapifacadeConnectorAPIKeyConfig withValuePrefix(String value) { put("value_prefix",value);return this; }
}
public static class Admin_OpenapifacadeConnectorCreate extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeConnectorCreate withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeConnectorCreate withApiKey(Models.Admin_OpenapifacadeConnectorAPIKeyConfig value) { put("api_key",value);return this; }
public Admin_OpenapifacadeConnectorCreate withAuthType(String value) { put("auth_type",value);return this; }
public Admin_OpenapifacadeConnectorCreate withCategoryId(String value) { put("category_id",value);return this; }
public Admin_OpenapifacadeConnectorCreate withClients(java.util.List<String> value) { put("clients",value);return this; }
public Admin_OpenapifacadeConnectorCreate withCommand(String value) { put("command",value);return this; }
public Admin_OpenapifacadeConnectorCreate withDescription(String value) { put("description",value);return this; }
public Admin_OpenapifacadeConnectorCreate withDescriptionCn(String value) { put("description_cn",value);return this; }
public Admin_OpenapifacadeConnectorCreate withDisplayName(String value) { put("display_name",value);return this; }
public Admin_OpenapifacadeConnectorCreate withDisplayNameCn(String value) { put("display_name_cn",value);return this; }
public Admin_OpenapifacadeConnectorCreate withIconUploadId(String value) { put("icon_upload_id",value);return this; }
public Admin_OpenapifacadeConnectorCreate withIconUrl(String value) { put("icon_url",value);return this; }
public Admin_OpenapifacadeConnectorCreate withOauthClientRegistration(String value) { put("oauth_client_registration",value);return this; }
public Admin_OpenapifacadeConnectorCreate withOauthScopes(String value) { put("oauth_scopes",value);return this; }
public Admin_OpenapifacadeConnectorCreate withServerKey(String value) { put("server_key",value);return this; }
public Admin_OpenapifacadeConnectorCreate withTransport(String value) { put("transport",value);return this; }
public Admin_OpenapifacadeConnectorCreate withUrl(String value) { put("url",value);return this; }
}
public static class Admin_OpenapifacadeConnectorResponse extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeConnectorResponse withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeConnectorResponse withApiKey(Models.Admin_OpenapifacadeConnectorAPIKeyConfig value) { put("api_key",value);return this; }
public Admin_OpenapifacadeConnectorResponse withAuthType(String value) { put("auth_type",value);return this; }
public Admin_OpenapifacadeConnectorResponse withClients(java.util.List<String> value) { put("clients",value);return this; }
public Admin_OpenapifacadeConnectorResponse withCommand(String value) { put("command",value);return this; }
public Admin_OpenapifacadeConnectorResponse withCreatedAt(String value) { put("created_at",value);return this; }
public Admin_OpenapifacadeConnectorResponse withDescription(String value) { put("description",value);return this; }
public Admin_OpenapifacadeConnectorResponse withDescriptionCn(String value) { put("description_cn",value);return this; }
public Admin_OpenapifacadeConnectorResponse withDisplayName(String value) { put("display_name",value);return this; }
public Admin_OpenapifacadeConnectorResponse withDisplayNameCn(String value) { put("display_name_cn",value);return this; }
public Admin_OpenapifacadeConnectorResponse withIconUrl(String value) { put("icon_url",value);return this; }
public Admin_OpenapifacadeConnectorResponse withId(String value) { put("id",value);return this; }
public Admin_OpenapifacadeConnectorResponse withOauthClientRegistration(String value) { put("oauth_client_registration",value);return this; }
public Admin_OpenapifacadeConnectorResponse withOauthScopes(String value) { put("oauth_scopes",value);return this; }
public Admin_OpenapifacadeConnectorResponse withOrigin(String value) { put("origin",value);return this; }
public Admin_OpenapifacadeConnectorResponse withRevision(Long value) { put("revision",value);return this; }
public Admin_OpenapifacadeConnectorResponse withServerKey(String value) { put("server_key",value);return this; }
public Admin_OpenapifacadeConnectorResponse withSourceType(String value) { put("source_type",value);return this; }
public Admin_OpenapifacadeConnectorResponse withStatus(String value) { put("status",value);return this; }
public Admin_OpenapifacadeConnectorResponse withTransport(String value) { put("transport",value);return this; }
public Admin_OpenapifacadeConnectorResponse withUpdatedAt(String value) { put("updated_at",value);return this; }
public Admin_OpenapifacadeConnectorResponse withUrl(String value) { put("url",value);return this; }
public Admin_OpenapifacadeConnectorResponse withVersion(String value) { put("version",value);return this; }
}
public static class Admin_OpenapifacadeConnectorUpdate extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeConnectorUpdate withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeConnectorUpdate withCategoryId(String value) { put("category_id",value);return this; }
public Admin_OpenapifacadeConnectorUpdate withClearCategory(Boolean value) { put("clear_category",value);return this; }
public Admin_OpenapifacadeConnectorUpdate withClients(java.util.List<String> value) { put("clients",value);return this; }
public Admin_OpenapifacadeConnectorUpdate withDescription(String value) { put("description",value);return this; }
public Admin_OpenapifacadeConnectorUpdate withDescriptionCn(String value) { put("description_cn",value);return this; }
public Admin_OpenapifacadeConnectorUpdate withDisplayName(String value) { put("display_name",value);return this; }
public Admin_OpenapifacadeConnectorUpdate withDisplayNameCn(String value) { put("display_name_cn",value);return this; }
public Admin_OpenapifacadeConnectorUpdate withExpectedMarketItemRevision(Long value) { put("expected_market_item_revision",value);return this; }
public Admin_OpenapifacadeConnectorUpdate withExpectedRevision(Long value) { put("expected_revision",value);return this; }
public Admin_OpenapifacadeConnectorUpdate withIconUploadId(String value) { put("icon_upload_id",value);return this; }
public Admin_OpenapifacadeConnectorUpdate withIconUrl(String value) { put("icon_url",value);return this; }
public Admin_OpenapifacadeConnectorUpdate withStatus(String value) { put("status",value);return this; }
}
public static class Admin_OpenapifacadeDepartmentList extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeDepartmentList withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeDepartmentList withItems(java.util.List<Models.Admin_OpenapifacadeDepartment> value) { put("items",value);return this; }
public Admin_OpenapifacadeDepartmentList withPage(Long value) { put("page",value);return this; }
public Admin_OpenapifacadeDepartmentList withPageSize(Long value) { put("page_size",value);return this; }
public Admin_OpenapifacadeDepartmentList withTotal(Long value) { put("total",value);return this; }
}
public static class Admin_OpenapifacadeDepartment extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeDepartment withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeDepartment withDepartmentId(String value) { put("department_id",value);return this; }
public Admin_OpenapifacadeDepartment withExternalId(String value) { put("external_id",value);return this; }
public Admin_OpenapifacadeDepartment withName(String value) { put("name",value);return this; }
public Admin_OpenapifacadeDepartment withOrder(Long value) { put("order",value);return this; }
public Admin_OpenapifacadeDepartment withParentId(String value) { put("parent_id",value);return this; }
}
public static class Admin_OpenapifacadeDepartmentCreate extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeDepartmentCreate withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeDepartmentCreate withExternalId(String value) { put("external_id",value);return this; }
public Admin_OpenapifacadeDepartmentCreate withName(String value) { put("name",value);return this; }
public Admin_OpenapifacadeDepartmentCreate withParentId(String value) { put("parent_id",value);return this; }
}
public static class Admin_OpenapifacadeDepartmentPatch extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeDepartmentPatch withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeDepartmentPatch withExternalId(String value) { put("external_id",value);return this; }
public Admin_OpenapifacadeDepartmentPatch withName(String value) { put("name",value);return this; }
public Admin_OpenapifacadeDepartmentPatch withParentId(String value) { put("parent_id",value);return this; }
}
public static class Admin_OpenapifacadeDirectorySyncRunCreate extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeDirectorySyncRunCreate withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeDirectorySyncRunCreate withSourceId(String value) { put("source_id",value);return this; }
}
public static class Admin_OpenapifacadeDirectorySyncRunResponse extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeDirectorySyncRunResponse withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeDirectorySyncRunResponse withProvenance(Models.Admin_OpenapifacadeDirectoryRunProvenance value) { put("provenance",value);return this; }
public Admin_OpenapifacadeDirectorySyncRunResponse withRun(Models.Admin_OpenapifacadeDirectorySyncRun value) { put("run",value);return this; }
}
public static class Admin_OpenapifacadeDirectoryRunProvenance extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeDirectoryRunProvenance withConfigRevision(Long value) { put("config_revision",value);return this; }
public Admin_OpenapifacadeDirectoryRunProvenance withConnectionIdentifier(Models.Admin_OpenapifacadeDirectoryRunConnectionIdentifier value) { put("connection_identifier",value);return this; }
public Admin_OpenapifacadeDirectoryRunProvenance withDepartmentIdMapping(String value) { put("department_id_mapping",value);return this; }
public Admin_OpenapifacadeDirectoryRunProvenance withUserIdMapping(String value) { put("user_id_mapping",value);return this; }
}
public static class Admin_OpenapifacadeDirectoryRunConnectionIdentifier extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeDirectoryRunConnectionIdentifier withAgentId(String value) { put("agent_id",value);return this; }
public Admin_OpenapifacadeDirectoryRunConnectionIdentifier withApiBaseUrl(String value) { put("api_base_url",value);return this; }
public Admin_OpenapifacadeDirectoryRunConnectionIdentifier withAppId(String value) { put("app_id",value);return this; }
public Admin_OpenapifacadeDirectoryRunConnectionIdentifier withBaseDn(String value) { put("base_dn",value);return this; }
public Admin_OpenapifacadeDirectoryRunConnectionIdentifier withBindDn(String value) { put("bind_dn",value);return this; }
public Admin_OpenapifacadeDirectoryRunConnectionIdentifier withClientId(String value) { put("client_id",value);return this; }
public Admin_OpenapifacadeDirectoryRunConnectionIdentifier withCorpId(String value) { put("corp_id",value);return this; }
public Admin_OpenapifacadeDirectoryRunConnectionIdentifier withTenantId(String value) { put("tenant_id",value);return this; }
public Admin_OpenapifacadeDirectoryRunConnectionIdentifier withUrl(String value) { put("url",value);return this; }
}
public static class Admin_OpenapifacadeDirectorySyncRun extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeDirectorySyncRun withCreatedAt(String value) { put("created_at",value);return this; }
public Admin_OpenapifacadeDirectorySyncRun withErrorCode(String value) { put("error_code",value);return this; }
public Admin_OpenapifacadeDirectorySyncRun withErrorSummary(String value) { put("error_summary",value);return this; }
public Admin_OpenapifacadeDirectorySyncRun withFinishedAt(String value) { put("finished_at",value);return this; }
public Admin_OpenapifacadeDirectorySyncRun withId(String value) { put("id",value);return this; }
public Admin_OpenapifacadeDirectorySyncRun withRequestedByEmail(String value) { put("requested_by_email",value);return this; }
public Admin_OpenapifacadeDirectorySyncRun withRequestedByName(String value) { put("requested_by_name",value);return this; }
public Admin_OpenapifacadeDirectorySyncRun withResourceType(String value) { put("resource_type",value);return this; }
public Admin_OpenapifacadeDirectorySyncRun withResult(String value) { put("result",value);return this; }
public Admin_OpenapifacadeDirectorySyncRun withSourceId(String value) { put("source_id",value);return this; }
public Admin_OpenapifacadeDirectorySyncRun withSourceName(String value) { put("source_name",value);return this; }
public Admin_OpenapifacadeDirectorySyncRun withSourceType(String value) { put("source_type",value);return this; }
public Admin_OpenapifacadeDirectorySyncRun withStartedAt(String value) { put("started_at",value);return this; }
public Admin_OpenapifacadeDirectorySyncRun withStats(Models.Admin_OpenapifacadeDirectorySyncRunStats value) { put("stats",value);return this; }
public Admin_OpenapifacadeDirectorySyncRun withStatus(String value) { put("status",value);return this; }
public Admin_OpenapifacadeDirectorySyncRun withTriggerType(String value) { put("trigger_type",value);return this; }
}
public static class Admin_OpenapifacadeDirectorySyncRunStats extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeDirectorySyncRunStats withDepartments(Models.Admin_OpenapifacadeDirectorySyncChangeCounts value) { put("departments",value);return this; }
public Admin_OpenapifacadeDirectorySyncRunStats withFailed(Long value) { put("failed",value);return this; }
public Admin_OpenapifacadeDirectorySyncRunStats withProcessed(Long value) { put("processed",value);return this; }
public Admin_OpenapifacadeDirectorySyncRunStats withRelationships(Models.Admin_OpenapifacadeDirectorySyncRelationshipCounts value) { put("relationships",value);return this; }
public Admin_OpenapifacadeDirectorySyncRunStats withSeats(Models.Admin_OpenapifacadeDirectorySyncSeatCounts value) { put("seats",value);return this; }
public Admin_OpenapifacadeDirectorySyncRunStats withSucceeded(Long value) { put("succeeded",value);return this; }
public Admin_OpenapifacadeDirectorySyncRunStats withUsers(Models.Admin_OpenapifacadeDirectorySyncChangeCounts value) { put("users",value);return this; }
}
public static class Admin_OpenapifacadeDirectorySyncChangeCounts extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeDirectorySyncChangeCounts withCreated(Long value) { put("created",value);return this; }
public Admin_OpenapifacadeDirectorySyncChangeCounts withDeactivated(Long value) { put("deactivated",value);return this; }
public Admin_OpenapifacadeDirectorySyncChangeCounts withDeleted(Long value) { put("deleted",value);return this; }
public Admin_OpenapifacadeDirectorySyncChangeCounts withUpdated(Long value) { put("updated",value);return this; }
}
public static class Admin_OpenapifacadeDirectorySyncRelationshipCounts extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeDirectorySyncRelationshipCounts withAdded(Long value) { put("added",value);return this; }
public Admin_OpenapifacadeDirectorySyncRelationshipCounts withRemoved(Long value) { put("removed",value);return this; }
public Admin_OpenapifacadeDirectorySyncRelationshipCounts withReturnedToRoot(Long value) { put("returned_to_root",value);return this; }
}
public static class Admin_OpenapifacadeDirectorySyncSeatCounts extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeDirectorySyncSeatCounts withGranted(Long value) { put("granted",value);return this; }
public Admin_OpenapifacadeDirectorySyncSeatCounts withReclaimed(Long value) { put("reclaimed",value);return this; }
}
public static class Admin_OpenapifacadeDirectorySourceList extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeDirectorySourceList withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeDirectorySourceList withSources(java.util.List<Models.Admin_OpenapifacadeDirectorySource> value) { put("sources",value);return this; }
}
public static class Admin_OpenapifacadeDirectorySource extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeDirectorySource withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeDirectorySource withConfigRevision(Long value) { put("config_revision",value);return this; }
public Admin_OpenapifacadeDirectorySource withConnectionStatus(String value) { put("connection_status",value);return this; }
public Admin_OpenapifacadeDirectorySource withCreatedAt(String value) { put("created_at",value);return this; }
public Admin_OpenapifacadeDirectorySource withCreatedByEmail(String value) { put("created_by_email",value);return this; }
public Admin_OpenapifacadeDirectorySource withCreatedByName(String value) { put("created_by_name",value);return this; }
public Admin_OpenapifacadeDirectorySource withCredentialConfigured(Boolean value) { put("credential_configured",value);return this; }
public Admin_OpenapifacadeDirectorySource withDefaultSeat(Boolean value) { put("default_seat",value);return this; }
public Admin_OpenapifacadeDirectorySource withDeletionAlertEmail(String value) { put("deletion_alert_email",value);return this; }
public Admin_OpenapifacadeDirectorySource withDeletionAlertEnabled(Boolean value) { put("deletion_alert_enabled",value);return this; }
public Admin_OpenapifacadeDirectorySource withDeletionAlertThreshold(Long value) { put("deletion_alert_threshold",value);return this; }
public Admin_OpenapifacadeDirectorySource withDeletionPolicy(String value) { put("deletion_policy",value);return this; }
public Admin_OpenapifacadeDirectorySource withExternalIdField(String value) { put("external_id_field",value);return this; }
public Admin_OpenapifacadeDirectorySource withExternalIdFieldLocked(Boolean value) { put("external_id_field_locked",value);return this; }
public Admin_OpenapifacadeDirectorySource withId(String value) { put("id",value);return this; }
public Admin_OpenapifacadeDirectorySource withLastActivityAt(String value) { put("last_activity_at",value);return this; }
public Admin_OpenapifacadeDirectorySource withLastConnectedAt(String value) { put("last_connected_at",value);return this; }
public Admin_OpenapifacadeDirectorySource withLastConnectionErrorCode(String value) { put("last_connection_error_code",value);return this; }
public Admin_OpenapifacadeDirectorySource withModifiedAt(String value) { put("modified_at",value);return this; }
public Admin_OpenapifacadeDirectorySource withName(String value) { put("name",value);return this; }
public Admin_OpenapifacadeDirectorySource withNextRunAt(String value) { put("next_run_at",value);return this; }
public Admin_OpenapifacadeDirectorySource withSchedule(String value) { put("schedule",value);return this; }
public Admin_OpenapifacadeDirectorySource withScheduleAnchorAt(String value) { put("schedule_anchor_at",value);return this; }
public Admin_OpenapifacadeDirectorySource withSettings(Models.Admin_OpenapifacadeDirectorySourceSettings value) { put("settings",value);return this; }
public Admin_OpenapifacadeDirectorySource withSourceType(String value) { put("source_type",value);return this; }
public Admin_OpenapifacadeDirectorySource withStatus(String value) { put("status",value);return this; }
public Admin_OpenapifacadeDirectorySource withUpdatedByEmail(String value) { put("updated_by_email",value);return this; }
public Admin_OpenapifacadeDirectorySource withUpdatedByName(String value) { put("updated_by_name",value);return this; }
}
public static class Admin_OpenapifacadeDirectorySourceSettings extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeDirectorySourceSettings withConnection(Models.Admin_OpenapifacadeDirectorySourceConnection value) { put("connection",value);return this; }
public Admin_OpenapifacadeDirectorySourceSettings withDepartmentMapping(Models.Admin_OpenapifacadeDirectorySourceDepartmentMapping value) { put("department_mapping",value);return this; }
public Admin_OpenapifacadeDirectorySourceSettings withMapping(Models.Admin_OpenapifacadeDirectorySourceFieldMapping value) { put("mapping",value);return this; }
public Admin_OpenapifacadeDirectorySourceSettings withScope(Models.Admin_OpenapifacadeDirectorySourceScope value) { put("scope",value);return this; }
public Admin_OpenapifacadeDirectorySourceSettings withWecom(Models.Admin_OpenapifacadeDirectoryWeComSettings value) { put("wecom",value);return this; }
}
public static class Admin_OpenapifacadeDirectorySourceConnection extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeDirectorySourceConnection withClientName(String value) { put("client_name",value);return this; }
public Admin_OpenapifacadeDirectorySourceConnection withTlsEnabled(Boolean value) { put("tls_enabled",value);return this; }
public Admin_OpenapifacadeDirectorySourceConnection withUrl(String value) { put("url",value);return this; }
}
public static class Admin_OpenapifacadeDirectorySourceDepartmentMapping extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeDirectorySourceDepartmentMapping withExternalId(String value) { put("external_id",value);return this; }
public Admin_OpenapifacadeDirectorySourceDepartmentMapping withName(String value) { put("name",value);return this; }
public Admin_OpenapifacadeDirectorySourceDepartmentMapping withOrder(String value) { put("order",value);return this; }
public Admin_OpenapifacadeDirectorySourceDepartmentMapping withParentExternalId(String value) { put("parent_external_id",value);return this; }
public Admin_OpenapifacadeDirectorySourceDepartmentMapping withStatus(String value) { put("status",value);return this; }
}
public static class Admin_OpenapifacadeDirectorySourceFieldMapping extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeDirectorySourceFieldMapping withAccount(String value) { put("account",value);return this; }
public Admin_OpenapifacadeDirectorySourceFieldMapping withDepartmentExternalId(String value) { put("department_external_id",value);return this; }
public Admin_OpenapifacadeDirectorySourceFieldMapping withEmail(String value) { put("email",value);return this; }
public Admin_OpenapifacadeDirectorySourceFieldMapping withEmployeeNo(String value) { put("employee_no",value);return this; }
public Admin_OpenapifacadeDirectorySourceFieldMapping withExternalId(String value) { put("external_id",value);return this; }
public Admin_OpenapifacadeDirectorySourceFieldMapping withName(String value) { put("name",value);return this; }
public Admin_OpenapifacadeDirectorySourceFieldMapping withNickName(String value) { put("nick_name",value);return this; }
public Admin_OpenapifacadeDirectorySourceFieldMapping withPhone(String value) { put("phone",value);return this; }
public Admin_OpenapifacadeDirectorySourceFieldMapping withStatus(String value) { put("status",value);return this; }
}
public static class Admin_OpenapifacadeDirectorySourceScope extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeDirectorySourceScope withBaseDn(String value) { put("base_dn",value);return this; }
public Admin_OpenapifacadeDirectorySourceScope withMode(String value) { put("mode",value);return this; }
public Admin_OpenapifacadeDirectorySourceScope withOrgUnitExternalIds(java.util.List<String> value) { put("org_unit_external_ids",value);return this; }
public Admin_OpenapifacadeDirectorySourceScope withOrgUnitFilter(String value) { put("org_unit_filter",value);return this; }
public Admin_OpenapifacadeDirectorySourceScope withUserFilter(String value) { put("user_filter",value);return this; }
}
public static class Admin_OpenapifacadeDirectoryWeComSettings extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeDirectoryWeComSettings withApiBaseUrl(String value) { put("api_base_url",value);return this; }
public Admin_OpenapifacadeDirectoryWeComSettings withAuthorizationUrl(String value) { put("authorization_url",value);return this; }
public Admin_OpenapifacadeDirectoryWeComSettings withDeployment(String value) { put("deployment",value);return this; }
}
public static class Admin_OpenapifacadeDirectorySourceWrite extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeDirectorySourceWrite withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeDirectorySourceWrite withConfigRevision(Long value) { put("config_revision",value);return this; }
public Admin_OpenapifacadeDirectorySourceWrite withCredentials(Models.Admin_OpenapifacadeDirectorySourceCredentials value) { put("credentials",value);return this; }
public Admin_OpenapifacadeDirectorySourceWrite withDefaultSeat(Boolean value) { put("default_seat",value);return this; }
public Admin_OpenapifacadeDirectorySourceWrite withDeletionAlertEmail(String value) { put("deletion_alert_email",value);return this; }
public Admin_OpenapifacadeDirectorySourceWrite withDeletionAlertEnabled(Boolean value) { put("deletion_alert_enabled",value);return this; }
public Admin_OpenapifacadeDirectorySourceWrite withDeletionAlertThreshold(Long value) { put("deletion_alert_threshold",value);return this; }
public Admin_OpenapifacadeDirectorySourceWrite withDeletionPolicy(String value) { put("deletion_policy",value);return this; }
public Admin_OpenapifacadeDirectorySourceWrite withInitialScimToken(String value) { put("initial_scim_token",value);return this; }
public Admin_OpenapifacadeDirectorySourceWrite withName(String value) { put("name",value);return this; }
public Admin_OpenapifacadeDirectorySourceWrite withSchedule(String value) { put("schedule",value);return this; }
public Admin_OpenapifacadeDirectorySourceWrite withScheduleAnchorAt(String value) { put("schedule_anchor_at",value);return this; }
public Admin_OpenapifacadeDirectorySourceWrite withSettings(Models.Admin_OpenapifacadeDirectorySourceSettings value) { put("settings",value);return this; }
public Admin_OpenapifacadeDirectorySourceWrite withSourceType(String value) { put("source_type",value);return this; }
}
public static class Admin_OpenapifacadeDirectorySourceCredentials extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeDirectorySourceCredentials withAgentId(String value) { put("agent_id",value);return this; }
public Admin_OpenapifacadeDirectorySourceCredentials withAppId(String value) { put("app_id",value);return this; }
public Admin_OpenapifacadeDirectorySourceCredentials withAppSecret(String value) { put("app_secret",value);return this; }
public Admin_OpenapifacadeDirectorySourceCredentials withBindDn(String value) { put("bind_dn",value);return this; }
public Admin_OpenapifacadeDirectorySourceCredentials withBindPassword(String value) { put("bind_password",value);return this; }
public Admin_OpenapifacadeDirectorySourceCredentials withClientId(String value) { put("client_id",value);return this; }
public Admin_OpenapifacadeDirectorySourceCredentials withClientSecret(String value) { put("client_secret",value);return this; }
public Admin_OpenapifacadeDirectorySourceCredentials withCorpId(String value) { put("corp_id",value);return this; }
public Admin_OpenapifacadeDirectorySourceCredentials withSecret(String value) { put("secret",value);return this; }
public Admin_OpenapifacadeDirectorySourceCredentials withTenantId(String value) { put("tenant_id",value);return this; }
}
public static class Admin_EnvironmentpackagesListResponse extends LinkedHashMap<String,Object> {
public Admin_EnvironmentpackagesListResponse withSchema(String value) { put("$schema",value);return this; }
public Admin_EnvironmentpackagesListResponse withItems(java.util.List<Models.Admin_EnvironmentpackagesPackageResponse> value) { put("items",value);return this; }
public Admin_EnvironmentpackagesListResponse withPage(Long value) { put("page",value);return this; }
public Admin_EnvironmentpackagesListResponse withPageSize(Long value) { put("page_size",value);return this; }
public Admin_EnvironmentpackagesListResponse withTotal(Long value) { put("total",value);return this; }
}
public static class Admin_EnvironmentpackagesPackageResponse extends LinkedHashMap<String,Object> {
public Admin_EnvironmentpackagesPackageResponse withSchema(String value) { put("$schema",value);return this; }
public Admin_EnvironmentpackagesPackageResponse withArch(String value) { put("arch",value);return this; }
public Admin_EnvironmentpackagesPackageResponse withChecksumSha256(String value) { put("checksum_sha256",value);return this; }
public Admin_EnvironmentpackagesPackageResponse withCreatedAt(String value) { put("created_at",value);return this; }
public Admin_EnvironmentpackagesPackageResponse withDependency(String value) { put("dependency",value);return this; }
public Admin_EnvironmentpackagesPackageResponse withEnabled(Boolean value) { put("enabled",value);return this; }
public Admin_EnvironmentpackagesPackageResponse withFileName(String value) { put("file_name",value);return this; }
public Admin_EnvironmentpackagesPackageResponse withId(String value) { put("id",value);return this; }
public Admin_EnvironmentpackagesPackageResponse withPlatform(String value) { put("platform",value);return this; }
public Admin_EnvironmentpackagesPackageResponse withRevision(Long value) { put("revision",value);return this; }
public Admin_EnvironmentpackagesPackageResponse withSizeBytes(Long value) { put("size_bytes",value);return this; }
public Admin_EnvironmentpackagesPackageResponse withUpdatedAt(String value) { put("updated_at",value);return this; }
public Admin_EnvironmentpackagesPackageResponse withVersion(String value) { put("version",value);return this; }
}
public static class Admin_EnvironmentpackagesUploadedPackageWrite extends LinkedHashMap<String,Object> {
public Admin_EnvironmentpackagesUploadedPackageWrite withSchema(String value) { put("$schema",value);return this; }
public Admin_EnvironmentpackagesUploadedPackageWrite withArch(String value) { put("arch",value);return this; }
public Admin_EnvironmentpackagesUploadedPackageWrite withDependency(String value) { put("dependency",value);return this; }
public Admin_EnvironmentpackagesUploadedPackageWrite withEnabled(Boolean value) { put("enabled",value);return this; }
public Admin_EnvironmentpackagesUploadedPackageWrite withExpectedRevision(Long value) { put("expected_revision",value);return this; }
public Admin_EnvironmentpackagesUploadedPackageWrite withPlatform(String value) { put("platform",value);return this; }
public Admin_EnvironmentpackagesUploadedPackageWrite withUploadId(String value) { put("upload_id",value);return this; }
public Admin_EnvironmentpackagesUploadedPackageWrite withVersion(String value) { put("version",value);return this; }
}
public static class Admin_EnvironmentpackagesUploadResponse extends LinkedHashMap<String,Object> {
public Admin_EnvironmentpackagesUploadResponse withSchema(String value) { put("$schema",value);return this; }
public Admin_EnvironmentpackagesUploadResponse withChecksumSha256(String value) { put("checksum_sha256",value);return this; }
public Admin_EnvironmentpackagesUploadResponse withExpiresAt(String value) { put("expires_at",value);return this; }
public Admin_EnvironmentpackagesUploadResponse withFileName(String value) { put("file_name",value);return this; }
public Admin_EnvironmentpackagesUploadResponse withSizeBytes(Long value) { put("size_bytes",value);return this; }
public Admin_EnvironmentpackagesUploadResponse withUploadId(String value) { put("upload_id",value);return this; }
}
public static class Admin_EnvironmentpackagesEnabledWrite extends LinkedHashMap<String,Object> {
public Admin_EnvironmentpackagesEnabledWrite withSchema(String value) { put("$schema",value);return this; }
public Admin_EnvironmentpackagesEnabledWrite withEnabled(Boolean value) { put("enabled",value);return this; }
public Admin_EnvironmentpackagesEnabledWrite withExpectedRevision(Long value) { put("expected_revision",value);return this; }
}
public static class Admin_EnvironmentvariableResponse extends LinkedHashMap<String,Object> {
public Admin_EnvironmentvariableResponse withSchema(String value) { put("$schema",value);return this; }
public Admin_EnvironmentvariableResponse withCustom(java.util.List<Models.Admin_EnvironmentvariableCustomVariable> value) { put("custom",value);return this; }
public Admin_EnvironmentvariableResponse withPeople(java.util.List<Models.Admin_EnvironmentvariablePerson> value) { put("people",value);return this; }
public Admin_EnvironmentvariableResponse withRevision(Long value) { put("revision",value);return this; }
public Admin_EnvironmentvariableResponse withSystem(java.util.List<Models.Admin_EnvironmentvariableSystemVariable> value) { put("system",value);return this; }
public Admin_EnvironmentvariableResponse withUpdatedAt(String value) { put("updated_at",value);return this; }
}
public static class Admin_EnvironmentvariableCustomVariable extends LinkedHashMap<String,Object> {
public Admin_EnvironmentvariableCustomVariable withCreatedAt(String value) { put("created_at",value);return this; }
public Admin_EnvironmentvariableCustomVariable withCreatedBy(String value) { put("created_by",value);return this; }
public Admin_EnvironmentvariableCustomVariable withEnabled(Boolean value) { put("enabled",value);return this; }
public Admin_EnvironmentvariableCustomVariable withId(String value) { put("id",value);return this; }
public Admin_EnvironmentvariableCustomVariable withKey(String value) { put("key",value);return this; }
public Admin_EnvironmentvariableCustomVariable withUpdatedAt(String value) { put("updated_at",value);return this; }
public Admin_EnvironmentvariableCustomVariable withUpdatedBy(String value) { put("updated_by",value);return this; }
public Admin_EnvironmentvariableCustomVariable withValue(String value) { put("value",value);return this; }
}
public static class Admin_EnvironmentvariablePerson extends LinkedHashMap<String,Object> {
public Admin_EnvironmentvariablePerson withEmail(String value) { put("email",value);return this; }
public Admin_EnvironmentvariablePerson withId(String value) { put("id",value);return this; }
public Admin_EnvironmentvariablePerson withName(String value) { put("name",value);return this; }
}
public static class Admin_EnvironmentvariableSystemVariable extends LinkedHashMap<String,Object> {
public Admin_EnvironmentvariableSystemVariable withCreatedAt(String value) { put("created_at",value);return this; }
public Admin_EnvironmentvariableSystemVariable withCreatedBy(String value) { put("created_by",value);return this; }
public Admin_EnvironmentvariableSystemVariable withEnabled(Boolean value) { put("enabled",value);return this; }
public Admin_EnvironmentvariableSystemVariable withKey(String value) { put("key",value);return this; }
public Admin_EnvironmentvariableSystemVariable withUpdatedAt(String value) { put("updated_at",value);return this; }
public Admin_EnvironmentvariableSystemVariable withUpdatedBy(String value) { put("updated_by",value);return this; }
}
public static class Admin_EnvironmentvariableWriteRequest extends LinkedHashMap<String,Object> {
public Admin_EnvironmentvariableWriteRequest withSchema(String value) { put("$schema",value);return this; }
public Admin_EnvironmentvariableWriteRequest withEnabled(Boolean value) { put("enabled",value);return this; }
public Admin_EnvironmentvariableWriteRequest withKey(String value) { put("key",value);return this; }
public Admin_EnvironmentvariableWriteRequest withRevision(Long value) { put("revision",value);return this; }
public Admin_EnvironmentvariableWriteRequest withValue(String value) { put("value",value);return this; }
}
public static class Admin_EnvironmentvariableChangeResponse extends LinkedHashMap<String,Object> {
public Admin_EnvironmentvariableChangeResponse withSchema(String value) { put("$schema",value);return this; }
public Admin_EnvironmentvariableChangeResponse withChanged(Boolean value) { put("changed",value);return this; }
public Admin_EnvironmentvariableChangeResponse withRevision(Long value) { put("revision",value);return this; }
}
public static class Admin_EnvironmentvariableEnabledRequest extends LinkedHashMap<String,Object> {
public Admin_EnvironmentvariableEnabledRequest withSchema(String value) { put("$schema",value);return this; }
public Admin_EnvironmentvariableEnabledRequest withEnabled(Boolean value) { put("enabled",value);return this; }
public Admin_EnvironmentvariableEnabledRequest withRevision(Long value) { put("revision",value);return this; }
public Admin_EnvironmentvariableEnabledRequest withRiskConfirmed(Boolean value) { put("risk_confirmed",value);return this; }
}
public static class Admin_OpenapifacadeUploadReviewList extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeUploadReviewList withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeUploadReviewList withItems(java.util.List<Models.Admin_OpenapifacadeUploadReviewResponse> value) { put("items",value);return this; }
public Admin_OpenapifacadeUploadReviewList withNextCursor(String value) { put("next_cursor",value);return this; }
public Admin_OpenapifacadeUploadReviewList withPage(Long value) { put("page",value);return this; }
public Admin_OpenapifacadeUploadReviewList withPageSize(Long value) { put("page_size",value);return this; }
public Admin_OpenapifacadeUploadReviewList withTotalPages(Long value) { put("total_pages",value);return this; }
public Admin_OpenapifacadeUploadReviewList withTotalRows(Long value) { put("total_rows",value);return this; }
}
public static class Admin_OpenapifacadeUploadReviewResponse extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeUploadReviewResponse withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeUploadReviewResponse withChangeType(String value) { put("change_type",value);return this; }
public Admin_OpenapifacadeUploadReviewResponse withCreatedAt(String value) { put("created_at",value);return this; }
public Admin_OpenapifacadeUploadReviewResponse withId(String value) { put("id",value);return this; }
public Admin_OpenapifacadeUploadReviewResponse withRejectReason(String value) { put("reject_reason",value);return this; }
public Admin_OpenapifacadeUploadReviewResponse withResourceId(String value) { put("resource_id",value);return this; }
public Admin_OpenapifacadeUploadReviewResponse withResourceIdentity(String value) { put("resource_identity",value);return this; }
public Admin_OpenapifacadeUploadReviewResponse withResourceType(String value) { put("resource_type",value);return this; }
public Admin_OpenapifacadeUploadReviewResponse withReviewedAt(String value) { put("reviewed_at",value);return this; }
public Admin_OpenapifacadeUploadReviewResponse withReviewerEmail(String value) { put("reviewer_email",value);return this; }
public Admin_OpenapifacadeUploadReviewResponse withReviewerId(String value) { put("reviewer_id",value);return this; }
public Admin_OpenapifacadeUploadReviewResponse withReviewerName(String value) { put("reviewer_name",value);return this; }
public Admin_OpenapifacadeUploadReviewResponse withSnapshot(java.util.Map<String,Object> value) { put("snapshot",value);return this; }
public Admin_OpenapifacadeUploadReviewResponse withStatus(String value) { put("status",value);return this; }
public Admin_OpenapifacadeUploadReviewResponse withSubmittedBy(String value) { put("submitted_by",value);return this; }
public Admin_OpenapifacadeUploadReviewResponse withSubmittedByEmail(String value) { put("submitted_by_email",value);return this; }
public Admin_OpenapifacadeUploadReviewResponse withSubmittedByName(String value) { put("submitted_by_name",value);return this; }
public Admin_OpenapifacadeUploadReviewResponse withUpdatedAt(String value) { put("updated_at",value);return this; }
}
public static class Admin_OpenapifacadeUploadReviewDecision extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeUploadReviewDecision withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeUploadReviewDecision withCategoryId(String value) { put("category_id",value);return this; }
public Admin_OpenapifacadeUploadReviewDecision withClearCategory(Boolean value) { put("clear_category",value);return this; }
public Admin_OpenapifacadeUploadReviewDecision withClients(java.util.List<String> value) { put("clients",value);return this; }
public Admin_OpenapifacadeUploadReviewDecision withDecision(String value) { put("decision",value);return this; }
public Admin_OpenapifacadeUploadReviewDecision withForceUpgrade(Boolean value) { put("force_upgrade",value);return this; }
public Admin_OpenapifacadeUploadReviewDecision withReason(String value) { put("reason",value);return this; }
}
public static class Admin_OpenapifacadeExpertSuiteList extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeExpertSuiteList withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeExpertSuiteList withItems(java.util.List<Models.Admin_OpenapifacadeExpertSuite> value) { put("items",value);return this; }
public Admin_OpenapifacadeExpertSuiteList withNextCursor(String value) { put("next_cursor",value);return this; }
public Admin_OpenapifacadeExpertSuiteList withPage(Long value) { put("page",value);return this; }
public Admin_OpenapifacadeExpertSuiteList withPageSize(Long value) { put("page_size",value);return this; }
public Admin_OpenapifacadeExpertSuiteList withTotalPages(Long value) { put("total_pages",value);return this; }
public Admin_OpenapifacadeExpertSuiteList withTotalRows(Long value) { put("total_rows",value);return this; }
}
public static class Admin_OpenapifacadeExpertSuite extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeExpertSuite withCanUpgrade(Boolean value) { put("can_upgrade",value);return this; }
public Admin_OpenapifacadeExpertSuite withCategoryId(String value) { put("category_id",value);return this; }
public Admin_OpenapifacadeExpertSuite withClients(java.util.List<String> value) { put("clients",value);return this; }
public Admin_OpenapifacadeExpertSuite withCommandCount(Long value) { put("command_count",value);return this; }
public Admin_OpenapifacadeExpertSuite withConnectorCount(Long value) { put("connector_count",value);return this; }
public Admin_OpenapifacadeExpertSuite withConnectorRefs(java.util.List<Models.Admin_OpenapifacadeExpertSuiteConnectorRef> value) { put("connector_refs",value);return this; }
public Admin_OpenapifacadeExpertSuite withCreatedAt(String value) { put("created_at",value);return this; }
public Admin_OpenapifacadeExpertSuite withCreatedBy(String value) { put("created_by",value);return this; }
public Admin_OpenapifacadeExpertSuite withCreatedByEmail(String value) { put("created_by_email",value);return this; }
public Admin_OpenapifacadeExpertSuite withCreatedByName(String value) { put("created_by_name",value);return this; }
public Admin_OpenapifacadeExpertSuite withDescription(String value) { put("description",value);return this; }
public Admin_OpenapifacadeExpertSuite withDescriptionCn(String value) { put("description_cn",value);return this; }
public Admin_OpenapifacadeExpertSuite withDisplayName(String value) { put("display_name",value);return this; }
public Admin_OpenapifacadeExpertSuite withDisplayNameCn(String value) { put("display_name_cn",value);return this; }
public Admin_OpenapifacadeExpertSuite withHasPackage(Boolean value) { put("has_package",value);return this; }
public Admin_OpenapifacadeExpertSuite withIconUrl(String value) { put("icon_url",value);return this; }
public Admin_OpenapifacadeExpertSuite withId(String value) { put("id",value);return this; }
public Admin_OpenapifacadeExpertSuite withName(String value) { put("name",value);return this; }
public Admin_OpenapifacadeExpertSuite withOrigin(String value) { put("origin",value);return this; }
public Admin_OpenapifacadeExpertSuite withRevision(Long value) { put("revision",value);return this; }
public Admin_OpenapifacadeExpertSuite withSkillCount(Long value) { put("skill_count",value);return this; }
public Admin_OpenapifacadeExpertSuite withSourceType(String value) { put("source_type",value);return this; }
public Admin_OpenapifacadeExpertSuite withStatus(String value) { put("status",value);return this; }
public Admin_OpenapifacadeExpertSuite withUpdatedAt(String value) { put("updated_at",value);return this; }
public Admin_OpenapifacadeExpertSuite withUpdatedBy(String value) { put("updated_by",value);return this; }
public Admin_OpenapifacadeExpertSuite withUpdatedByEmail(String value) { put("updated_by_email",value);return this; }
public Admin_OpenapifacadeExpertSuite withUpdatedByName(String value) { put("updated_by_name",value);return this; }
public Admin_OpenapifacadeExpertSuite withVersion(String value) { put("version",value);return this; }
}
public static class Admin_OpenapifacadeExpertSuiteConnectorRef extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeExpertSuiteConnectorRef withConnectorId(String value) { put("connector_id",value);return this; }
public Admin_OpenapifacadeExpertSuiteConnectorRef withConnectorOrigin(String value) { put("connector_origin",value);return this; }
public Admin_OpenapifacadeExpertSuiteConnectorRef withRequired(Boolean value) { put("required",value);return this; }
}
public static class Admin_OpenapifacadeExpertSuiteCreate extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeExpertSuiteCreate withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeExpertSuiteCreate withCategoryId(String value) { put("category_id",value);return this; }
public Admin_OpenapifacadeExpertSuiteCreate withClients(java.util.List<String> value) { put("clients",value);return this; }
public Admin_OpenapifacadeExpertSuiteCreate withCommandCount(Long value) { put("command_count",value);return this; }
public Admin_OpenapifacadeExpertSuiteCreate withConnectorRefs(java.util.List<Models.Admin_OpenapifacadeExpertSuiteConnectorRef> value) { put("connector_refs",value);return this; }
public Admin_OpenapifacadeExpertSuiteCreate withDescription(String value) { put("description",value);return this; }
public Admin_OpenapifacadeExpertSuiteCreate withDescriptionCn(String value) { put("description_cn",value);return this; }
public Admin_OpenapifacadeExpertSuiteCreate withDisplayName(String value) { put("display_name",value);return this; }
public Admin_OpenapifacadeExpertSuiteCreate withDisplayNameCn(String value) { put("display_name_cn",value);return this; }
public Admin_OpenapifacadeExpertSuiteCreate withIconUploadId(String value) { put("icon_upload_id",value);return this; }
public Admin_OpenapifacadeExpertSuiteCreate withIconUrl(String value) { put("icon_url",value);return this; }
public Admin_OpenapifacadeExpertSuiteCreate withName(String value) { put("name",value);return this; }
public Admin_OpenapifacadeExpertSuiteCreate withSkillCount(Long value) { put("skill_count",value);return this; }
public Admin_OpenapifacadeExpertSuiteCreate withStatus(String value) { put("status",value);return this; }
public Admin_OpenapifacadeExpertSuiteCreate withUploadId(String value) { put("upload_id",value);return this; }
public Admin_OpenapifacadeExpertSuiteCreate withVersion(String value) { put("version",value);return this; }
}
public static class Admin_OpenapifacadeExpertSuiteResponse extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeExpertSuiteResponse withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeExpertSuiteResponse withCanUpgrade(Boolean value) { put("can_upgrade",value);return this; }
public Admin_OpenapifacadeExpertSuiteResponse withClients(java.util.List<String> value) { put("clients",value);return this; }
public Admin_OpenapifacadeExpertSuiteResponse withCommandCount(Long value) { put("command_count",value);return this; }
public Admin_OpenapifacadeExpertSuiteResponse withCommands(java.util.List<java.util.Map<String,Object>> value) { put("commands",value);return this; }
public Admin_OpenapifacadeExpertSuiteResponse withConnectorCount(Long value) { put("connector_count",value);return this; }
public Admin_OpenapifacadeExpertSuiteResponse withConnectorRefs(java.util.List<Models.Admin_OpenapifacadeExpertSuiteConnectorRef> value) { put("connector_refs",value);return this; }
public Admin_OpenapifacadeExpertSuiteResponse withConnectors(java.util.List<java.util.Map<String,Object>> value) { put("connectors",value);return this; }
public Admin_OpenapifacadeExpertSuiteResponse withCreatedAt(String value) { put("created_at",value);return this; }
public Admin_OpenapifacadeExpertSuiteResponse withCreatedBy(String value) { put("created_by",value);return this; }
public Admin_OpenapifacadeExpertSuiteResponse withDescription(String value) { put("description",value);return this; }
public Admin_OpenapifacadeExpertSuiteResponse withDescriptionCn(String value) { put("description_cn",value);return this; }
public Admin_OpenapifacadeExpertSuiteResponse withDisplayName(String value) { put("display_name",value);return this; }
public Admin_OpenapifacadeExpertSuiteResponse withDisplayNameCn(String value) { put("display_name_cn",value);return this; }
public Admin_OpenapifacadeExpertSuiteResponse withHasPackage(Boolean value) { put("has_package",value);return this; }
public Admin_OpenapifacadeExpertSuiteResponse withIconUrl(String value) { put("icon_url",value);return this; }
public Admin_OpenapifacadeExpertSuiteResponse withId(String value) { put("id",value);return this; }
public Admin_OpenapifacadeExpertSuiteResponse withName(String value) { put("name",value);return this; }
public Admin_OpenapifacadeExpertSuiteResponse withOrigin(String value) { put("origin",value);return this; }
public Admin_OpenapifacadeExpertSuiteResponse withReadmeContent(String value) { put("readme_content",value);return this; }
public Admin_OpenapifacadeExpertSuiteResponse withReadmeContentCn(String value) { put("readme_content_cn",value);return this; }
public Admin_OpenapifacadeExpertSuiteResponse withRevision(Long value) { put("revision",value);return this; }
public Admin_OpenapifacadeExpertSuiteResponse withSkillCount(Long value) { put("skill_count",value);return this; }
public Admin_OpenapifacadeExpertSuiteResponse withSkills(java.util.List<java.util.Map<String,Object>> value) { put("skills",value);return this; }
public Admin_OpenapifacadeExpertSuiteResponse withSourceType(String value) { put("source_type",value);return this; }
public Admin_OpenapifacadeExpertSuiteResponse withStatus(String value) { put("status",value);return this; }
public Admin_OpenapifacadeExpertSuiteResponse withUpdatedAt(String value) { put("updated_at",value);return this; }
public Admin_OpenapifacadeExpertSuiteResponse withUpdatedBy(String value) { put("updated_by",value);return this; }
public Admin_OpenapifacadeExpertSuiteResponse withVersion(String value) { put("version",value);return this; }
}
public static class Admin_OpenapifacadeExpertSuiteUpdate extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeExpertSuiteUpdate withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeExpertSuiteUpdate withCategoryId(String value) { put("category_id",value);return this; }
public Admin_OpenapifacadeExpertSuiteUpdate withClearCategory(Boolean value) { put("clear_category",value);return this; }
public Admin_OpenapifacadeExpertSuiteUpdate withClients(java.util.List<String> value) { put("clients",value);return this; }
public Admin_OpenapifacadeExpertSuiteUpdate withCommandCount(Long value) { put("command_count",value);return this; }
public Admin_OpenapifacadeExpertSuiteUpdate withConnectorRefs(java.util.List<Models.Admin_OpenapifacadeExpertSuiteConnectorRef> value) { put("connector_refs",value);return this; }
public Admin_OpenapifacadeExpertSuiteUpdate withDescription(String value) { put("description",value);return this; }
public Admin_OpenapifacadeExpertSuiteUpdate withDescriptionCn(String value) { put("description_cn",value);return this; }
public Admin_OpenapifacadeExpertSuiteUpdate withDisplayName(String value) { put("display_name",value);return this; }
public Admin_OpenapifacadeExpertSuiteUpdate withDisplayNameCn(String value) { put("display_name_cn",value);return this; }
public Admin_OpenapifacadeExpertSuiteUpdate withExpectedMarketItemRevision(Long value) { put("expected_market_item_revision",value);return this; }
public Admin_OpenapifacadeExpertSuiteUpdate withExpectedRevision(Long value) { put("expected_revision",value);return this; }
public Admin_OpenapifacadeExpertSuiteUpdate withForceUpgrade(Boolean value) { put("force_upgrade",value);return this; }
public Admin_OpenapifacadeExpertSuiteUpdate withIconUploadId(String value) { put("icon_upload_id",value);return this; }
public Admin_OpenapifacadeExpertSuiteUpdate withIconUrl(String value) { put("icon_url",value);return this; }
public Admin_OpenapifacadeExpertSuiteUpdate withSkillCount(Long value) { put("skill_count",value);return this; }
public Admin_OpenapifacadeExpertSuiteUpdate withStatus(String value) { put("status",value);return this; }
public Admin_OpenapifacadeExpertSuiteUpdate withUpgradeNotes(String value) { put("upgrade_notes",value);return this; }
public Admin_OpenapifacadeExpertSuiteUpdate withUploadId(String value) { put("upload_id",value);return this; }
public Admin_OpenapifacadeExpertSuiteUpdate withVersion(String value) { put("version",value);return this; }
}
public static class Admin_OpenapifacadeForceLogoutTaskList extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeForceLogoutTaskList withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeForceLogoutTaskList withItems(java.util.List<Models.Admin_OpenapifacadeForceLogoutTaskResponse> value) { put("items",value);return this; }
public Admin_OpenapifacadeForceLogoutTaskList withPage(Long value) { put("page",value);return this; }
public Admin_OpenapifacadeForceLogoutTaskList withPageSize(Long value) { put("page_size",value);return this; }
public Admin_OpenapifacadeForceLogoutTaskList withTotal(Long value) { put("total",value);return this; }
}
public static class Admin_OpenapifacadeForceLogoutTaskResponse extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeForceLogoutTaskResponse withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeForceLogoutTaskResponse withCreatedAt(String value) { put("created_at",value);return this; }
public Admin_OpenapifacadeForceLogoutTaskResponse withCreatedBy(String value) { put("created_by",value);return this; }
public Admin_OpenapifacadeForceLogoutTaskResponse withCreatedByEmail(String value) { put("created_by_email",value);return this; }
public Admin_OpenapifacadeForceLogoutTaskResponse withCreatedByName(String value) { put("created_by_name",value);return this; }
public Admin_OpenapifacadeForceLogoutTaskResponse withExecutedAt(String value) { put("executed_at",value);return this; }
public Admin_OpenapifacadeForceLogoutTaskResponse withExecutionMode(String value) { put("execution_mode",value);return this; }
public Admin_OpenapifacadeForceLogoutTaskResponse withExpiresAt(String value) { put("expires_at",value);return this; }
public Admin_OpenapifacadeForceLogoutTaskResponse withId(String value) { put("id",value);return this; }
public Admin_OpenapifacadeForceLogoutTaskResponse withPrompt(String value) { put("prompt",value);return this; }
public Admin_OpenapifacadeForceLogoutTaskResponse withReason(String value) { put("reason",value);return this; }
public Admin_OpenapifacadeForceLogoutTaskResponse withScheduledAt(String value) { put("scheduled_at",value);return this; }
public Admin_OpenapifacadeForceLogoutTaskResponse withScopeType(String value) { put("scope_type",value);return this; }
public Admin_OpenapifacadeForceLogoutTaskResponse withStatus(String value) { put("status",value);return this; }
public Admin_OpenapifacadeForceLogoutTaskResponse withSubjects(java.util.List<Models.Admin_OpenapifacadeScopeSubject> value) { put("subjects",value);return this; }
public Admin_OpenapifacadeForceLogoutTaskResponse withTargetClient(String value) { put("target_client",value);return this; }
public Admin_OpenapifacadeForceLogoutTaskResponse withUpdatedAt(String value) { put("updated_at",value);return this; }
public Admin_OpenapifacadeForceLogoutTaskResponse withUpdatedBy(String value) { put("updated_by",value);return this; }
public Admin_OpenapifacadeForceLogoutTaskResponse withUpdatedByEmail(String value) { put("updated_by_email",value);return this; }
public Admin_OpenapifacadeForceLogoutTaskResponse withUpdatedByName(String value) { put("updated_by_name",value);return this; }
public Admin_OpenapifacadeForceLogoutTaskResponse withVersion(Long value) { put("version",value);return this; }
}
public static class Admin_OpenapifacadeScopeSubject extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeScopeSubject withId(String value) { put("id",value);return this; }
public Admin_OpenapifacadeScopeSubject withName(String value) { put("name",value);return this; }
public Admin_OpenapifacadeScopeSubject withType(String value) { put("type",value);return this; }
}
public static class Admin_OpenapifacadeForceLogoutTaskCreate extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeForceLogoutTaskCreate withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeForceLogoutTaskCreate withExecutionMode(String value) { put("execution_mode",value);return this; }
public Admin_OpenapifacadeForceLogoutTaskCreate withPrompt(String value) { put("prompt",value);return this; }
public Admin_OpenapifacadeForceLogoutTaskCreate withReason(String value) { put("reason",value);return this; }
public Admin_OpenapifacadeForceLogoutTaskCreate withScheduledAt(String value) { put("scheduled_at",value);return this; }
public Admin_OpenapifacadeForceLogoutTaskCreate withScopeType(String value) { put("scope_type",value);return this; }
public Admin_OpenapifacadeForceLogoutTaskCreate withSubjects(java.util.List<Models.Admin_OpenapifacadeScopeSubject> value) { put("subjects",value);return this; }
public Admin_OpenapifacadeForceLogoutTaskCreate withTargetClient(String value) { put("target_client",value);return this; }
}
public static class Admin_OpenapifacadeForceLogoutTaskUpdate extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeForceLogoutTaskUpdate withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeForceLogoutTaskUpdate withExecutionMode(String value) { put("execution_mode",value);return this; }
public Admin_OpenapifacadeForceLogoutTaskUpdate withPrompt(String value) { put("prompt",value);return this; }
public Admin_OpenapifacadeForceLogoutTaskUpdate withReason(String value) { put("reason",value);return this; }
public Admin_OpenapifacadeForceLogoutTaskUpdate withScheduledAt(String value) { put("scheduled_at",value);return this; }
public Admin_OpenapifacadeForceLogoutTaskUpdate withScopeType(String value) { put("scope_type",value);return this; }
public Admin_OpenapifacadeForceLogoutTaskUpdate withSubjects(java.util.List<Models.Admin_OpenapifacadeScopeSubject> value) { put("subjects",value);return this; }
public Admin_OpenapifacadeForceLogoutTaskUpdate withTargetClient(String value) { put("target_client",value);return this; }
public Admin_OpenapifacadeForceLogoutTaskUpdate withVersion(Long value) { put("version",value);return this; }
}
public static class Admin_OpenapifacadeForceLogoutTaskCancel extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeForceLogoutTaskCancel withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeForceLogoutTaskCancel withReason(String value) { put("reason",value);return this; }
public Admin_OpenapifacadeForceLogoutTaskCancel withVersion(Long value) { put("version",value);return this; }
}
public static class Admin_OpenapifacadeTrustedDeviceForceLogoutExecutionUserListResponse extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeTrustedDeviceForceLogoutExecutionUserListResponse withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeTrustedDeviceForceLogoutExecutionUserListResponse withItems(java.util.List<Models.Admin_OpenapifacadeTrustedDeviceForceLogoutExecutionUser> value) { put("items",value);return this; }
public Admin_OpenapifacadeTrustedDeviceForceLogoutExecutionUserListResponse withPage(Long value) { put("page",value);return this; }
public Admin_OpenapifacadeTrustedDeviceForceLogoutExecutionUserListResponse withPageSize(Long value) { put("page_size",value);return this; }
public Admin_OpenapifacadeTrustedDeviceForceLogoutExecutionUserListResponse withTotal(Long value) { put("total",value);return this; }
}
public static class Admin_OpenapifacadeTrustedDeviceForceLogoutExecutionUser extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeTrustedDeviceForceLogoutExecutionUser withDepartments(java.util.List<Models.Admin_OpenapifacadeTrustedDeviceDepartmentSnapshot> value) { put("departments",value);return this; }
public Admin_OpenapifacadeTrustedDeviceForceLogoutExecutionUser withEmail(String value) { put("email",value);return this; }
public Admin_OpenapifacadeTrustedDeviceForceLogoutExecutionUser withEmployeeNo(String value) { put("employee_no",value);return this; }
public Admin_OpenapifacadeTrustedDeviceForceLogoutExecutionUser withUserId(String value) { put("user_id",value);return this; }
public Admin_OpenapifacadeTrustedDeviceForceLogoutExecutionUser withUserName(String value) { put("user_name",value);return this; }
}
public static class Admin_OpenapifacadeTrustedDeviceDepartmentSnapshot extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeTrustedDeviceDepartmentSnapshot withId(String value) { put("id",value);return this; }
public Admin_OpenapifacadeTrustedDeviceDepartmentSnapshot withName(String value) { put("name",value);return this; }
public Admin_OpenapifacadeTrustedDeviceDepartmentSnapshot withPath(String value) { put("path",value);return this; }
}
public static class Admin_OpenapifacadeHookPolicyList extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeHookPolicyList withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeHookPolicyList withItems(java.util.List<Models.Admin_OpenapifacadeHookPolicy> value) { put("items",value);return this; }
public Admin_OpenapifacadeHookPolicyList withPage(Long value) { put("page",value);return this; }
public Admin_OpenapifacadeHookPolicyList withPageSize(Long value) { put("page_size",value);return this; }
public Admin_OpenapifacadeHookPolicyList withTotalItems(Long value) { put("total_items",value);return this; }
public Admin_OpenapifacadeHookPolicyList withTotalPages(Long value) { put("total_pages",value);return this; }
}
public static class Admin_OpenapifacadeHookPolicy extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeHookPolicy withConfig(Object value) { put("config",value);return this; }
public Admin_OpenapifacadeHookPolicy withCreatedAt(String value) { put("created_at",value);return this; }
public Admin_OpenapifacadeHookPolicy withDescription(String value) { put("description",value);return this; }
public Admin_OpenapifacadeHookPolicy withEnabled(Boolean value) { put("enabled",value);return this; }
public Admin_OpenapifacadeHookPolicy withEventName(String value) { put("event_name",value);return this; }
public Admin_OpenapifacadeHookPolicy withId(String value) { put("id",value);return this; }
public Admin_OpenapifacadeHookPolicy withName(String value) { put("name",value);return this; }
public Admin_OpenapifacadeHookPolicy withUpdatedAt(String value) { put("updated_at",value);return this; }
}
public static class Admin_OpenapifacadeHookPolicyWrite extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeHookPolicyWrite withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeHookPolicyWrite withConfig(Object value) { put("config",value);return this; }
public Admin_OpenapifacadeHookPolicyWrite withDescription(String value) { put("description",value);return this; }
public Admin_OpenapifacadeHookPolicyWrite withEnabled(Boolean value) { put("enabled",value);return this; }
public Admin_OpenapifacadeHookPolicyWrite withEventName(String value) { put("event_name",value);return this; }
public Admin_OpenapifacadeHookPolicyWrite withName(String value) { put("name",value);return this; }
}
public static class Admin_OpenapifacadeHookPolicyResponse extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeHookPolicyResponse withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeHookPolicyResponse withConfig(Object value) { put("config",value);return this; }
public Admin_OpenapifacadeHookPolicyResponse withCreatedAt(String value) { put("created_at",value);return this; }
public Admin_OpenapifacadeHookPolicyResponse withDescription(String value) { put("description",value);return this; }
public Admin_OpenapifacadeHookPolicyResponse withEnabled(Boolean value) { put("enabled",value);return this; }
public Admin_OpenapifacadeHookPolicyResponse withEventName(String value) { put("event_name",value);return this; }
public Admin_OpenapifacadeHookPolicyResponse withId(String value) { put("id",value);return this; }
public Admin_OpenapifacadeHookPolicyResponse withName(String value) { put("name",value);return this; }
public Admin_OpenapifacadeHookPolicyResponse withUpdatedAt(String value) { put("updated_at",value);return this; }
}
public static class Admin_OpenapifacadeIMChannelList extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeIMChannelList withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeIMChannelList withItems(java.util.List<Models.Admin_OpenapifacadeIMChannel> value) { put("items",value);return this; }
public Admin_OpenapifacadeIMChannelList withPage(Long value) { put("page",value);return this; }
public Admin_OpenapifacadeIMChannelList withPageSize(Long value) { put("page_size",value);return this; }
public Admin_OpenapifacadeIMChannelList withTotalItems(Long value) { put("total_items",value);return this; }
public Admin_OpenapifacadeIMChannelList withTotalPages(Long value) { put("total_pages",value);return this; }
}
public static class Admin_OpenapifacadeIMChannel extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeIMChannel withChannelType(String value) { put("channel_type",value);return this; }
public Admin_OpenapifacadeIMChannel withEnabled(Boolean value) { put("enabled",value);return this; }
public Admin_OpenapifacadeIMChannel withUpdatedAt(String value) { put("updated_at",value);return this; }
}
public static class Admin_OpenapifacadeEnabledUpdate extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeEnabledUpdate withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeEnabledUpdate withEnabled(Boolean value) { put("enabled",value);return this; }
}
public static class Admin_OpenapifacadeIMChannelResponse extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeIMChannelResponse withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeIMChannelResponse withChannelType(String value) { put("channel_type",value);return this; }
public Admin_OpenapifacadeIMChannelResponse withEnabled(Boolean value) { put("enabled",value);return this; }
public Admin_OpenapifacadeIMChannelResponse withUpdatedAt(String value) { put("updated_at",value);return this; }
}
public static class Admin_OpenapifacadeIndividualQuotaListResponse extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeIndividualQuotaListResponse withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeIndividualQuotaListResponse withItems(java.util.List<Models.Admin_OpenapifacadeIndividualQuota> value) { put("items",value);return this; }
public Admin_OpenapifacadeIndividualQuotaListResponse withPage(Long value) { put("page",value);return this; }
public Admin_OpenapifacadeIndividualQuotaListResponse withPageSize(Long value) { put("page_size",value);return this; }
public Admin_OpenapifacadeIndividualQuotaListResponse withTotal(Long value) { put("total",value);return this; }
}
public static class Admin_OpenapifacadeIndividualQuota extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeIndividualQuota withCreatedAt(String value) { put("created_at",value);return this; }
public Admin_OpenapifacadeIndividualQuota withCreatedBy(String value) { put("created_by",value);return this; }
public Admin_OpenapifacadeIndividualQuota withExpiresAt(String value) { put("expires_at",value);return this; }
public Admin_OpenapifacadeIndividualQuota withId(String value) { put("id",value);return this; }
public Admin_OpenapifacadeIndividualQuota withPerUserLimit(Long value) { put("per_user_limit",value);return this; }
public Admin_OpenapifacadeIndividualQuota withRevision(Long value) { put("revision",value);return this; }
public Admin_OpenapifacadeIndividualQuota withUpdatedAt(String value) { put("updated_at",value);return this; }
public Admin_OpenapifacadeIndividualQuota withUpdatedBy(String value) { put("updated_by",value);return this; }
public Admin_OpenapifacadeIndividualQuota withUserId(String value) { put("user_id",value);return this; }
public Admin_OpenapifacadeIndividualQuota withValidity(String value) { put("validity",value);return this; }
}
public static class Admin_OpenapifacadeIndividualQuotaCreate extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeIndividualQuotaCreate withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeIndividualQuotaCreate withPerUserLimit(Long value) { put("per_user_limit",value);return this; }
public Admin_OpenapifacadeIndividualQuotaCreate withUserId(String value) { put("user_id",value);return this; }
public Admin_OpenapifacadeIndividualQuotaCreate withValidity(String value) { put("validity",value);return this; }
}
public static class Admin_OpenapifacadeIndividualQuotaMutationResponse extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeIndividualQuotaMutationResponse withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeIndividualQuotaMutationResponse withItem(Models.Admin_OpenapifacadeIndividualQuota value) { put("item",value);return this; }
}
public static class Admin_OpenapifacadeIndividualQuotaDetail extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeIndividualQuotaDetail withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeIndividualQuotaDetail withCycleUsedCredits(Double value) { put("cycle_used_credits",value);return this; }
public Admin_OpenapifacadeIndividualQuotaDetail withIndividualQuota(Object value) { put("individual_quota",value);return this; }
public Admin_OpenapifacadeIndividualQuotaDetail withPerUserLimit(Long value) { put("per_user_limit",value);return this; }
public Admin_OpenapifacadeIndividualQuotaDetail withPolicyGroupQuota(Models.Admin_OpenapifacadeConfiguredUserQuota value) { put("policy_group_quota",value);return this; }
public Admin_OpenapifacadeIndividualQuotaDetail withSource(Models.Admin_OpenapifacadeQuotaSource value) { put("source",value);return this; }
public Admin_OpenapifacadeIndividualQuotaDetail withUserId(String value) { put("user_id",value);return this; }
}
public static class Admin_OpenapifacadeConfiguredUserQuota extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeConfiguredUserQuota withPerUserLimit(Long value) { put("per_user_limit",value);return this; }
public Admin_OpenapifacadeConfiguredUserQuota withSource(Models.Admin_OpenapifacadeQuotaSource value) { put("source",value);return this; }
}
public static class Admin_OpenapifacadeQuotaSource extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeQuotaSource withExpiresAt(String value) { put("expires_at",value);return this; }
public Admin_OpenapifacadeQuotaSource withId(String value) { put("id",value);return this; }
public Admin_OpenapifacadeQuotaSource withName(String value) { put("name",value);return this; }
public Admin_OpenapifacadeQuotaSource withType(String value) { put("type",value);return this; }
public Admin_OpenapifacadeQuotaSource withValidity(String value) { put("validity",value);return this; }
}
public static class Admin_OpenapifacadeIndividualQuotaPatch extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeIndividualQuotaPatch withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeIndividualQuotaPatch withPerUserLimit(Long value) { put("per_user_limit",value);return this; }
public Admin_OpenapifacadeIndividualQuotaPatch withValidity(String value) { put("validity",value);return this; }
}
public static class Admin_OpenapifacadeJoinRequestList extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeJoinRequestList withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeJoinRequestList withItems(java.util.List<Models.Admin_OpenapifacadeJoinRequest> value) { put("items",value);return this; }
public Admin_OpenapifacadeJoinRequestList withPage(Long value) { put("page",value);return this; }
public Admin_OpenapifacadeJoinRequestList withPageSize(Long value) { put("page_size",value);return this; }
public Admin_OpenapifacadeJoinRequestList withTotalItems(Long value) { put("total_items",value);return this; }
public Admin_OpenapifacadeJoinRequestList withTotalPages(Long value) { put("total_pages",value);return this; }
}
public static class Admin_OpenapifacadeJoinRequest extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeJoinRequest withAccount(String value) { put("account",value);return this; }
public Admin_OpenapifacadeJoinRequest withDepartmentId(String value) { put("department_id",value);return this; }
public Admin_OpenapifacadeJoinRequest withDepartmentName(String value) { put("department_name",value);return this; }
public Admin_OpenapifacadeJoinRequest withEmail(String value) { put("email",value);return this; }
public Admin_OpenapifacadeJoinRequest withEmployeeNumber(String value) { put("employee_number",value);return this; }
public Admin_OpenapifacadeJoinRequest withExternalId(String value) { put("external_id",value);return this; }
public Admin_OpenapifacadeJoinRequest withId(String value) { put("id",value);return this; }
public Admin_OpenapifacadeJoinRequest withInvitationId(String value) { put("invitation_id",value);return this; }
public Admin_OpenapifacadeJoinRequest withName(String value) { put("name",value);return this; }
public Admin_OpenapifacadeJoinRequest withNickName(String value) { put("nick_name",value);return this; }
public Admin_OpenapifacadeJoinRequest withPhoneNumber(String value) { put("phone_number",value);return this; }
public Admin_OpenapifacadeJoinRequest withRequestedAt(String value) { put("requested_at",value);return this; }
public Admin_OpenapifacadeJoinRequest withReviewedAt(String value) { put("reviewed_at",value);return this; }
public Admin_OpenapifacadeJoinRequest withStatus(String value) { put("status",value);return this; }
}
public static class Admin_OpenapifacadeApprovalDecision extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeApprovalDecision withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeApprovalDecision withDecision(String value) { put("decision",value);return this; }
public Admin_OpenapifacadeApprovalDecision withReviewReason(String value) { put("review_reason",value);return this; }
}
public static class Admin_OpenapifacadeApprovalDecisionResponse extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeApprovalDecisionResponse withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeApprovalDecisionResponse withRequestId(String value) { put("request_id",value);return this; }
public Admin_OpenapifacadeApprovalDecisionResponse withStatus(String value) { put("status",value);return this; }
}
public static class Admin_OpenapiuserCommittedError extends LinkedHashMap<String,Object> {
public Admin_OpenapiuserCommittedError withCode(String value) { put("code",value);return this; }
public Admin_OpenapiuserCommittedError withDetail(String value) { put("detail",value);return this; }
public Admin_OpenapiuserCommittedError withDetails(Models.Admin_OpenapiuserCommittedDetails value) { put("details",value);return this; }
public Admin_OpenapiuserCommittedError withError(String value) { put("error",value);return this; }
}
public static class Admin_OpenapiuserCommittedDetails extends LinkedHashMap<String,Object> {
public Admin_OpenapiuserCommittedDetails withCommitted(Boolean value) { put("committed",value);return this; }
public Admin_OpenapiuserCommittedDetails withRecovery(Models.Admin_OpenapifacadeMutationRecovery value) { put("recovery",value);return this; }
public Admin_OpenapiuserCommittedDetails withResults(java.util.List<Models.Admin_OpenapifacadeUserMutationResult> value) { put("results",value);return this; }
}
public static class Admin_OpenapifacadeMutationRecovery extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeMutationRecovery withAutomaticRetry(Boolean value) { put("automatic_retry",value);return this; }
public Admin_OpenapifacadeMutationRecovery withNextRetryAt(String value) { put("next_retry_at",value);return this; }
public Admin_OpenapifacadeMutationRecovery withRequiresAction(Boolean value) { put("requires_action",value);return this; }
public Admin_OpenapifacadeMutationRecovery withState(String value) { put("state",value);return this; }
}
public static class Admin_OpenapifacadeUserMutationResult extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeUserMutationResult withCode(String value) { put("code",value);return this; }
public Admin_OpenapifacadeUserMutationResult withRecovery(Models.Admin_OpenapifacadeMutationRecovery value) { put("recovery",value);return this; }
public Admin_OpenapifacadeUserMutationResult withUserId(String value) { put("user_id",value);return this; }
}
public static class Admin_OpenapifacadeMailServer extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeMailServer withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeMailServer withAuthEnabled(Boolean value) { put("auth_enabled",value);return this; }
public Admin_OpenapifacadeMailServer withCaPem(String value) { put("ca_pem",value);return this; }
public Admin_OpenapifacadeMailServer withCentralAvailable(Boolean value) { put("central_available",value);return this; }
public Admin_OpenapifacadeMailServer withConfigured(Boolean value) { put("configured",value);return this; }
public Admin_OpenapifacadeMailServer withDeliveryAvailable(Boolean value) { put("delivery_available",value);return this; }
public Admin_OpenapifacadeMailServer withEnabled(Boolean value) { put("enabled",value);return this; }
public Admin_OpenapifacadeMailServer withFromAddress(String value) { put("from_address",value);return this; }
public Admin_OpenapifacadeMailServer withFromName(String value) { put("from_name",value);return this; }
public Admin_OpenapifacadeMailServer withHost(String value) { put("host",value);return this; }
public Admin_OpenapifacadeMailServer withLastTest(Models.Admin_OpenapifacadeMailTestResult value) { put("last_test",value);return this; }
public Admin_OpenapifacadeMailServer withPasswordConfigured(Boolean value) { put("password_configured",value);return this; }
public Admin_OpenapifacadeMailServer withPort(Long value) { put("port",value);return this; }
public Admin_OpenapifacadeMailServer withProvider(String value) { put("provider",value);return this; }
public Admin_OpenapifacadeMailServer withTlsMode(String value) { put("tls_mode",value);return this; }
public Admin_OpenapifacadeMailServer withUpdatedAt(String value) { put("updated_at",value);return this; }
public Admin_OpenapifacadeMailServer withUsername(String value) { put("username",value);return this; }
public Admin_OpenapifacadeMailServer withVersion(Long value) { put("version",value);return this; }
}
public static class Admin_OpenapifacadeMailTestResult extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeMailTestResult withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeMailTestResult withAt(String value) { put("at",value);return this; }
public Admin_OpenapifacadeMailTestResult withCode(String value) { put("code",value);return this; }
public Admin_OpenapifacadeMailTestResult withServerVersion(Long value) { put("server_version",value);return this; }
public Admin_OpenapifacadeMailTestResult withStatus(String value) { put("status",value);return this; }
public Admin_OpenapifacadeMailTestResult withTemplateId(String value) { put("template_id",value);return this; }
}
public static class Admin_OpenapifacadeMailServerWrite extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeMailServerWrite withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeMailServerWrite withAuthEnabled(Boolean value) { put("auth_enabled",value);return this; }
public Admin_OpenapifacadeMailServerWrite withCaPem(String value) { put("ca_pem",value);return this; }
public Admin_OpenapifacadeMailServerWrite withFromAddress(String value) { put("from_address",value);return this; }
public Admin_OpenapifacadeMailServerWrite withFromName(String value) { put("from_name",value);return this; }
public Admin_OpenapifacadeMailServerWrite withHost(String value) { put("host",value);return this; }
public Admin_OpenapifacadeMailServerWrite withPassword(String value) { put("password",value);return this; }
public Admin_OpenapifacadeMailServerWrite withPort(Long value) { put("port",value);return this; }
public Admin_OpenapifacadeMailServerWrite withTlsMode(String value) { put("tls_mode",value);return this; }
public Admin_OpenapifacadeMailServerWrite withUsername(String value) { put("username",value);return this; }
public Admin_OpenapifacadeMailServerWrite withVersion(Long value) { put("version",value);return this; }
}
public static class Admin_OpenapifacadeMailServerActivation extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeMailServerActivation withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeMailServerActivation withEnabled(Boolean value) { put("enabled",value);return this; }
public Admin_OpenapifacadeMailServerActivation withVersion(Long value) { put("version",value);return this; }
}
public static class Admin_OpenapifacadeMailTemplateList extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeMailTemplateList withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeMailTemplateList withItems(java.util.List<Models.Admin_OpenapifacadeMailTemplate> value) { put("items",value);return this; }
public Admin_OpenapifacadeMailTemplateList withPage(Long value) { put("page",value);return this; }
public Admin_OpenapifacadeMailTemplateList withPageSize(Long value) { put("page_size",value);return this; }
public Admin_OpenapifacadeMailTemplateList withTotal(Long value) { put("total",value);return this; }
}
public static class Admin_OpenapifacadeMailTemplate extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeMailTemplate withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeMailTemplate withCustomized(Boolean value) { put("customized",value);return this; }
public Admin_OpenapifacadeMailTemplate withDefault(Models.Admin_OpenapifacadeMailContent value) { put("default",value);return this; }
public Admin_OpenapifacadeMailTemplate withId(String value) { put("id",value);return this; }
public Admin_OpenapifacadeMailTemplate withSource(Models.Admin_OpenapifacadeMailContent value) { put("source",value);return this; }
public Admin_OpenapifacadeMailTemplate withUpdatedAt(String value) { put("updated_at",value);return this; }
public Admin_OpenapifacadeMailTemplate withUsingLegacyDefault(Boolean value) { put("using_legacy_default",value);return this; }
public Admin_OpenapifacadeMailTemplate withVariableDefinitions(java.util.List<Models.Admin_OpenapifacadeMailVariable> value) { put("variable_definitions",value);return this; }
public Admin_OpenapifacadeMailTemplate withVersion(Long value) { put("version",value);return this; }
}
public static class Admin_OpenapifacadeMailContent extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeMailContent withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeMailContent withHtml(String value) { put("html",value);return this; }
public Admin_OpenapifacadeMailContent withSubject(String value) { put("subject",value);return this; }
public Admin_OpenapifacadeMailContent withText(String value) { put("text",value);return this; }
}
public static class Admin_OpenapifacadeMailVariable extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeMailVariable withCode(String value) { put("code",value);return this; }
public Admin_OpenapifacadeMailVariable withDisplayName(String value) { put("display_name",value);return this; }
public Admin_OpenapifacadeMailVariable withExample(Object value) { put("example",value);return this; }
public Admin_OpenapifacadeMailVariable withMax(Long value) { put("max",value);return this; }
public Admin_OpenapifacadeMailVariable withMaxLength(Long value) { put("max_length",value);return this; }
public Admin_OpenapifacadeMailVariable withMin(Long value) { put("min",value);return this; }
public Admin_OpenapifacadeMailVariable withPattern(String value) { put("pattern",value);return this; }
public Admin_OpenapifacadeMailVariable withPurpose(String value) { put("purpose",value);return this; }
public Admin_OpenapifacadeMailVariable withRendered(Boolean value) { put("rendered",value);return this; }
public Admin_OpenapifacadeMailVariable withRequired(Boolean value) { put("required",value);return this; }
public Admin_OpenapifacadeMailVariable withType(String value) { put("type",value);return this; }
}
public static class Admin_OpenapifacadeMailTemplateWrite extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeMailTemplateWrite withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeMailTemplateWrite withHtml(String value) { put("html",value);return this; }
public Admin_OpenapifacadeMailTemplateWrite withSubject(String value) { put("subject",value);return this; }
public Admin_OpenapifacadeMailTemplateWrite withText(String value) { put("text",value);return this; }
public Admin_OpenapifacadeMailTemplateWrite withVersion(Long value) { put("version",value);return this; }
}
public static class Admin_OpenapifacadeMailTestCreate extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeMailTestCreate withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeMailTestCreate withServerVersion(Long value) { put("server_version",value);return this; }
public Admin_OpenapifacadeMailTestCreate withTemplateId(String value) { put("template_id",value);return this; }
public Admin_OpenapifacadeMailTestCreate withTemplateVersion(Long value) { put("template_version",value);return this; }
public Admin_OpenapifacadeMailTestCreate withToEmail(String value) { put("to_email",value);return this; }
}
public static class Admin_OpenapifacadeMailTestFailure extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeMailTestFailure withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeMailTestFailure withCode(String value) { put("code",value);return this; }
public Admin_OpenapifacadeMailTestFailure withDetail(String value) { put("detail",value);return this; }
public Admin_OpenapifacadeMailTestFailure withDetails(Models.Admin_OpenapifacadeMailTestResult value) { put("details",value);return this; }
public Admin_OpenapifacadeMailTestFailure withError(String value) { put("error",value);return this; }
}
public static class Admin_OpenapifacadeManagedAgentReleasePage extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeManagedAgentReleasePage withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeManagedAgentReleasePage withCounts(Models.Admin_OpenapifacadeManagedAgentReleaseCounts value) { put("counts",value);return this; }
public Admin_OpenapifacadeManagedAgentReleasePage withItems(java.util.List<Models.Admin_OpenapifacadeManagedAgentReleaseListItem> value) { put("items",value);return this; }
public Admin_OpenapifacadeManagedAgentReleasePage withPage(Long value) { put("page",value);return this; }
public Admin_OpenapifacadeManagedAgentReleasePage withPageSize(Long value) { put("page_size",value);return this; }
public Admin_OpenapifacadeManagedAgentReleasePage withTotal(Long value) { put("total",value);return this; }
}
public static class Admin_OpenapifacadeManagedAgentReleaseCounts extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeManagedAgentReleaseCounts withApproved(Long value) { put("approved",value);return this; }
public Admin_OpenapifacadeManagedAgentReleaseCounts withPendingApproval(Long value) { put("pending_approval",value);return this; }
public Admin_OpenapifacadeManagedAgentReleaseCounts withRejected(Long value) { put("rejected",value);return this; }
public Admin_OpenapifacadeManagedAgentReleaseCounts withWithdrawn(Long value) { put("withdrawn",value);return this; }
}
public static class Admin_OpenapifacadeManagedAgentReleaseListItem extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeManagedAgentReleaseListItem withAgentId(String value) { put("agent_id",value);return this; }
public Admin_OpenapifacadeManagedAgentReleaseListItem withAgentName(String value) { put("agent_name",value);return this; }
public Admin_OpenapifacadeManagedAgentReleaseListItem withConfigRevision(Long value) { put("config_revision",value);return this; }
public Admin_OpenapifacadeManagedAgentReleaseListItem withDisplayVersion(String value) { put("display_version",value);return this; }
public Admin_OpenapifacadeManagedAgentReleaseListItem withKind(String value) { put("kind",value);return this; }
public Admin_OpenapifacadeManagedAgentReleaseListItem withPendingCandidateVersion(String value) { put("pending_candidate_version",value);return this; }
public Admin_OpenapifacadeManagedAgentReleaseListItem withPublishStatus(String value) { put("publish_status",value);return this; }
public Admin_OpenapifacadeManagedAgentReleaseListItem withReleaseNotes(String value) { put("release_notes",value);return this; }
public Admin_OpenapifacadeManagedAgentReleaseListItem withRequestId(String value) { put("request_id",value);return this; }
public Admin_OpenapifacadeManagedAgentReleaseListItem withRequestStatus(String value) { put("request_status",value);return this; }
public Admin_OpenapifacadeManagedAgentReleaseListItem withRequestedAt(String value) { put("requested_at",value);return this; }
public Admin_OpenapifacadeManagedAgentReleaseListItem withRequestedBy(String value) { put("requested_by",value);return this; }
public Admin_OpenapifacadeManagedAgentReleaseListItem withReviewComment(String value) { put("review_comment",value);return this; }
public Admin_OpenapifacadeManagedAgentReleaseListItem withReviewedAt(String value) { put("reviewed_at",value);return this; }
public Admin_OpenapifacadeManagedAgentReleaseListItem withReviewedBy(String value) { put("reviewed_by",value);return this; }
public Admin_OpenapifacadeManagedAgentReleaseListItem withTargetPublishedVersion(String value) { put("target_published_version",value);return this; }
public Admin_OpenapifacadeManagedAgentReleaseListItem withWithdrawnAt(String value) { put("withdrawn_at",value);return this; }
public Admin_OpenapifacadeManagedAgentReleaseListItem withWithdrawnBy(String value) { put("withdrawn_by",value);return this; }
}
public static class Admin_ManagedresourceAgentPage extends LinkedHashMap<String,Object> {
public Admin_ManagedresourceAgentPage withSchema(String value) { put("$schema",value);return this; }
public Admin_ManagedresourceAgentPage withData(java.util.List<Models.Admin_ManagedresourceAgentRecord> value) { put("data",value);return this; }
public Admin_ManagedresourceAgentPage withNextPage(String value) { put("next_page",value);return this; }
}
public static class Admin_ManagedresourceAgentRecord extends LinkedHashMap<String,Object> {
public Admin_ManagedresourceAgentRecord withSchema(String value) { put("$schema",value);return this; }
public Admin_ManagedresourceAgentRecord withArchivedAt(String value) { put("archived_at",value);return this; }
public Admin_ManagedresourceAgentRecord withConnectors(java.util.List<Models.Admin_ManagedresourceConnectorBinding> value) { put("connectors",value);return this; }
public Admin_ManagedresourceAgentRecord withCreatedAt(String value) { put("created_at",value);return this; }
public Admin_ManagedresourceAgentRecord withDependencies(java.util.List<Models.Admin_ManagedresourceDependencySummary> value) { put("dependencies",value);return this; }
public Admin_ManagedresourceAgentRecord withDescription(String value) { put("description",value);return this; }
public Admin_ManagedresourceAgentRecord withExpertKitIds(java.util.List<String> value) { put("expert_kit_ids",value);return this; }
public Admin_ManagedresourceAgentRecord withId(String value) { put("id",value);return this; }
public Admin_ManagedresourceAgentRecord withManifest(Models.Admin_ManagedresourceManifest value) { put("manifest",value);return this; }
public Admin_ManagedresourceAgentRecord withMetadata(java.util.Map<String,Object> value) { put("metadata",value);return this; }
public Admin_ManagedresourceAgentRecord withModel(Models.Admin_ManagedresourceModel value) { put("model",value);return this; }
public Admin_ManagedresourceAgentRecord withMultiagent(Object value) { put("multiagent",value);return this; }
public Admin_ManagedresourceAgentRecord withName(String value) { put("name",value);return this; }
public Admin_ManagedresourceAgentRecord withSkills(java.util.List<Models.Admin_ManagedresourceSkill> value) { put("skills",value);return this; }
public Admin_ManagedresourceAgentRecord withSystem(String value) { put("system",value);return this; }
public Admin_ManagedresourceAgentRecord withTools(java.util.List<Models.Admin_ManagedresourceTool> value) { put("tools",value);return this; }
public Admin_ManagedresourceAgentRecord withType(String value) { put("type",value);return this; }
public Admin_ManagedresourceAgentRecord withUpdatedAt(String value) { put("updated_at",value);return this; }
public Admin_ManagedresourceAgentRecord withVersion(Long value) { put("version",value);return this; }
}
public static class Admin_ManagedresourceConnectorBinding extends LinkedHashMap<String,Object> {
public Admin_ManagedresourceConnectorBinding withConnectorId(String value) { put("connector_id",value);return this; }
public Admin_ManagedresourceConnectorBinding withIdentityMode(String value) { put("identity_mode",value);return this; }
public Admin_ManagedresourceConnectorBinding withRequiredPermissions(java.util.List<String> value) { put("required_permissions",value);return this; }
public Admin_ManagedresourceConnectorBinding withRequirement(String value) { put("requirement",value);return this; }
}
public static class Admin_ManagedresourceDependencySummary extends LinkedHashMap<String,Object> {
public Admin_ManagedresourceDependencySummary withId(String value) { put("id",value);return this; }
public Admin_ManagedresourceDependencySummary withKind(String value) { put("kind",value);return this; }
public Admin_ManagedresourceDependencySummary withName(String value) { put("name",value);return this; }
public Admin_ManagedresourceDependencySummary withVersion(String value) { put("version",value);return this; }
}
public static class Admin_ManagedresourceManifest extends LinkedHashMap<String,Object> {
public Admin_ManagedresourceManifest withDependencies(java.util.List<Models.Admin_ManagedresourceManifestDependency> value) { put("dependencies",value);return this; }
public Admin_ManagedresourceManifest withSchemaVersion(Long value) { put("schema_version",value);return this; }
}
public static class Admin_ManagedresourceManifestDependency extends LinkedHashMap<String,Object> {
public Admin_ManagedresourceManifestDependency withAuthType(String value) { put("auth_type",value);return this; }
public Admin_ManagedresourceManifestDependency withConnectorId(String value) { put("connector_id",value);return this; }
public Admin_ManagedresourceManifestDependency withIdentityMode(String value) { put("identity_mode",value);return this; }
public Admin_ManagedresourceManifestDependency withKind(String value) { put("kind",value);return this; }
public Admin_ManagedresourceManifestDependency withName(String value) { put("name",value);return this; }
public Admin_ManagedresourceManifestDependency withOrigin(String value) { put("origin",value);return this; }
public Admin_ManagedresourceManifestDependency withRequiredPermissions(java.util.List<String> value) { put("required_permissions",value);return this; }
public Admin_ManagedresourceManifestDependency withRequirement(String value) { put("requirement",value);return this; }
public Admin_ManagedresourceManifestDependency withResourceRef(String value) { put("resource_ref",value);return this; }
public Admin_ManagedresourceManifestDependency withRevision(Long value) { put("revision",value);return this; }
public Admin_ManagedresourceManifestDependency withSources(java.util.List<Models.Admin_ManagedresourceDependencySource> value) { put("sources",value);return this; }
}
public static class Admin_ManagedresourceDependencySource extends LinkedHashMap<String,Object> {
public Admin_ManagedresourceDependencySource withId(String value) { put("id",value);return this; }
public Admin_ManagedresourceDependencySource withKind(String value) { put("kind",value);return this; }
public Admin_ManagedresourceDependencySource withName(String value) { put("name",value);return this; }
public Admin_ManagedresourceDependencySource withRequirement(String value) { put("requirement",value);return this; }
public Admin_ManagedresourceDependencySource withVersion(String value) { put("version",value);return this; }
}
public static class Admin_ManagedresourceModel extends LinkedHashMap<String,Object> {
public Admin_ManagedresourceModel withId(String value) { put("id",value);return this; }
}
public static class Admin_ManagedresourceSkill extends LinkedHashMap<String,Object> {
public Admin_ManagedresourceSkill withSkillId(String value) { put("skill_id",value);return this; }
public Admin_ManagedresourceSkill withType(String value) { put("type",value);return this; }
public Admin_ManagedresourceSkill withVersion(String value) { put("version",value);return this; }
}
public static class Admin_ManagedresourceTool extends LinkedHashMap<String,Object> {
public Admin_ManagedresourceTool withConfigs(java.util.List<Models.Admin_ManagedresourceToolOverride> value) { put("configs",value);return this; }
public Admin_ManagedresourceTool withDefaultConfig(Models.Admin_ManagedresourceToolRule value) { put("default_config",value);return this; }
public Admin_ManagedresourceTool withType(String value) { put("type",value);return this; }
}
public static class Admin_ManagedresourceToolOverride extends LinkedHashMap<String,Object> {
public Admin_ManagedresourceToolOverride withEnabled(Boolean value) { put("enabled",value);return this; }
public Admin_ManagedresourceToolOverride withName(String value) { put("name",value);return this; }
public Admin_ManagedresourceToolOverride withPermissionPolicy(Models.Admin_ManagedresourceToolPermission value) { put("permission_policy",value);return this; }
public Admin_ManagedresourceToolOverride withType(String value) { put("type",value);return this; }
}
public static class Admin_ManagedresourceToolPermission extends LinkedHashMap<String,Object> {
public Admin_ManagedresourceToolPermission withType(String value) { put("type",value);return this; }
}
public static class Admin_ManagedresourceToolRule extends LinkedHashMap<String,Object> {
public Admin_ManagedresourceToolRule withEnabled(Boolean value) { put("enabled",value);return this; }
public Admin_ManagedresourceToolRule withPermissionPolicy(Models.Admin_ManagedresourceToolPermission value) { put("permission_policy",value);return this; }
}
public static class Admin_OpenapimanagedAgentCreateBody extends LinkedHashMap<String,Object> {
public Admin_OpenapimanagedAgentCreateBody withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapimanagedAgentCreateBody withConnectors(java.util.List<Models.Admin_ManagedresourceConnectorBinding> value) { put("connectors",value);return this; }
public Admin_OpenapimanagedAgentCreateBody withDescription(String value) { put("description",value);return this; }
public Admin_OpenapimanagedAgentCreateBody withExpertKitIds(java.util.List<String> value) { put("expert_kit_ids",value);return this; }
public Admin_OpenapimanagedAgentCreateBody withMetadata(java.util.Map<String,Object> value) { put("metadata",value);return this; }
public Admin_OpenapimanagedAgentCreateBody withModel(Object value) { put("model",value);return this; }
public Admin_OpenapimanagedAgentCreateBody withMultiagent(Models.Admin_OpenapimanagedMultiagent value) { put("multiagent",value);return this; }
public Admin_OpenapimanagedAgentCreateBody withName(String value) { put("name",value);return this; }
public Admin_OpenapimanagedAgentCreateBody withSkills(java.util.List<Models.Admin_ManagedresourceSkill> value) { put("skills",value);return this; }
public Admin_OpenapimanagedAgentCreateBody withSystem(String value) { put("system",value);return this; }
public Admin_OpenapimanagedAgentCreateBody withTools(java.util.List<Models.Admin_ManagedresourceTool> value) { put("tools",value);return this; }
}
public static class Admin_OpenapimanagedMultiagent extends LinkedHashMap<String,Object> {
public Admin_OpenapimanagedMultiagent withAdvisor(Models.Admin_OpenapimanagedDisabled value) { put("advisor",value);return this; }
public Admin_OpenapimanagedMultiagent withSubagents(Models.Admin_OpenapimanagedDisabled value) { put("subagents",value);return this; }
public Admin_OpenapimanagedMultiagent withType(String value) { put("type",value);return this; }
public Admin_OpenapimanagedMultiagent withWorkflows(Models.Admin_OpenapimanagedDisabled value) { put("workflows",value);return this; }
}
public static class Admin_OpenapimanagedDisabled extends LinkedHashMap<String,Object> {
public Admin_OpenapimanagedDisabled withType(String value) { put("type",value);return this; }
}
public static class Admin_ManagedresourceAgentOptions extends LinkedHashMap<String,Object> {
public Admin_ManagedresourceAgentOptions withSchema(String value) { put("$schema",value);return this; }
public Admin_ManagedresourceAgentOptions withBuiltinTools(java.util.List<Models.Admin_ManagedresourceOption> value) { put("builtin_tools",value);return this; }
public Admin_ManagedresourceAgentOptions withExpertKits(java.util.List<Models.Admin_ManagedresourceOption> value) { put("expert_kits",value);return this; }
public Admin_ManagedresourceAgentOptions withModels(java.util.List<Models.Admin_ManagedresourceOption> value) { put("models",value);return this; }
public Admin_ManagedresourceAgentOptions withSkills(java.util.List<Models.Admin_ManagedresourceOption> value) { put("skills",value);return this; }
public Admin_ManagedresourceAgentOptions withTools(java.util.List<Models.Admin_ManagedresourceOption> value) { put("tools",value);return this; }
}
public static class Admin_ManagedresourceOption extends LinkedHashMap<String,Object> {
public Admin_ManagedresourceOption withId(String value) { put("id",value);return this; }
public Admin_ManagedresourceOption withName(String value) { put("name",value);return this; }
}
public static class Admin_OpenapimanagedAgentUpdateBody extends LinkedHashMap<String,Object> {
public Admin_OpenapimanagedAgentUpdateBody withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapimanagedAgentUpdateBody withConnectors(java.util.List<Models.Admin_ManagedresourceConnectorBinding> value) { put("connectors",value);return this; }
public Admin_OpenapimanagedAgentUpdateBody withDescription(String value) { put("description",value);return this; }
public Admin_OpenapimanagedAgentUpdateBody withExpertKitIds(java.util.List<String> value) { put("expert_kit_ids",value);return this; }
public Admin_OpenapimanagedAgentUpdateBody withMetadata(java.util.Map<String,Object> value) { put("metadata",value);return this; }
public Admin_OpenapimanagedAgentUpdateBody withModel(Object value) { put("model",value);return this; }
public Admin_OpenapimanagedAgentUpdateBody withMultiagent(Models.Admin_OpenapimanagedMultiagent value) { put("multiagent",value);return this; }
public Admin_OpenapimanagedAgentUpdateBody withName(String value) { put("name",value);return this; }
public Admin_OpenapimanagedAgentUpdateBody withSkills(java.util.List<Models.Admin_ManagedresourceSkill> value) { put("skills",value);return this; }
public Admin_OpenapimanagedAgentUpdateBody withSystem(String value) { put("system",value);return this; }
public Admin_OpenapimanagedAgentUpdateBody withTools(java.util.List<Models.Admin_ManagedresourceTool> value) { put("tools",value);return this; }
public Admin_OpenapimanagedAgentUpdateBody withVersion(Long value) { put("version",value);return this; }
}
public static class Admin_OpenapifacadeManagedAgentOfflineRequest extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeManagedAgentOfflineRequest withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeManagedAgentOfflineRequest withExpectedPublishedVersion(String value) { put("expected_published_version",value);return this; }
public Admin_OpenapifacadeManagedAgentOfflineRequest withReleaseNotes(String value) { put("release_notes",value);return this; }
}
public static class Admin_OpenapifacadeManagedAgentReleaseRequest extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeManagedAgentReleaseRequest withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeManagedAgentReleaseRequest withConfigRevision(Long value) { put("config_revision",value);return this; }
public Admin_OpenapifacadeManagedAgentReleaseRequest withKind(String value) { put("kind",value);return this; }
public Admin_OpenapifacadeManagedAgentReleaseRequest withPendingCandidateVersion(String value) { put("pending_candidate_version",value);return this; }
public Admin_OpenapifacadeManagedAgentReleaseRequest withPublishStatus(String value) { put("publish_status",value);return this; }
public Admin_OpenapifacadeManagedAgentReleaseRequest withReleaseNotes(String value) { put("release_notes",value);return this; }
public Admin_OpenapifacadeManagedAgentReleaseRequest withRequestId(String value) { put("request_id",value);return this; }
public Admin_OpenapifacadeManagedAgentReleaseRequest withRequestStatus(String value) { put("request_status",value);return this; }
public Admin_OpenapifacadeManagedAgentReleaseRequest withRequestedAt(String value) { put("requested_at",value);return this; }
public Admin_OpenapifacadeManagedAgentReleaseRequest withRequestedBy(String value) { put("requested_by",value);return this; }
public Admin_OpenapifacadeManagedAgentReleaseRequest withReviewComment(String value) { put("review_comment",value);return this; }
public Admin_OpenapifacadeManagedAgentReleaseRequest withReviewedAt(String value) { put("reviewed_at",value);return this; }
public Admin_OpenapifacadeManagedAgentReleaseRequest withReviewedBy(String value) { put("reviewed_by",value);return this; }
public Admin_OpenapifacadeManagedAgentReleaseRequest withTargetPublishedVersion(String value) { put("target_published_version",value);return this; }
public Admin_OpenapifacadeManagedAgentReleaseRequest withWithdrawnAt(String value) { put("withdrawn_at",value);return this; }
public Admin_OpenapifacadeManagedAgentReleaseRequest withWithdrawnBy(String value) { put("withdrawn_by",value);return this; }
}
public static class Admin_OpenapifacadeManagedAgentReleaseReview extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeManagedAgentReleaseReview withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeManagedAgentReleaseReview withDecision(String value) { put("decision",value);return this; }
public Admin_OpenapifacadeManagedAgentReleaseReview withReviewComment(String value) { put("review_comment",value);return this; }
}
public static class Admin_OpenapifacadeManagedAgentRollbackRequest extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeManagedAgentRollbackRequest withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeManagedAgentRollbackRequest withExpectedPublishStatus(String value) { put("expected_publish_status",value);return this; }
public Admin_OpenapifacadeManagedAgentRollbackRequest withExpectedPublishedVersion(String value) { put("expected_published_version",value);return this; }
public Admin_OpenapifacadeManagedAgentRollbackRequest withReleaseNotes(String value) { put("release_notes",value);return this; }
public Admin_OpenapifacadeManagedAgentRollbackRequest withTargetPublishedVersion(String value) { put("target_published_version",value);return this; }
}
public static class Admin_OpenapifacadeMeteringPolicy extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeMeteringPolicy withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeMeteringPolicy withCycleMode(String value) { put("cycle_mode",value);return this; }
public Admin_OpenapifacadeMeteringPolicy withDataAsOf(String value) { put("data_as_of",value);return this; }
public Admin_OpenapifacadeMeteringPolicy withDataStatus(String value) { put("data_status",value);return this; }
public Admin_OpenapifacadeMeteringPolicy withNextResetAt(Object value) { put("next_reset_at",value);return this; }
public Admin_OpenapifacadeMeteringPolicy withUpdatedAt(String value) { put("updated_at",value);return this; }
}
public static class Admin_ModelcontrolPreflightTest extends LinkedHashMap<String,Object> {
public Admin_ModelcontrolPreflightTest withSchema(String value) { put("$schema",value);return this; }
public Admin_ModelcontrolPreflightTest withApiKey(String value) { put("api_key",value);return this; }
public Admin_ModelcontrolPreflightTest withCmaasEnabled(Boolean value) { put("cmaas_enabled",value);return this; }
public Admin_ModelcontrolPreflightTest withEndpointUrl(String value) { put("endpoint_url",value);return this; }
public Admin_ModelcontrolPreflightTest withPassThirdPartyUserId(Boolean value) { put("pass_third_party_user_id",value);return this; }
public Admin_ModelcontrolPreflightTest withProtocolProfile(String value) { put("protocol_profile",value);return this; }
public Admin_ModelcontrolPreflightTest withUpstreamModel(String value) { put("upstream_model",value);return this; }
}
public static class Admin_ModelcontrolPreflightTestResponse extends LinkedHashMap<String,Object> {
public Admin_ModelcontrolPreflightTestResponse withSchema(String value) { put("$schema",value);return this; }
public Admin_ModelcontrolPreflightTestResponse withCode(String value) { put("code",value);return this; }
public Admin_ModelcontrolPreflightTestResponse withResult(String value) { put("result",value);return this; }
}
public static class Admin_ModelcontrolModelListResponse extends LinkedHashMap<String,Object> {
public Admin_ModelcontrolModelListResponse withSchema(String value) { put("$schema",value);return this; }
public Admin_ModelcontrolModelListResponse withDefaultMaxCompletionTokens(Long value) { put("default_max_completion_tokens",value);return this; }
public Admin_ModelcontrolModelListResponse withItems(java.util.List<Models.Admin_ModelcontrolModelResponse> value) { put("items",value);return this; }
public Admin_ModelcontrolModelListResponse withManagementEnabled(Boolean value) { put("management_enabled",value);return this; }
public Admin_ModelcontrolModelListResponse withPage(Long value) { put("page",value);return this; }
public Admin_ModelcontrolModelListResponse withPageSize(Long value) { put("page_size",value);return this; }
public Admin_ModelcontrolModelListResponse withTotalPages(Long value) { put("total_pages",value);return this; }
public Admin_ModelcontrolModelListResponse withTotalRows(Long value) { put("total_rows",value);return this; }
}
public static class Admin_ModelcontrolModelResponse extends LinkedHashMap<String,Object> {
public Admin_ModelcontrolModelResponse withSchema(String value) { put("$schema",value);return this; }
public Admin_ModelcontrolModelResponse withApiKeyConfigured(Boolean value) { put("api_key_configured",value);return this; }
public Admin_ModelcontrolModelResponse withCmaasEnabled(Boolean value) { put("cmaas_enabled",value);return this; }
public Admin_ModelcontrolModelResponse withConfiguredContextWindowTokens(Long value) { put("configured_context_window_tokens",value);return this; }
public Admin_ModelcontrolModelResponse withCreatedAt(String value) { put("created_at",value);return this; }
public Admin_ModelcontrolModelResponse withCreatedBy(Models.Admin_ModelcontrolModelActorResponse value) { put("created_by",value);return this; }
public Admin_ModelcontrolModelResponse withCredentialConfigured(Boolean value) { put("credential_configured",value);return this; }
public Admin_ModelcontrolModelResponse withCredentialFingerprint(String value) { put("credential_fingerprint",value);return this; }
public Admin_ModelcontrolModelResponse withCredentialVersion(Long value) { put("credential_version",value);return this; }
public Admin_ModelcontrolModelResponse withDescription(String value) { put("description",value);return this; }
public Admin_ModelcontrolModelResponse withDescriptionI18n(java.util.Map<String,Object> value) { put("description_i18n",value);return this; }
public Admin_ModelcontrolModelResponse withDisplayName(String value) { put("display_name",value);return this; }
public Admin_ModelcontrolModelResponse withDisplayNameI18n(java.util.Map<String,Object> value) { put("display_name_i18n",value);return this; }
public Admin_ModelcontrolModelResponse withEndpointUrl(String value) { put("endpoint_url",value);return this; }
public Admin_ModelcontrolModelResponse withId(String value) { put("id",value);return this; }
public Admin_ModelcontrolModelResponse withInternalImageUrls(Boolean value) { put("internal_image_urls",value);return this; }
public Admin_ModelcontrolModelResponse withIsReasoning(Boolean value) { put("is_reasoning",value);return this; }
public Admin_ModelcontrolModelResponse withIsVl(Boolean value) { put("is_vl",value);return this; }
public Admin_ModelcontrolModelResponse withLastTestCode(String value) { put("last_test_code",value);return this; }
public Admin_ModelcontrolModelResponse withLastTestResult(String value) { put("last_test_result",value);return this; }
public Admin_ModelcontrolModelResponse withLastTestedAt(String value) { put("last_tested_at",value);return this; }
public Admin_ModelcontrolModelResponse withLifecycle(String value) { put("lifecycle",value);return this; }
public Admin_ModelcontrolModelResponse withMaxCompletionTokens(Long value) { put("max_completion_tokens",value);return this; }
public Admin_ModelcontrolModelResponse withMaxContextWindowTokens(Long value) { put("max_context_window_tokens",value);return this; }
public Admin_ModelcontrolModelResponse withModelKey(String value) { put("model_key",value);return this; }
public Admin_ModelcontrolModelResponse withPassThirdPartyUserId(Boolean value) { put("pass_third_party_user_id",value);return this; }
public Admin_ModelcontrolModelResponse withProtocolProfile(String value) { put("protocol_profile",value);return this; }
public Admin_ModelcontrolModelResponse withProviderAdapter(String value) { put("provider_adapter",value);return this; }
public Admin_ModelcontrolModelResponse withRowVersion(Long value) { put("row_version",value);return this; }
public Admin_ModelcontrolModelResponse withTargetVersion(Long value) { put("target_version",value);return this; }
public Admin_ModelcontrolModelResponse withUpdatedAt(String value) { put("updated_at",value);return this; }
public Admin_ModelcontrolModelResponse withUpdatedBy(Models.Admin_ModelcontrolModelActorResponse value) { put("updated_by",value);return this; }
public Admin_ModelcontrolModelResponse withUpstreamModel(String value) { put("upstream_model",value);return this; }
}
public static class Admin_ModelcontrolModelActorResponse extends LinkedHashMap<String,Object> {
public Admin_ModelcontrolModelActorResponse withEmail(String value) { put("email",value);return this; }
public Admin_ModelcontrolModelActorResponse withName(String value) { put("name",value);return this; }
public Admin_ModelcontrolModelActorResponse withUserId(String value) { put("user_id",value);return this; }
}
public static class Admin_ModelcontrolModelCreate extends LinkedHashMap<String,Object> {
public Admin_ModelcontrolModelCreate withSchema(String value) { put("$schema",value);return this; }
public Admin_ModelcontrolModelCreate withApiKey(String value) { put("api_key",value);return this; }
public Admin_ModelcontrolModelCreate withCmaasEnabled(Boolean value) { put("cmaas_enabled",value);return this; }
public Admin_ModelcontrolModelCreate withDescription(String value) { put("description",value);return this; }
public Admin_ModelcontrolModelCreate withDescriptionI18n(java.util.Map<String,Object> value) { put("description_i18n",value);return this; }
public Admin_ModelcontrolModelCreate withDisplayName(String value) { put("display_name",value);return this; }
public Admin_ModelcontrolModelCreate withDisplayNameI18n(java.util.Map<String,Object> value) { put("display_name_i18n",value);return this; }
public Admin_ModelcontrolModelCreate withEndpointUrl(String value) { put("endpoint_url",value);return this; }
public Admin_ModelcontrolModelCreate withInternalImageUrls(Boolean value) { put("internal_image_urls",value);return this; }
public Admin_ModelcontrolModelCreate withIsReasoning(Boolean value) { put("is_reasoning",value);return this; }
public Admin_ModelcontrolModelCreate withIsVl(Boolean value) { put("is_vl",value);return this; }
public Admin_ModelcontrolModelCreate withMaxCompletionTokens(Long value) { put("max_completion_tokens",value);return this; }
public Admin_ModelcontrolModelCreate withMaxContextWindowTokens(Long value) { put("max_context_window_tokens",value);return this; }
public Admin_ModelcontrolModelCreate withPassThirdPartyUserId(Boolean value) { put("pass_third_party_user_id",value);return this; }
public Admin_ModelcontrolModelCreate withProtocolProfile(String value) { put("protocol_profile",value);return this; }
public Admin_ModelcontrolModelCreate withProviderAdapter(String value) { put("provider_adapter",value);return this; }
public Admin_ModelcontrolModelCreate withUpstreamModel(String value) { put("upstream_model",value);return this; }
}
public static class Admin_ModelcontrolModelPatch extends LinkedHashMap<String,Object> {
public Admin_ModelcontrolModelPatch withSchema(String value) { put("$schema",value);return this; }
public Admin_ModelcontrolModelPatch withApiKey(String value) { put("api_key",value);return this; }
public Admin_ModelcontrolModelPatch withCmaasEnabled(Boolean value) { put("cmaas_enabled",value);return this; }
public Admin_ModelcontrolModelPatch withDescription(String value) { put("description",value);return this; }
public Admin_ModelcontrolModelPatch withDescriptionI18n(java.util.Map<String,Object> value) { put("description_i18n",value);return this; }
public Admin_ModelcontrolModelPatch withDisplayName(String value) { put("display_name",value);return this; }
public Admin_ModelcontrolModelPatch withDisplayNameI18n(java.util.Map<String,Object> value) { put("display_name_i18n",value);return this; }
public Admin_ModelcontrolModelPatch withEndpointUrl(String value) { put("endpoint_url",value);return this; }
public Admin_ModelcontrolModelPatch withInternalImageUrls(Boolean value) { put("internal_image_urls",value);return this; }
public Admin_ModelcontrolModelPatch withIsReasoning(Boolean value) { put("is_reasoning",value);return this; }
public Admin_ModelcontrolModelPatch withIsVl(Boolean value) { put("is_vl",value);return this; }
public Admin_ModelcontrolModelPatch withMaxCompletionTokens(Long value) { put("max_completion_tokens",value);return this; }
public Admin_ModelcontrolModelPatch withMaxContextWindowTokens(Long value) { put("max_context_window_tokens",value);return this; }
public Admin_ModelcontrolModelPatch withPassThirdPartyUserId(Boolean value) { put("pass_third_party_user_id",value);return this; }
public Admin_ModelcontrolModelPatch withProtocolProfile(String value) { put("protocol_profile",value);return this; }
public Admin_ModelcontrolModelPatch withRequireTest(Boolean value) { put("require_test",value);return this; }
public Admin_ModelcontrolModelPatch withUpstreamModel(String value) { put("upstream_model",value);return this; }
}
public static class Admin_OpenapiModelDeleteConflictError extends LinkedHashMap<String,Object> {
public Admin_OpenapiModelDeleteConflictError withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapiModelDeleteConflictError withCode(String value) { put("code",value);return this; }
public Admin_OpenapiModelDeleteConflictError withDetail(String value) { put("detail",value);return this; }
public Admin_OpenapiModelDeleteConflictError withError(String value) { put("error",value);return this; }
public Admin_OpenapiModelDeleteConflictError withReferenceCount(Long value) { put("reference_count",value);return this; }
public Admin_OpenapiModelDeleteConflictError withReferences(java.util.List<Models.Admin_ModelcontrolPolicyReference> value) { put("references",value);return this; }
}
public static class Admin_ModelcontrolPolicyReference extends LinkedHashMap<String,Object> {
public Admin_ModelcontrolPolicyReference withId(String value) { put("id",value);return this; }
public Admin_ModelcontrolPolicyReference withName(String value) { put("name",value);return this; }
}
public static class Admin_ModelcontrolSystemModelListResponse extends LinkedHashMap<String,Object> {
public Admin_ModelcontrolSystemModelListResponse withSchema(String value) { put("$schema",value);return this; }
public Admin_ModelcontrolSystemModelListResponse withItems(java.util.List<Models.Admin_ModelcontrolSystemModelResponse> value) { put("items",value);return this; }
}
public static class Admin_ModelcontrolSystemModelResponse extends LinkedHashMap<String,Object> {
public Admin_ModelcontrolSystemModelResponse withConfigured(Models.Admin_ModelcontrolSystemModelConfiguredResponse value) { put("configured",value);return this; }
public Admin_ModelcontrolSystemModelResponse withEffective(Models.Admin_ModelcontrolSystemModelEffectiveResponse value) { put("effective",value);return this; }
public Admin_ModelcontrolSystemModelResponse withOriginal(Models.Admin_ModelcontrolSystemModelOriginalResponse value) { put("original",value);return this; }
public Admin_ModelcontrolSystemModelResponse withResourceId(String value) { put("resource_id",value);return this; }
public Admin_ModelcontrolSystemModelResponse withRowVersion(Long value) { put("row_version",value);return this; }
public Admin_ModelcontrolSystemModelResponse withSource(String value) { put("source",value);return this; }
public Admin_ModelcontrolSystemModelResponse withUpdatedAt(String value) { put("updated_at",value);return this; }
}
public static class Admin_ModelcontrolSystemModelConfiguredResponse extends LinkedHashMap<String,Object> {
public Admin_ModelcontrolSystemModelConfiguredResponse withDescription(String value) { put("description",value);return this; }
public Admin_ModelcontrolSystemModelConfiguredResponse withDescriptionI18n(java.util.Map<String,Object> value) { put("description_i18n",value);return this; }
public Admin_ModelcontrolSystemModelConfiguredResponse withDisplayName(String value) { put("display_name",value);return this; }
public Admin_ModelcontrolSystemModelConfiguredResponse withDisplayNameI18n(java.util.Map<String,Object> value) { put("display_name_i18n",value);return this; }
public Admin_ModelcontrolSystemModelConfiguredResponse withEnabled(Boolean value) { put("enabled",value);return this; }
}
public static class Admin_ModelcontrolSystemModelEffectiveResponse extends LinkedHashMap<String,Object> {
public Admin_ModelcontrolSystemModelEffectiveResponse withBadge(java.util.Map<String,Object> value) { put("badge",value);return this; }
public Admin_ModelcontrolSystemModelEffectiveResponse withContextConfig(java.util.Map<String,Object> value) { put("context_config",value);return this; }
public Admin_ModelcontrolSystemModelEffectiveResponse withDescription(String value) { put("description",value);return this; }
public Admin_ModelcontrolSystemModelEffectiveResponse withDisplayName(String value) { put("display_name",value);return this; }
public Admin_ModelcontrolSystemModelEffectiveResponse withEnabled(Boolean value) { put("enabled",value);return this; }
public Admin_ModelcontrolSystemModelEffectiveResponse withPriceFactor(Double value) { put("price_factor",value);return this; }
}
public static class Admin_ModelcontrolContextWindowOption extends LinkedHashMap<String,Object> {
public Admin_ModelcontrolContextWindowOption withIsDefault(Boolean value) { put("is_default",value);return this; }
public Admin_ModelcontrolContextWindowOption withTokenCount(Long value) { put("token_count",value);return this; }
}
public static class Admin_ModelcontrolSystemModelOriginalResponse extends LinkedHashMap<String,Object> {
public Admin_ModelcontrolSystemModelOriginalResponse withBadge(java.util.Map<String,Object> value) { put("badge",value);return this; }
public Admin_ModelcontrolSystemModelOriginalResponse withContextConfig(java.util.Map<String,Object> value) { put("context_config",value);return this; }
public Admin_ModelcontrolSystemModelOriginalResponse withDescriptionI18n(java.util.Map<String,Object> value) { put("description_i18n",value);return this; }
public Admin_ModelcontrolSystemModelOriginalResponse withDisplayNameI18n(java.util.Map<String,Object> value) { put("display_name_i18n",value);return this; }
public Admin_ModelcontrolSystemModelOriginalResponse withEnabled(Boolean value) { put("enabled",value);return this; }
public Admin_ModelcontrolSystemModelOriginalResponse withPriceFactor(Double value) { put("price_factor",value);return this; }
}
public static class Admin_OpenapifacadeTrustedNetworkSnapshot extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeTrustedNetworkSnapshot withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeTrustedNetworkSnapshot withAccessMode(String value) { put("access_mode",value);return this; }
public Admin_OpenapifacadeTrustedNetworkSnapshot withIpWhitelist(java.util.List<String> value) { put("ip_whitelist",value);return this; }
}
public static class Admin_OpenapifacadeTrustedNetworkReplace extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeTrustedNetworkReplace withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeTrustedNetworkReplace withIpWhitelist(java.util.List<String> value) { put("ip_whitelist",value);return this; }
}
public static class Admin_OpenapifacadeTrustedNetworkReplaceResponse extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeTrustedNetworkReplaceResponse withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeTrustedNetworkReplaceResponse withSuccess(Boolean value) { put("success",value);return this; }
}
public static class Admin_OpenapifacadeOpenPlatformAppList extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeOpenPlatformAppList withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeOpenPlatformAppList withItems(java.util.List<Models.Admin_OpenapifacadeOpenPlatformApp> value) { put("items",value);return this; }
}
public static class Admin_OpenapifacadeOpenPlatformApp extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeOpenPlatformApp withApiScopes(java.util.List<String> value) { put("api_scopes",value);return this; }
public Admin_OpenapifacadeOpenPlatformApp withCreatedAt(String value) { put("created_at",value);return this; }
public Admin_OpenapifacadeOpenPlatformApp withCreatedByName(String value) { put("created_by_name",value);return this; }
public Admin_OpenapifacadeOpenPlatformApp withDescription(String value) { put("description",value);return this; }
public Admin_OpenapifacadeOpenPlatformApp withId(String value) { put("id",value);return this; }
public Admin_OpenapifacadeOpenPlatformApp withModifiedAt(String value) { put("modified_at",value);return this; }
public Admin_OpenapifacadeOpenPlatformApp withModifiedByName(String value) { put("modified_by_name",value);return this; }
public Admin_OpenapifacadeOpenPlatformApp withName(String value) { put("name",value);return this; }
public Admin_OpenapifacadeOpenPlatformApp withStatus(String value) { put("status",value);return this; }
public Admin_OpenapifacadeOpenPlatformApp withSubjectScope(Object value) { put("subject_scope",value);return this; }
}
public static class Admin_OpenapifacadeOrganization extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeOrganization withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeOrganization withId(String value) { put("id",value);return this; }
public Admin_OpenapifacadeOrganization withLogoUrl(String value) { put("logo_url",value);return this; }
public Admin_OpenapifacadeOrganization withName(String value) { put("name",value);return this; }
public Admin_OpenapifacadeOrganization withUpdatedAt(String value) { put("updated_at",value);return this; }
public Admin_OpenapifacadeOrganization withVerifiedEmailDomains(java.util.List<String> value) { put("verified_email_domains",value);return this; }
}
public static class Admin_OpenapifacadeOrganizationUpdate extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeOrganizationUpdate withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeOrganizationUpdate withName(String value) { put("name",value);return this; }
}
public static class Admin_OpenapifacadeAccessDomain extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeAccessDomain withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeAccessDomain withLoginUrl(String value) { put("login_url",value);return this; }
}
public static class Admin_OpenapiopenAPIHomepageRead extends LinkedHashMap<String,Object> {
public Admin_OpenapiopenAPIHomepageRead withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapiopenAPIHomepageRead withConfig(java.util.Map<String,Object> value) { put("config",value);return this; }
public Admin_OpenapiopenAPIHomepageRead withProductEdition(String value) { put("product_edition",value);return this; }
public Admin_OpenapiopenAPIHomepageRead withPublicationId(String value) { put("publication_id",value);return this; }
public Admin_OpenapiopenAPIHomepageRead withPublishedAt(String value) { put("published_at",value);return this; }
public Admin_OpenapiopenAPIHomepageRead withRevision(Long value) { put("revision",value);return this; }
public Admin_OpenapiopenAPIHomepageRead withSection(String value) { put("section",value);return this; }
}
public static class Admin_OpenapiopenAPIHomepageWrite extends LinkedHashMap<String,Object> {
public Admin_OpenapiopenAPIHomepageWrite withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapiopenAPIHomepageWrite withConfig(java.util.Map<String,Object> value) { put("config",value);return this; }
public Admin_OpenapiopenAPIHomepageWrite withExpectedRevision(Long value) { put("expected_revision",value);return this; }
}
public static class Admin_OpenapiopenAPIHomepagePublication extends LinkedHashMap<String,Object> {
public Admin_OpenapiopenAPIHomepagePublication withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapiopenAPIHomepagePublication withConfig(java.util.Map<String,Object> value) { put("config",value);return this; }
public Admin_OpenapiopenAPIHomepagePublication withProductEdition(String value) { put("product_edition",value);return this; }
public Admin_OpenapiopenAPIHomepagePublication withPublicationId(String value) { put("publication_id",value);return this; }
public Admin_OpenapiopenAPIHomepagePublication withPublishedAt(String value) { put("published_at",value);return this; }
public Admin_OpenapiopenAPIHomepagePublication withRevision(Long value) { put("revision",value);return this; }
public Admin_OpenapiopenAPIHomepagePublication withSection(String value) { put("section",value);return this; }
public Admin_OpenapiopenAPIHomepagePublication withSuccess(Boolean value) { put("success",value);return this; }
}
public static class Admin_OpenapiopenAPIPlaceholderRead extends LinkedHashMap<String,Object> {
public Admin_OpenapiopenAPIPlaceholderRead withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapiopenAPIPlaceholderRead withConfig(java.util.Map<String,Object> value) { put("config",value);return this; }
public Admin_OpenapiopenAPIPlaceholderRead withProductEdition(String value) { put("product_edition",value);return this; }
public Admin_OpenapiopenAPIPlaceholderRead withPublicationId(String value) { put("publication_id",value);return this; }
public Admin_OpenapiopenAPIPlaceholderRead withPublishedAt(String value) { put("published_at",value);return this; }
public Admin_OpenapiopenAPIPlaceholderRead withRevision(Long value) { put("revision",value);return this; }
public Admin_OpenapiopenAPIPlaceholderRead withSection(String value) { put("section",value);return this; }
}
public static class Admin_OpenapiopenAPIPlaceholderWrite extends LinkedHashMap<String,Object> {
public Admin_OpenapiopenAPIPlaceholderWrite withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapiopenAPIPlaceholderWrite withConfig(java.util.Map<String,Object> value) { put("config",value);return this; }
public Admin_OpenapiopenAPIPlaceholderWrite withExpectedRevision(Long value) { put("expected_revision",value);return this; }
}
public static class Admin_OpenapiopenAPIPlaceholderPublication extends LinkedHashMap<String,Object> {
public Admin_OpenapiopenAPIPlaceholderPublication withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapiopenAPIPlaceholderPublication withConfig(java.util.Map<String,Object> value) { put("config",value);return this; }
public Admin_OpenapiopenAPIPlaceholderPublication withProductEdition(String value) { put("product_edition",value);return this; }
public Admin_OpenapiopenAPIPlaceholderPublication withPublicationId(String value) { put("publication_id",value);return this; }
public Admin_OpenapiopenAPIPlaceholderPublication withPublishedAt(String value) { put("published_at",value);return this; }
public Admin_OpenapiopenAPIPlaceholderPublication withRevision(Long value) { put("revision",value);return this; }
public Admin_OpenapiopenAPIPlaceholderPublication withSection(String value) { put("section",value);return this; }
public Admin_OpenapiopenAPIPlaceholderPublication withSuccess(Boolean value) { put("success",value);return this; }
}
public static class Admin_OpenapiopenAPILoginRead extends LinkedHashMap<String,Object> {
public Admin_OpenapiopenAPILoginRead withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapiopenAPILoginRead withConfig(java.util.Map<String,Object> value) { put("config",value);return this; }
public Admin_OpenapiopenAPILoginRead withProductEdition(String value) { put("product_edition",value);return this; }
public Admin_OpenapiopenAPILoginRead withPublicationId(String value) { put("publication_id",value);return this; }
public Admin_OpenapiopenAPILoginRead withPublishedAt(String value) { put("published_at",value);return this; }
public Admin_OpenapiopenAPILoginRead withRevision(Long value) { put("revision",value);return this; }
public Admin_OpenapiopenAPILoginRead withSection(String value) { put("section",value);return this; }
}
public static class Admin_OpenapiopenAPILoginWrite extends LinkedHashMap<String,Object> {
public Admin_OpenapiopenAPILoginWrite withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapiopenAPILoginWrite withConfig(java.util.Map<String,Object> value) { put("config",value);return this; }
public Admin_OpenapiopenAPILoginWrite withExpectedRevision(Long value) { put("expected_revision",value);return this; }
}
public static class Admin_OpenapiopenAPILoginPublication extends LinkedHashMap<String,Object> {
public Admin_OpenapiopenAPILoginPublication withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapiopenAPILoginPublication withConfig(java.util.Map<String,Object> value) { put("config",value);return this; }
public Admin_OpenapiopenAPILoginPublication withProductEdition(String value) { put("product_edition",value);return this; }
public Admin_OpenapiopenAPILoginPublication withPublicationId(String value) { put("publication_id",value);return this; }
public Admin_OpenapiopenAPILoginPublication withPublishedAt(String value) { put("published_at",value);return this; }
public Admin_OpenapiopenAPILoginPublication withRevision(Long value) { put("revision",value);return this; }
public Admin_OpenapiopenAPILoginPublication withSection(String value) { put("section",value);return this; }
public Admin_OpenapiopenAPILoginPublication withSuccess(Boolean value) { put("success",value);return this; }
}
public static class Admin_PersonalizationLoginBackgroundUploadSessionRequest extends LinkedHashMap<String,Object> {
public Admin_PersonalizationLoginBackgroundUploadSessionRequest withSchema(String value) { put("$schema",value);return this; }
public Admin_PersonalizationLoginBackgroundUploadSessionRequest withMediaType(String value) { put("media_type",value);return this; }
public Admin_PersonalizationLoginBackgroundUploadSessionRequest withSizeBytes(Long value) { put("size_bytes",value);return this; }
}
public static class Admin_PersonalizationLoginBackgroundUploadSessionResponse extends LinkedHashMap<String,Object> {
public Admin_PersonalizationLoginBackgroundUploadSessionResponse withSchema(String value) { put("$schema",value);return this; }
public Admin_PersonalizationLoginBackgroundUploadSessionResponse withMaxSizeBytes(Long value) { put("max_size_bytes",value);return this; }
public Admin_PersonalizationLoginBackgroundUploadSessionResponse withUploadHeaders(java.util.Map<String,Object> value) { put("upload_headers",value);return this; }
public Admin_PersonalizationLoginBackgroundUploadSessionResponse withUploadId(String value) { put("upload_id",value);return this; }
public Admin_PersonalizationLoginBackgroundUploadSessionResponse withUploadMethod(String value) { put("upload_method",value);return this; }
public Admin_PersonalizationLoginBackgroundUploadSessionResponse withUploadUrl(String value) { put("upload_url",value);return this; }
public Admin_PersonalizationLoginBackgroundUploadSessionResponse withUploadUrlExpiresAt(String value) { put("upload_url_expires_at",value);return this; }
}
public static class Admin_PersonalizationPolicyMatchResponse extends LinkedHashMap<String,Object> {
public Admin_PersonalizationPolicyMatchResponse withSchema(String value) { put("$schema",value);return this; }
public Admin_PersonalizationPolicyMatchResponse withGroupId(String value) { put("group_id",value);return this; }
public Admin_PersonalizationPolicyMatchResponse withName(String value) { put("name",value);return this; }
public Admin_PersonalizationPolicyMatchResponse withPriority(Long value) { put("priority",value);return this; }
public Admin_PersonalizationPolicyMatchResponse withRevision(Long value) { put("revision",value);return this; }
public Admin_PersonalizationPolicyMatchResponse withScope(Models.Admin_PersonalizationPolicyScope value) { put("scope",value);return this; }
}
public static class Admin_PersonalizationPolicyScope extends LinkedHashMap<String,Object> {
public Admin_PersonalizationPolicyScope withAllUsers(Boolean value) { put("all_users",value);return this; }
public Admin_PersonalizationPolicyScope withDepartmentIds(java.util.List<String> value) { put("department_ids",value);return this; }
public Admin_PersonalizationPolicyScope withUserGroupIds(java.util.List<String> value) { put("user_group_ids",value);return this; }
public Admin_PersonalizationPolicyScope withUserIds(java.util.List<String> value) { put("user_ids",value);return this; }
}
public static class Admin_PersonalizationPolicySnapshot extends LinkedHashMap<String,Object> {
public Admin_PersonalizationPolicySnapshot withSchema(String value) { put("$schema",value);return this; }
public Admin_PersonalizationPolicySnapshot withCanManage(Boolean value) { put("can_manage",value);return this; }
public Admin_PersonalizationPolicySnapshot withGroups(java.util.List<java.util.Map<String,Object>> value) { put("groups",value);return this; }
public Admin_PersonalizationPolicySnapshot withRevision(Long value) { put("revision",value);return this; }
}
public static class Admin_PersonalizationPolicyCreateRequest extends LinkedHashMap<String,Object> {
public Admin_PersonalizationPolicyCreateRequest withSchema(String value) { put("$schema",value);return this; }
public Admin_PersonalizationPolicyCreateRequest withEnabled(Boolean value) { put("enabled",value);return this; }
public Admin_PersonalizationPolicyCreateRequest withExpectedRevision(Long value) { put("expected_revision",value);return this; }
public Admin_PersonalizationPolicyCreateRequest withName(String value) { put("name",value);return this; }
public Admin_PersonalizationPolicyCreateRequest withPriority(Long value) { put("priority",value);return this; }
public Admin_PersonalizationPolicyCreateRequest withScope(Models.Admin_PersonalizationPolicyScope value) { put("scope",value);return this; }
public Admin_PersonalizationPolicyCreateRequest withSections(java.util.Map<String,Object> value) { put("sections",value);return this; }
}
public static class Admin_PersonalizationNavigationConsultation extends LinkedHashMap<String,Object> {
public Admin_PersonalizationNavigationConsultation withButtons(java.util.List<Models.Admin_PersonalizationConsultationButton> value) { put("buttons",value);return this; }
public Admin_PersonalizationNavigationConsultation withCopy(Models.Admin_PersonalizationConsultationCopy value) { put("copy",value);return this; }
public Admin_PersonalizationNavigationConsultation withCustomUrl(String value) { put("customUrl",value);return this; }
public Admin_PersonalizationNavigationConsultation withEnabled(Boolean value) { put("enabled",value);return this; }
public Admin_PersonalizationNavigationConsultation withMode(String value) { put("mode",value);return this; }
}
public static class Admin_PersonalizationConsultationButton extends LinkedHashMap<String,Object> {
public Admin_PersonalizationConsultationButton withCustomUrl(String value) { put("customUrl",value);return this; }
public Admin_PersonalizationConsultationButton withId(String value) { put("id",value);return this; }
public Admin_PersonalizationConsultationButton withMode(String value) { put("mode",value);return this; }
public Admin_PersonalizationConsultationButton withNameI18n(java.util.Map<String,Object> value) { put("nameI18n",value);return this; }
}
public static class Admin_PersonalizationConsultationCopy extends LinkedHashMap<String,Object> {
public Admin_PersonalizationConsultationCopy withButton(String value) { put("button",value);return this; }
public Admin_PersonalizationConsultationCopy withButtonI18n(java.util.Map<String,Object> value) { put("buttonI18n",value);return this; }
public Admin_PersonalizationConsultationCopy withDescription(String value) { put("description",value);return this; }
public Admin_PersonalizationConsultationCopy withDescriptionI18n(java.util.Map<String,Object> value) { put("descriptionI18n",value);return this; }
public Admin_PersonalizationConsultationCopy withTags(String value) { put("tags",value);return this; }
public Admin_PersonalizationConsultationCopy withTagsI18n(java.util.Map<String,Object> value) { put("tagsI18n",value);return this; }
public Admin_PersonalizationConsultationCopy withTitle(String value) { put("title",value);return this; }
public Admin_PersonalizationConsultationCopy withTitleI18n(java.util.Map<String,Object> value) { put("titleI18n",value);return this; }
}
public static class Admin_PersonalizationHelpNoticeSpan extends LinkedHashMap<String,Object> {
public Admin_PersonalizationHelpNoticeSpan withHref(String value) { put("href",value);return this; }
public Admin_PersonalizationHelpNoticeSpan withText(String value) { put("text",value);return this; }
}
public static class Admin_PersonalizationNavigationMenuItem extends LinkedHashMap<String,Object> {
public Admin_PersonalizationNavigationMenuItem withCustom(Boolean value) { put("custom",value);return this; }
public Admin_PersonalizationNavigationMenuItem withIcon(String value) { put("icon",value);return this; }
public Admin_PersonalizationNavigationMenuItem withId(String value) { put("id",value);return this; }
public Admin_PersonalizationNavigationMenuItem withMinDesktopVersion(String value) { put("minDesktopVersion",value);return this; }
public Admin_PersonalizationNavigationMenuItem withName(String value) { put("name",value);return this; }
public Admin_PersonalizationNavigationMenuItem withNameI18n(java.util.Map<String,Object> value) { put("nameI18n",value);return this; }
public Admin_PersonalizationNavigationMenuItem withOpenMode(String value) { put("openMode",value);return this; }
public Admin_PersonalizationNavigationMenuItem withUrl(String value) { put("url",value);return this; }
public Admin_PersonalizationNavigationMenuItem withVisible(Boolean value) { put("visible",value);return this; }
}
public static class Admin_PersonalizationPolicyChangeResponse extends LinkedHashMap<String,Object> {
public Admin_PersonalizationPolicyChangeResponse withSchema(String value) { put("$schema",value);return this; }
public Admin_PersonalizationPolicyChangeResponse withGroupId(String value) { put("group_id",value);return this; }
public Admin_PersonalizationPolicyChangeResponse withRevision(Long value) { put("revision",value);return this; }
}
public static class Admin_PersonalizationPolicyResponse extends LinkedHashMap<String,Object> {
public Admin_PersonalizationPolicyResponse withSchema(String value) { put("$schema",value);return this; }
public Admin_PersonalizationPolicyResponse withCanManage(Boolean value) { put("can_manage",value);return this; }
public Admin_PersonalizationPolicyResponse withGroup(Models.Admin_PersonalizationPolicyGroup value) { put("group",value);return this; }
public Admin_PersonalizationPolicyResponse withNavigationItems(java.util.List<Models.Admin_PersonalizationNavigationDefinition> value) { put("navigation_items",value);return this; }
public Admin_PersonalizationPolicyResponse withRevision(Long value) { put("revision",value);return this; }
}
public static class Admin_PersonalizationPolicyGroup extends LinkedHashMap<String,Object> {
public Admin_PersonalizationPolicyGroup withCreatedAt(String value) { put("created_at",value);return this; }
public Admin_PersonalizationPolicyGroup withCreatedBy(String value) { put("created_by",value);return this; }
public Admin_PersonalizationPolicyGroup withEnabled(Boolean value) { put("enabled",value);return this; }
public Admin_PersonalizationPolicyGroup withId(String value) { put("id",value);return this; }
public Admin_PersonalizationPolicyGroup withIsDefault(Boolean value) { put("is_default",value);return this; }
public Admin_PersonalizationPolicyGroup withName(String value) { put("name",value);return this; }
public Admin_PersonalizationPolicyGroup withPriority(Long value) { put("priority",value);return this; }
public Admin_PersonalizationPolicyGroup withScope(Models.Admin_PersonalizationPolicyScope value) { put("scope",value);return this; }
public Admin_PersonalizationPolicyGroup withSections(java.util.Map<String,Object> value) { put("sections",value);return this; }
public Admin_PersonalizationPolicyGroup withUpdatedAt(String value) { put("updated_at",value);return this; }
public Admin_PersonalizationPolicyGroup withUpdatedBy(String value) { put("updated_by",value);return this; }
}
public static class Admin_PersonalizationNavigationDefinition extends LinkedHashMap<String,Object> {
public Admin_PersonalizationNavigationDefinition withDefaultEnabled(Boolean value) { put("defaultEnabled",value);return this; }
public Admin_PersonalizationNavigationDefinition withIcon(String value) { put("icon",value);return this; }
public Admin_PersonalizationNavigationDefinition withId(String value) { put("id",value);return this; }
public Admin_PersonalizationNavigationDefinition withName(String value) { put("name",value);return this; }
public Admin_PersonalizationNavigationDefinition withNameI18n(java.util.Map<String,Object> value) { put("nameI18n",value);return this; }
}
public static class Admin_PersonalizationPolicyUpdateRequest extends LinkedHashMap<String,Object> {
public Admin_PersonalizationPolicyUpdateRequest withSchema(String value) { put("$schema",value);return this; }
public Admin_PersonalizationPolicyUpdateRequest withEnabled(Boolean value) { put("enabled",value);return this; }
public Admin_PersonalizationPolicyUpdateRequest withExpectedRevision(Long value) { put("expected_revision",value);return this; }
public Admin_PersonalizationPolicyUpdateRequest withName(String value) { put("name",value);return this; }
public Admin_PersonalizationPolicyUpdateRequest withPriority(Long value) { put("priority",value);return this; }
public Admin_PersonalizationPolicyUpdateRequest withScope(Models.Admin_PersonalizationPolicyScope value) { put("scope",value);return this; }
public Admin_PersonalizationPolicyUpdateRequest withSections(java.util.Map<String,Object> value) { put("sections",value);return this; }
}
public static class Admin_PersonalizationPolicyDeleteRequest extends LinkedHashMap<String,Object> {
public Admin_PersonalizationPolicyDeleteRequest withSchema(String value) { put("$schema",value);return this; }
public Admin_PersonalizationPolicyDeleteRequest withExpectedRevision(Long value) { put("expected_revision",value);return this; }
}
public static class Admin_PublicPolicyUploadInputBody extends LinkedHashMap<String,Object> {
public Admin_PublicPolicyUploadInputBody withSchema(String value) { put("$schema",value);return this; }
public Admin_PublicPolicyUploadInputBody withBundleType(String value) { put("bundle_type",value);return this; }
public Admin_PublicPolicyUploadInputBody withSizeBytes(Long value) { put("size_bytes",value);return this; }
}
public static class Admin_PersonalizationWebPluginBundleUploadSessionResponse extends LinkedHashMap<String,Object> {
public Admin_PersonalizationWebPluginBundleUploadSessionResponse withSchema(String value) { put("$schema",value);return this; }
public Admin_PersonalizationWebPluginBundleUploadSessionResponse withMaxSizeBytes(Long value) { put("max_size_bytes",value);return this; }
public Admin_PersonalizationWebPluginBundleUploadSessionResponse withUploadHeaders(java.util.Map<String,Object> value) { put("upload_headers",value);return this; }
public Admin_PersonalizationWebPluginBundleUploadSessionResponse withUploadId(String value) { put("upload_id",value);return this; }
public Admin_PersonalizationWebPluginBundleUploadSessionResponse withUploadMethod(String value) { put("upload_method",value);return this; }
public Admin_PersonalizationWebPluginBundleUploadSessionResponse withUploadUrl(String value) { put("upload_url",value);return this; }
public Admin_PersonalizationWebPluginBundleUploadSessionResponse withUploadUrlExpiresAt(String value) { put("upload_url_expires_at",value);return this; }
}
public static class Admin_PolicydeliveryListResponse extends LinkedHashMap<String,Object> {
public Admin_PolicydeliveryListResponse withSchema(String value) { put("$schema",value);return this; }
public Admin_PolicydeliveryListResponse withItems(java.util.List<Models.Admin_PolicydeliveryConfig> value) { put("items",value);return this; }
}
public static class Admin_PolicydeliveryConfig extends LinkedHashMap<String,Object> {
public Admin_PolicydeliveryConfig withSchema(String value) { put("$schema",value);return this; }
public Admin_PolicydeliveryConfig withAutoInstall(Boolean value) { put("auto_install",value);return this; }
public Admin_PolicydeliveryConfig withModifiedAt(String value) { put("modified_at",value);return this; }
public Admin_PolicydeliveryConfig withModifiedBy(String value) { put("modified_by",value);return this; }
public Admin_PolicydeliveryConfig withPolicyId(String value) { put("policy_id",value);return this; }
public Admin_PolicydeliveryConfig withPolicyType(String value) { put("policy_type",value);return this; }
public Admin_PolicydeliveryConfig withRevision(Long value) { put("revision",value);return this; }
}
public static class Admin_OpenapifacadePolicyDeliveryWrite extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadePolicyDeliveryWrite withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadePolicyDeliveryWrite withAutoInstall(Boolean value) { put("auto_install",value);return this; }
public Admin_OpenapifacadePolicyDeliveryWrite withExpectedRevision(Long value) { put("expected_revision",value);return this; }
public Admin_OpenapifacadePolicyDeliveryWrite withPolicyType(String value) { put("policy_type",value);return this; }
}
public static class Admin_OpenapifacadeQuotaBalance extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeQuotaBalance withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeQuotaBalance withDataAsOf(String value) { put("data_as_of",value);return this; }
public Admin_OpenapifacadeQuotaBalance withDataStatus(String value) { put("data_status",value);return this; }
public Admin_OpenapifacadeQuotaBalance withPeriodEndsAt(String value) { put("period_ends_at",value);return this; }
public Admin_OpenapifacadeQuotaBalance withRemainingQuota(Long value) { put("remaining_quota",value);return this; }
public Admin_OpenapifacadeQuotaBalance withTotalQuota(Long value) { put("total_quota",value);return this; }
public Admin_OpenapifacadeQuotaBalance withUnit(String value) { put("unit",value);return this; }
public Admin_OpenapifacadeQuotaBalance withUpdatedAt(String value) { put("updated_at",value);return this; }
public Admin_OpenapifacadeQuotaBalance withUsedQuota(Long value) { put("used_quota",value);return this; }
}
public static class Admin_OpenapifacadeQuotaPolicyList extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeQuotaPolicyList withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeQuotaPolicyList withItems(java.util.List<Models.Admin_OpenapifacadeQuotaPolicy> value) { put("items",value);return this; }
public Admin_OpenapifacadeQuotaPolicyList withPage(Long value) { put("page",value);return this; }
public Admin_OpenapifacadeQuotaPolicyList withPageSize(Long value) { put("page_size",value);return this; }
public Admin_OpenapifacadeQuotaPolicyList withTotalItems(Long value) { put("total_items",value);return this; }
}
public static class Admin_OpenapifacadeQuotaPolicy extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeQuotaPolicy withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeQuotaPolicy withCreatedAt(String value) { put("created_at",value);return this; }
public Admin_OpenapifacadeQuotaPolicy withDescription(String value) { put("description",value);return this; }
public Admin_OpenapifacadeQuotaPolicy withId(Long value) { put("id",value);return this; }
public Admin_OpenapifacadeQuotaPolicy withIsDefault(Boolean value) { put("is_default",value);return this; }
public Admin_OpenapifacadeQuotaPolicy withName(String value) { put("name",value);return this; }
public Admin_OpenapifacadeQuotaPolicy withPerUserLimit(Long value) { put("per_user_limit",value);return this; }
public Admin_OpenapifacadeQuotaPolicy withPriority(Long value) { put("priority",value);return this; }
public Admin_OpenapifacadeQuotaPolicy withScopes(java.util.List<Models.Admin_OpenapifacadeQuotaPolicyScope> value) { put("scopes",value);return this; }
public Admin_OpenapifacadeQuotaPolicy withStatus(String value) { put("status",value);return this; }
public Admin_OpenapifacadeQuotaPolicy withUpdatedAt(String value) { put("updated_at",value);return this; }
}
public static class Admin_OpenapifacadeQuotaPolicyScope extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeQuotaPolicyScope withId(String value) { put("id",value);return this; }
public Admin_OpenapifacadeQuotaPolicyScope withType(String value) { put("type",value);return this; }
}
public static class Admin_OpenapifacadeQuotaPolicyCreate extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeQuotaPolicyCreate withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeQuotaPolicyCreate withDescription(String value) { put("description",value);return this; }
public Admin_OpenapifacadeQuotaPolicyCreate withName(String value) { put("name",value);return this; }
public Admin_OpenapifacadeQuotaPolicyCreate withPerUserLimit(Long value) { put("per_user_limit",value);return this; }
public Admin_OpenapifacadeQuotaPolicyCreate withPriority(Long value) { put("priority",value);return this; }
public Admin_OpenapifacadeQuotaPolicyCreate withScopes(java.util.List<Models.Admin_OpenapifacadeQuotaPolicyScope> value) { put("scopes",value);return this; }
}
public static class Admin_OpenapifacadeQuotaPolicyPatch extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeQuotaPolicyPatch withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeQuotaPolicyPatch withDescription(String value) { put("description",value);return this; }
public Admin_OpenapifacadeQuotaPolicyPatch withName(String value) { put("name",value);return this; }
public Admin_OpenapifacadeQuotaPolicyPatch withPerUserLimit(Long value) { put("per_user_limit",value);return this; }
public Admin_OpenapifacadeQuotaPolicyPatch withPriority(Long value) { put("priority",value);return this; }
public Admin_OpenapifacadeQuotaPolicyPatch withScopes(java.util.List<Models.Admin_OpenapifacadeQuotaPolicyScope> value) { put("scopes",value);return this; }
}
public static class Admin_OpenapifacadeUserQuotaBatchRequest extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeUserQuotaBatchRequest withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeUserQuotaBatchRequest withUserIds(java.util.List<String> value) { put("user_ids",value);return this; }
}
public static class Admin_OpenapifacadeUserQuotaBatchResponse extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeUserQuotaBatchResponse withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeUserQuotaBatchResponse withItems(java.util.List<Models.Admin_OpenapifacadeUserQuotaBatchItem> value) { put("items",value);return this; }
}
public static class Admin_OpenapifacadeUserQuotaBatchItem extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeUserQuotaBatchItem withConfiguredQuota(Models.Admin_OpenapifacadeConfiguredUserQuota value) { put("configured_quota",value);return this; }
public Admin_OpenapifacadeUserQuotaBatchItem withErrorCode(String value) { put("error_code",value);return this; }
public Admin_OpenapifacadeUserQuotaBatchItem withUserId(String value) { put("user_id",value);return this; }
}
public static class Admin_OpenapifacadeResourceUploadCreate extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeResourceUploadCreate withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeResourceUploadCreate withMediaType(String value) { put("media_type",value);return this; }
public Admin_OpenapifacadeResourceUploadCreate withResourceType(String value) { put("resource_type",value);return this; }
public Admin_OpenapifacadeResourceUploadCreate withSizeBytes(Long value) { put("size_bytes",value);return this; }
public Admin_OpenapifacadeResourceUploadCreate withUploadKind(String value) { put("upload_kind",value);return this; }
}
public static class Admin_OpenapifacadeResourceUploadResponse extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeResourceUploadResponse withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeResourceUploadResponse withAssetUrl(String value) { put("asset_url",value);return this; }
public Admin_OpenapifacadeResourceUploadResponse withCreatedAt(String value) { put("created_at",value);return this; }
public Admin_OpenapifacadeResourceUploadResponse withErrorCode(String value) { put("error_code",value);return this; }
public Admin_OpenapifacadeResourceUploadResponse withExpectedSha256(String value) { put("expected_sha256",value);return this; }
public Admin_OpenapifacadeResourceUploadResponse withExpiresAt(String value) { put("expires_at",value);return this; }
public Admin_OpenapifacadeResourceUploadResponse withMaxSizeBytes(Long value) { put("max_size_bytes",value);return this; }
public Admin_OpenapifacadeResourceUploadResponse withMediaType(String value) { put("media_type",value);return this; }
public Admin_OpenapifacadeResourceUploadResponse withResourceType(String value) { put("resource_type",value);return this; }
public Admin_OpenapifacadeResourceUploadResponse withSizeBytes(Long value) { put("size_bytes",value);return this; }
public Admin_OpenapifacadeResourceUploadResponse withStatus(String value) { put("status",value);return this; }
public Admin_OpenapifacadeResourceUploadResponse withUpdatedAt(String value) { put("updated_at",value);return this; }
public Admin_OpenapifacadeResourceUploadResponse withUploadHeaders(java.util.Map<String,Object> value) { put("upload_headers",value);return this; }
public Admin_OpenapifacadeResourceUploadResponse withUploadId(String value) { put("upload_id",value);return this; }
public Admin_OpenapifacadeResourceUploadResponse withUploadKind(String value) { put("upload_kind",value);return this; }
public Admin_OpenapifacadeResourceUploadResponse withUploadMethod(String value) { put("upload_method",value);return this; }
public Admin_OpenapifacadeResourceUploadResponse withUploadUrl(String value) { put("upload_url",value);return this; }
public Admin_OpenapifacadeResourceUploadResponse withUploadUrlExpiresAt(String value) { put("upload_url_expires_at",value);return this; }
}
public static class Admin_OpenapifacadeResourceUploadComplete extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeResourceUploadComplete withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeResourceUploadComplete withSha256(String value) { put("sha256",value);return this; }
public Admin_OpenapifacadeResourceUploadComplete withSizeBytes(Long value) { put("size_bytes",value);return this; }
}
public static class Admin_OpenapifacadeSeatRequestList extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeSeatRequestList withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeSeatRequestList withItems(java.util.List<Models.Admin_OpenapifacadeSeatRequest> value) { put("items",value);return this; }
public Admin_OpenapifacadeSeatRequestList withPage(Long value) { put("page",value);return this; }
public Admin_OpenapifacadeSeatRequestList withPageSize(Long value) { put("page_size",value);return this; }
public Admin_OpenapifacadeSeatRequestList withTotalItems(Long value) { put("total_items",value);return this; }
public Admin_OpenapifacadeSeatRequestList withTotalPages(Long value) { put("total_pages",value);return this; }
}
public static class Admin_OpenapifacadeSeatRequest extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeSeatRequest withAccountStatus(String value) { put("account_status",value);return this; }
public Admin_OpenapifacadeSeatRequest withDepartmentId(String value) { put("department_id",value);return this; }
public Admin_OpenapifacadeSeatRequest withDepartmentName(String value) { put("department_name",value);return this; }
public Admin_OpenapifacadeSeatRequest withEmail(String value) { put("email",value);return this; }
public Admin_OpenapifacadeSeatRequest withId(String value) { put("id",value);return this; }
public Admin_OpenapifacadeSeatRequest withName(String value) { put("name",value);return this; }
public Admin_OpenapifacadeSeatRequest withRequestedAt(String value) { put("requested_at",value);return this; }
public Admin_OpenapifacadeSeatRequest withReviewedAt(String value) { put("reviewed_at",value);return this; }
public Admin_OpenapifacadeSeatRequest withSeatStatus(String value) { put("seat_status",value);return this; }
public Admin_OpenapifacadeSeatRequest withStatus(String value) { put("status",value);return this; }
public Admin_OpenapifacadeSeatRequest withUserId(String value) { put("user_id",value);return this; }
}
public static class Admin_OpenapiuserSeatCommittedError extends LinkedHashMap<String,Object> {
public Admin_OpenapiuserSeatCommittedError withCode(String value) { put("code",value);return this; }
public Admin_OpenapiuserSeatCommittedError withDetail(String value) { put("detail",value);return this; }
public Admin_OpenapiuserSeatCommittedError withDetails(Models.Admin_OpenapiuserCommittedDetails value) { put("details",value);return this; }
public Admin_OpenapiuserSeatCommittedError withError(String value) { put("error",value);return this; }
}
public static class Admin_OpenapifacadeSeatBalance extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeSeatBalance withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeSeatBalance withAssignedSeats(Long value) { put("assigned_seats",value);return this; }
public Admin_OpenapifacadeSeatBalance withAvailableSeats(Long value) { put("available_seats",value);return this; }
public Admin_OpenapifacadeSeatBalance withDataAsOf(String value) { put("data_as_of",value);return this; }
public Admin_OpenapifacadeSeatBalance withDataStatus(String value) { put("data_status",value);return this; }
public Admin_OpenapifacadeSeatBalance withTotalSeats(Long value) { put("total_seats",value);return this; }
public Admin_OpenapifacadeSeatBalance withUpdatedAt(String value) { put("updated_at",value);return this; }
}
public static class Admin_OpenapifacadeSensitiveWordLibraryList extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeSensitiveWordLibraryList withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeSensitiveWordLibraryList withItems(java.util.List<Models.Admin_OpenapifacadeSensitiveWordLibrary> value) { put("items",value);return this; }
public Admin_OpenapifacadeSensitiveWordLibraryList withPage(Long value) { put("page",value);return this; }
public Admin_OpenapifacadeSensitiveWordLibraryList withPageSize(Long value) { put("page_size",value);return this; }
public Admin_OpenapifacadeSensitiveWordLibraryList withTotalItems(Long value) { put("total_items",value);return this; }
public Admin_OpenapifacadeSensitiveWordLibraryList withTotalPages(Long value) { put("total_pages",value);return this; }
}
public static class Admin_OpenapifacadeSensitiveWordLibrary extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeSensitiveWordLibrary withCreatedAt(String value) { put("created_at",value);return this; }
public Admin_OpenapifacadeSensitiveWordLibrary withDescription(String value) { put("description",value);return this; }
public Admin_OpenapifacadeSensitiveWordLibrary withEnabled(Boolean value) { put("enabled",value);return this; }
public Admin_OpenapifacadeSensitiveWordLibrary withId(String value) { put("id",value);return this; }
public Admin_OpenapifacadeSensitiveWordLibrary withKeywordCount(Long value) { put("keyword_count",value);return this; }
public Admin_OpenapifacadeSensitiveWordLibrary withKeywords(java.util.List<String> value) { put("keywords",value);return this; }
public Admin_OpenapifacadeSensitiveWordLibrary withMatchedKeywords(java.util.List<String> value) { put("matched_keywords",value);return this; }
public Admin_OpenapifacadeSensitiveWordLibrary withName(String value) { put("name",value);return this; }
public Admin_OpenapifacadeSensitiveWordLibrary withUpdatedAt(String value) { put("updated_at",value);return this; }
}
public static class Admin_OpenapifacadeSensitiveWordLibraryCreate extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeSensitiveWordLibraryCreate withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeSensitiveWordLibraryCreate withDescription(String value) { put("description",value);return this; }
public Admin_OpenapifacadeSensitiveWordLibraryCreate withEnabled(Boolean value) { put("enabled",value);return this; }
public Admin_OpenapifacadeSensitiveWordLibraryCreate withKeywords(java.util.List<String> value) { put("keywords",value);return this; }
public Admin_OpenapifacadeSensitiveWordLibraryCreate withName(String value) { put("name",value);return this; }
}
public static class Admin_OpenapifacadeSensitiveWordLibraryResponse extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeSensitiveWordLibraryResponse withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeSensitiveWordLibraryResponse withCreatedAt(String value) { put("created_at",value);return this; }
public Admin_OpenapifacadeSensitiveWordLibraryResponse withDescription(String value) { put("description",value);return this; }
public Admin_OpenapifacadeSensitiveWordLibraryResponse withEnabled(Boolean value) { put("enabled",value);return this; }
public Admin_OpenapifacadeSensitiveWordLibraryResponse withId(String value) { put("id",value);return this; }
public Admin_OpenapifacadeSensitiveWordLibraryResponse withKeywords(java.util.List<String> value) { put("keywords",value);return this; }
public Admin_OpenapifacadeSensitiveWordLibraryResponse withName(String value) { put("name",value);return this; }
public Admin_OpenapifacadeSensitiveWordLibraryResponse withUpdatedAt(String value) { put("updated_at",value);return this; }
}
public static class Admin_SensitivewordTestRequest extends LinkedHashMap<String,Object> {
public Admin_SensitivewordTestRequest withSchema(String value) { put("$schema",value);return this; }
public Admin_SensitivewordTestRequest withText(String value) { put("text",value);return this; }
}
public static class Admin_SensitivewordTestResponse extends LinkedHashMap<String,Object> {
public Admin_SensitivewordTestResponse withSchema(String value) { put("$schema",value);return this; }
public Admin_SensitivewordTestResponse withBlocked(Boolean value) { put("blocked",value);return this; }
public Admin_SensitivewordTestResponse withMatchedLibraries(java.util.List<Models.Admin_SensitivewordMatchedLibrary> value) { put("matched_libraries",value);return this; }
}
public static class Admin_SensitivewordMatchedLibrary extends LinkedHashMap<String,Object> {
public Admin_SensitivewordMatchedLibrary withId(String value) { put("id",value);return this; }
public Admin_SensitivewordMatchedLibrary withName(String value) { put("name",value);return this; }
}
public static class Admin_OpenapifacadeSensitiveWordLibraryUpdate extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeSensitiveWordLibraryUpdate withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeSensitiveWordLibraryUpdate withDescription(String value) { put("description",value);return this; }
public Admin_OpenapifacadeSensitiveWordLibraryUpdate withEnabled(Boolean value) { put("enabled",value);return this; }
public Admin_OpenapifacadeSensitiveWordLibraryUpdate withKeywords(java.util.List<String> value) { put("keywords",value);return this; }
public Admin_OpenapifacadeSensitiveWordLibraryUpdate withName(String value) { put("name",value);return this; }
}
public static class Admin_OpenapifacadeSkillList extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeSkillList withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeSkillList withItems(java.util.List<Models.Admin_OpenapifacadeSkill> value) { put("items",value);return this; }
public Admin_OpenapifacadeSkillList withNextCursor(String value) { put("next_cursor",value);return this; }
public Admin_OpenapifacadeSkillList withPage(Long value) { put("page",value);return this; }
public Admin_OpenapifacadeSkillList withPageSize(Long value) { put("page_size",value);return this; }
public Admin_OpenapifacadeSkillList withTotalPages(Long value) { put("total_pages",value);return this; }
public Admin_OpenapifacadeSkillList withTotalRows(Long value) { put("total_rows",value);return this; }
}
public static class Admin_OpenapifacadeSkill extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeSkill withClients(java.util.List<String> value) { put("clients",value);return this; }
public Admin_OpenapifacadeSkill withCreatedAt(String value) { put("created_at",value);return this; }
public Admin_OpenapifacadeSkill withCreatedBy(String value) { put("created_by",value);return this; }
public Admin_OpenapifacadeSkill withCreatedByEmail(String value) { put("created_by_email",value);return this; }
public Admin_OpenapifacadeSkill withCreatedByName(String value) { put("created_by_name",value);return this; }
public Admin_OpenapifacadeSkill withDescription(String value) { put("description",value);return this; }
public Admin_OpenapifacadeSkill withDescriptionCn(String value) { put("description_cn",value);return this; }
public Admin_OpenapifacadeSkill withHasPackage(Boolean value) { put("has_package",value);return this; }
public Admin_OpenapifacadeSkill withIconUrl(String value) { put("icon_url",value);return this; }
public Admin_OpenapifacadeSkill withId(String value) { put("id",value);return this; }
public Admin_OpenapifacadeSkill withName(String value) { put("name",value);return this; }
public Admin_OpenapifacadeSkill withNameCn(String value) { put("name_cn",value);return this; }
public Admin_OpenapifacadeSkill withNameEn(String value) { put("name_en",value);return this; }
public Admin_OpenapifacadeSkill withOrigin(String value) { put("origin",value);return this; }
public Admin_OpenapifacadeSkill withRevision(Long value) { put("revision",value);return this; }
public Admin_OpenapifacadeSkill withSourceType(String value) { put("source_type",value);return this; }
public Admin_OpenapifacadeSkill withStatus(String value) { put("status",value);return this; }
public Admin_OpenapifacadeSkill withUpdatedAt(String value) { put("updated_at",value);return this; }
public Admin_OpenapifacadeSkill withUpdatedBy(String value) { put("updated_by",value);return this; }
public Admin_OpenapifacadeSkill withUpdatedByEmail(String value) { put("updated_by_email",value);return this; }
public Admin_OpenapifacadeSkill withUpdatedByName(String value) { put("updated_by_name",value);return this; }
public Admin_OpenapifacadeSkill withVersion(String value) { put("version",value);return this; }
}
public static class Admin_OpenapifacadeSkillCreate extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeSkillCreate withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeSkillCreate withCategoryId(String value) { put("category_id",value);return this; }
public Admin_OpenapifacadeSkillCreate withClients(java.util.List<String> value) { put("clients",value);return this; }
public Admin_OpenapifacadeSkillCreate withDescription(String value) { put("description",value);return this; }
public Admin_OpenapifacadeSkillCreate withDescriptionCn(String value) { put("description_cn",value);return this; }
public Admin_OpenapifacadeSkillCreate withIconUploadId(String value) { put("icon_upload_id",value);return this; }
public Admin_OpenapifacadeSkillCreate withIconUrl(String value) { put("icon_url",value);return this; }
public Admin_OpenapifacadeSkillCreate withName(String value) { put("name",value);return this; }
public Admin_OpenapifacadeSkillCreate withNameCn(String value) { put("name_cn",value);return this; }
public Admin_OpenapifacadeSkillCreate withNameEn(String value) { put("name_en",value);return this; }
public Admin_OpenapifacadeSkillCreate withStatus(String value) { put("status",value);return this; }
public Admin_OpenapifacadeSkillCreate withUploadId(String value) { put("upload_id",value);return this; }
public Admin_OpenapifacadeSkillCreate withVersion(String value) { put("version",value);return this; }
}
public static class Admin_OpenapifacadeSkillResponse extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeSkillResponse withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeSkillResponse withClients(java.util.List<String> value) { put("clients",value);return this; }
public Admin_OpenapifacadeSkillResponse withCreatedAt(String value) { put("created_at",value);return this; }
public Admin_OpenapifacadeSkillResponse withDescription(String value) { put("description",value);return this; }
public Admin_OpenapifacadeSkillResponse withDescriptionCn(String value) { put("description_cn",value);return this; }
public Admin_OpenapifacadeSkillResponse withHasPackage(Boolean value) { put("has_package",value);return this; }
public Admin_OpenapifacadeSkillResponse withIconUrl(String value) { put("icon_url",value);return this; }
public Admin_OpenapifacadeSkillResponse withId(String value) { put("id",value);return this; }
public Admin_OpenapifacadeSkillResponse withName(String value) { put("name",value);return this; }
public Admin_OpenapifacadeSkillResponse withNameCn(String value) { put("name_cn",value);return this; }
public Admin_OpenapifacadeSkillResponse withNameEn(String value) { put("name_en",value);return this; }
public Admin_OpenapifacadeSkillResponse withOrigin(String value) { put("origin",value);return this; }
public Admin_OpenapifacadeSkillResponse withReadmeContent(String value) { put("readme_content",value);return this; }
public Admin_OpenapifacadeSkillResponse withRevision(Long value) { put("revision",value);return this; }
public Admin_OpenapifacadeSkillResponse withSourceType(String value) { put("source_type",value);return this; }
public Admin_OpenapifacadeSkillResponse withStatus(String value) { put("status",value);return this; }
public Admin_OpenapifacadeSkillResponse withUpdatedAt(String value) { put("updated_at",value);return this; }
public Admin_OpenapifacadeSkillResponse withVersion(String value) { put("version",value);return this; }
}
public static class Admin_OpenapifacadeSkillUpdate extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeSkillUpdate withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeSkillUpdate withCategoryId(String value) { put("category_id",value);return this; }
public Admin_OpenapifacadeSkillUpdate withClearCategory(Boolean value) { put("clear_category",value);return this; }
public Admin_OpenapifacadeSkillUpdate withClients(java.util.List<String> value) { put("clients",value);return this; }
public Admin_OpenapifacadeSkillUpdate withDescription(String value) { put("description",value);return this; }
public Admin_OpenapifacadeSkillUpdate withDescriptionCn(String value) { put("description_cn",value);return this; }
public Admin_OpenapifacadeSkillUpdate withExpectedMarketItemRevision(Long value) { put("expected_market_item_revision",value);return this; }
public Admin_OpenapifacadeSkillUpdate withExpectedRevision(Long value) { put("expected_revision",value);return this; }
public Admin_OpenapifacadeSkillUpdate withIconUploadId(String value) { put("icon_upload_id",value);return this; }
public Admin_OpenapifacadeSkillUpdate withIconUrl(String value) { put("icon_url",value);return this; }
public Admin_OpenapifacadeSkillUpdate withNameCn(String value) { put("name_cn",value);return this; }
public Admin_OpenapifacadeSkillUpdate withNameEn(String value) { put("name_en",value);return this; }
public Admin_OpenapifacadeSkillUpdate withStatus(String value) { put("status",value);return this; }
public Admin_OpenapifacadeSkillUpdate withUploadId(String value) { put("upload_id",value);return this; }
public Admin_OpenapifacadeSkillUpdate withVersion(String value) { put("version",value);return this; }
}
public static class Admin_OpenapifacadeTrustedDevicePolicyList extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeTrustedDevicePolicyList withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeTrustedDevicePolicyList withItems(java.util.List<Models.Admin_OpenapifacadeTrustedDevicePolicyResponse> value) { put("items",value);return this; }
public Admin_OpenapifacadeTrustedDevicePolicyList withPage(Long value) { put("page",value);return this; }
public Admin_OpenapifacadeTrustedDevicePolicyList withPageSize(Long value) { put("page_size",value);return this; }
public Admin_OpenapifacadeTrustedDevicePolicyList withTotal(Long value) { put("total",value);return this; }
}
public static class Admin_OpenapifacadeTrustedDevicePolicyResponse extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeTrustedDevicePolicyResponse withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeTrustedDevicePolicyResponse withAllowTrustRequests(Boolean value) { put("allow_trust_requests",value);return this; }
public Admin_OpenapifacadeTrustedDevicePolicyResponse withCreatedAt(String value) { put("created_at",value);return this; }
public Admin_OpenapifacadeTrustedDevicePolicyResponse withCreatedBy(String value) { put("created_by",value);return this; }
public Admin_OpenapifacadeTrustedDevicePolicyResponse withCreatedByEmail(String value) { put("created_by_email",value);return this; }
public Admin_OpenapifacadeTrustedDevicePolicyResponse withCreatedByName(String value) { put("created_by_name",value);return this; }
public Admin_OpenapifacadeTrustedDevicePolicyResponse withDescription(String value) { put("description",value);return this; }
public Admin_OpenapifacadeTrustedDevicePolicyResponse withFirstDeviceAutoTrust(Boolean value) { put("first_device_auto_trust",value);return this; }
public Admin_OpenapifacadeTrustedDevicePolicyResponse withId(String value) { put("id",value);return this; }
public Admin_OpenapifacadeTrustedDevicePolicyResponse withIsDefault(Boolean value) { put("is_default",value);return this; }
public Admin_OpenapifacadeTrustedDevicePolicyResponse withName(String value) { put("name",value);return this; }
public Admin_OpenapifacadeTrustedDevicePolicyResponse withPriority(Long value) { put("priority",value);return this; }
public Admin_OpenapifacadeTrustedDevicePolicyResponse withScopeType(String value) { put("scope_type",value);return this; }
public Admin_OpenapifacadeTrustedDevicePolicyResponse withSubjects(java.util.List<Models.Admin_OpenapifacadeScopeSubject> value) { put("subjects",value);return this; }
public Admin_OpenapifacadeTrustedDevicePolicyResponse withUpdatedAt(String value) { put("updated_at",value);return this; }
public Admin_OpenapifacadeTrustedDevicePolicyResponse withUpdatedBy(String value) { put("updated_by",value);return this; }
public Admin_OpenapifacadeTrustedDevicePolicyResponse withUpdatedByEmail(String value) { put("updated_by_email",value);return this; }
public Admin_OpenapifacadeTrustedDevicePolicyResponse withUpdatedByName(String value) { put("updated_by_name",value);return this; }
public Admin_OpenapifacadeTrustedDevicePolicyResponse withValidationEnabled(Boolean value) { put("validation_enabled",value);return this; }
public Admin_OpenapifacadeTrustedDevicePolicyResponse withVersion(Long value) { put("version",value);return this; }
}
public static class Admin_OpenapifacadeTrustedDevicePolicyCreate extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeTrustedDevicePolicyCreate withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeTrustedDevicePolicyCreate withAllowTrustRequests(Boolean value) { put("allow_trust_requests",value);return this; }
public Admin_OpenapifacadeTrustedDevicePolicyCreate withDescription(String value) { put("description",value);return this; }
public Admin_OpenapifacadeTrustedDevicePolicyCreate withFirstDeviceAutoTrust(Boolean value) { put("first_device_auto_trust",value);return this; }
public Admin_OpenapifacadeTrustedDevicePolicyCreate withName(String value) { put("name",value);return this; }
public Admin_OpenapifacadeTrustedDevicePolicyCreate withPriority(Long value) { put("priority",value);return this; }
public Admin_OpenapifacadeTrustedDevicePolicyCreate withScopeType(String value) { put("scope_type",value);return this; }
public Admin_OpenapifacadeTrustedDevicePolicyCreate withSubjects(java.util.List<Models.Admin_OpenapifacadeScopeSubject> value) { put("subjects",value);return this; }
public Admin_OpenapifacadeTrustedDevicePolicyCreate withValidationEnabled(Boolean value) { put("validation_enabled",value);return this; }
}
public static class Admin_OpenapifacadeTrustedDevicePolicyEvaluation extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeTrustedDevicePolicyEvaluation withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeTrustedDevicePolicyEvaluation withUserId(String value) { put("user_id",value);return this; }
}
public static class Admin_OpenapifacadeTrustedDevicePolicyEvaluationResponse extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeTrustedDevicePolicyEvaluationResponse withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeTrustedDevicePolicyEvaluationResponse withPolicy(Models.Admin_OpenapifacadeTrustedDevicePolicyResponse value) { put("policy",value);return this; }
public Admin_OpenapifacadeTrustedDevicePolicyEvaluationResponse withUserId(String value) { put("user_id",value);return this; }
}
public static class Admin_OpenapifacadeTrustedDevicePolicyUpdate extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeTrustedDevicePolicyUpdate withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeTrustedDevicePolicyUpdate withAllowTrustRequests(Boolean value) { put("allow_trust_requests",value);return this; }
public Admin_OpenapifacadeTrustedDevicePolicyUpdate withDescription(String value) { put("description",value);return this; }
public Admin_OpenapifacadeTrustedDevicePolicyUpdate withFirstDeviceAutoTrust(Boolean value) { put("first_device_auto_trust",value);return this; }
public Admin_OpenapifacadeTrustedDevicePolicyUpdate withName(String value) { put("name",value);return this; }
public Admin_OpenapifacadeTrustedDevicePolicyUpdate withPriority(Long value) { put("priority",value);return this; }
public Admin_OpenapifacadeTrustedDevicePolicyUpdate withScopeType(String value) { put("scope_type",value);return this; }
public Admin_OpenapifacadeTrustedDevicePolicyUpdate withSubjects(java.util.List<Models.Admin_OpenapifacadeScopeSubject> value) { put("subjects",value);return this; }
public Admin_OpenapifacadeTrustedDevicePolicyUpdate withValidationEnabled(Boolean value) { put("validation_enabled",value);return this; }
public Admin_OpenapifacadeTrustedDevicePolicyUpdate withVersion(Long value) { put("version",value);return this; }
}
public static class Admin_OpenapifacadeTrustedDeviceTrustRequestListResponse extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeTrustedDeviceTrustRequestListResponse withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeTrustedDeviceTrustRequestListResponse withCounts(Models.Admin_OpenapifacadeTrustedDeviceTrustRequestCounts value) { put("counts",value);return this; }
public Admin_OpenapifacadeTrustedDeviceTrustRequestListResponse withItems(java.util.List<Models.Admin_OpenapifacadeTrustedDeviceTrustRequestResponse> value) { put("items",value);return this; }
public Admin_OpenapifacadeTrustedDeviceTrustRequestListResponse withPage(Long value) { put("page",value);return this; }
public Admin_OpenapifacadeTrustedDeviceTrustRequestListResponse withPageSize(Long value) { put("page_size",value);return this; }
public Admin_OpenapifacadeTrustedDeviceTrustRequestListResponse withTotal(Long value) { put("total",value);return this; }
}
public static class Admin_OpenapifacadeTrustedDeviceTrustRequestCounts extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeTrustedDeviceTrustRequestCounts withApproved(Long value) { put("approved",value);return this; }
public Admin_OpenapifacadeTrustedDeviceTrustRequestCounts withPending(Long value) { put("pending",value);return this; }
public Admin_OpenapifacadeTrustedDeviceTrustRequestCounts withRejected(Long value) { put("rejected",value);return this; }
}
public static class Admin_OpenapifacadeTrustedDeviceTrustRequestResponse extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeTrustedDeviceTrustRequestResponse withCreatedAt(String value) { put("created_at",value);return this; }
public Admin_OpenapifacadeTrustedDeviceTrustRequestResponse withDevice(Models.Admin_OpenapifacadeTrustedDeviceAccessDecisionRequest value) { put("device",value);return this; }
public Admin_OpenapifacadeTrustedDeviceTrustRequestResponse withId(String value) { put("id",value);return this; }
public Admin_OpenapifacadeTrustedDeviceTrustRequestResponse withLocked(Boolean value) { put("locked",value);return this; }
public Admin_OpenapifacadeTrustedDeviceTrustRequestResponse withReason(String value) { put("reason",value);return this; }
public Admin_OpenapifacadeTrustedDeviceTrustRequestResponse withReviewComment(String value) { put("review_comment",value);return this; }
public Admin_OpenapifacadeTrustedDeviceTrustRequestResponse withReviewedAt(String value) { put("reviewed_at",value);return this; }
public Admin_OpenapifacadeTrustedDeviceTrustRequestResponse withReviewedBy(String value) { put("reviewed_by",value);return this; }
public Admin_OpenapifacadeTrustedDeviceTrustRequestResponse withReviewedByEmail(String value) { put("reviewed_by_email",value);return this; }
public Admin_OpenapifacadeTrustedDeviceTrustRequestResponse withReviewedByName(String value) { put("reviewed_by_name",value);return this; }
public Admin_OpenapifacadeTrustedDeviceTrustRequestResponse withStatus(String value) { put("status",value);return this; }
public Admin_OpenapifacadeTrustedDeviceTrustRequestResponse withTrustedDeviceCount(Long value) { put("trusted_device_count",value);return this; }
public Admin_OpenapifacadeTrustedDeviceTrustRequestResponse withUser(Models.Admin_OpenapifacadeTrustedDeviceUserSnapshot value) { put("user",value);return this; }
public Admin_OpenapifacadeTrustedDeviceTrustRequestResponse withVersion(Long value) { put("version",value);return this; }
}
public static class Admin_OpenapifacadeTrustedDeviceAccessDecisionRequest extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeTrustedDeviceAccessDecisionRequest withClientDeviceId(String value) { put("client_device_id",value);return this; }
public Admin_OpenapifacadeTrustedDeviceAccessDecisionRequest withDeviceName(String value) { put("device_name",value);return this; }
public Admin_OpenapifacadeTrustedDeviceAccessDecisionRequest withLoginUsername(String value) { put("login_username",value);return this; }
public Admin_OpenapifacadeTrustedDeviceAccessDecisionRequest withMacAddress(String value) { put("mac_address",value);return this; }
public Admin_OpenapifacadeTrustedDeviceAccessDecisionRequest withModel(String value) { put("model",value);return this; }
public Admin_OpenapifacadeTrustedDeviceAccessDecisionRequest withOperatingSystem(String value) { put("operating_system",value);return this; }
public Admin_OpenapifacadeTrustedDeviceAccessDecisionRequest withSerialNumber(String value) { put("serial_number",value);return this; }
}
public static class Admin_OpenapifacadeTrustedDeviceUserSnapshot extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeTrustedDeviceUserSnapshot withDepartmentId(String value) { put("department_id",value);return this; }
public Admin_OpenapifacadeTrustedDeviceUserSnapshot withDepartmentName(String value) { put("department_name",value);return this; }
public Admin_OpenapifacadeTrustedDeviceUserSnapshot withDepartmentPath(String value) { put("department_path",value);return this; }
public Admin_OpenapifacadeTrustedDeviceUserSnapshot withDepartments(java.util.List<Models.Admin_OpenapifacadeTrustedDeviceDepartmentSnapshot> value) { put("departments",value);return this; }
public Admin_OpenapifacadeTrustedDeviceUserSnapshot withEmail(String value) { put("email",value);return this; }
public Admin_OpenapifacadeTrustedDeviceUserSnapshot withEmployeeNo(String value) { put("employee_no",value);return this; }
public Admin_OpenapifacadeTrustedDeviceUserSnapshot withOrgId(String value) { put("org_id",value);return this; }
public Admin_OpenapifacadeTrustedDeviceUserSnapshot withUserId(String value) { put("user_id",value);return this; }
public Admin_OpenapifacadeTrustedDeviceUserSnapshot withUserName(String value) { put("user_name",value);return this; }
}
public static class Admin_OpenapifacadeTrustedDeviceTrustRequestReview extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeTrustedDeviceTrustRequestReview withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeTrustedDeviceTrustRequestReview withComment(String value) { put("comment",value);return this; }
public Admin_OpenapifacadeTrustedDeviceTrustRequestReview withIds(java.util.List<String> value) { put("ids",value);return this; }
public Admin_OpenapifacadeTrustedDeviceTrustRequestReview withStatus(String value) { put("status",value);return this; }
}
public static class Admin_OpenapifacadeTrustedDeviceTrustRequestReviewResponse extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeTrustedDeviceTrustRequestReviewResponse withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeTrustedDeviceTrustRequestReviewResponse withItems(java.util.List<Models.Admin_OpenapifacadeTrustedDeviceTrustRequestReviewResult> value) { put("items",value);return this; }
}
public static class Admin_OpenapifacadeTrustedDeviceTrustRequestReviewResult extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeTrustedDeviceTrustRequestReviewResult withId(String value) { put("id",value);return this; }
public Admin_OpenapifacadeTrustedDeviceTrustRequestReviewResult withResult(String value) { put("result",value);return this; }
}
public static class Admin_OpenapifacadeTrustedDeviceTrustRequestInspectionResponse extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeTrustedDeviceTrustRequestInspectionResponse withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeTrustedDeviceTrustRequestInspectionResponse withRequest(Models.Admin_OpenapifacadeTrustedDeviceTrustRequestResponse value) { put("request",value);return this; }
public Admin_OpenapifacadeTrustedDeviceTrustRequestInspectionResponse withResult(String value) { put("result",value);return this; }
}
public static class Admin_OpenapifacadeTrustedDeviceTrustRequestDevicesResponse extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeTrustedDeviceTrustRequestDevicesResponse withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeTrustedDeviceTrustRequestDevicesResponse withItems(java.util.List<Models.Admin_OpenapifacadeTrustedDeviceResponse> value) { put("items",value);return this; }
public Admin_OpenapifacadeTrustedDeviceTrustRequestDevicesResponse withPage(Long value) { put("page",value);return this; }
public Admin_OpenapifacadeTrustedDeviceTrustRequestDevicesResponse withPageSize(Long value) { put("page_size",value);return this; }
public Admin_OpenapifacadeTrustedDeviceTrustRequestDevicesResponse withTotal(Long value) { put("total",value);return this; }
}
public static class Admin_OpenapifacadeTrustedDeviceResponse extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeTrustedDeviceResponse withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeTrustedDeviceResponse withCreatedAt(String value) { put("created_at",value);return this; }
public Admin_OpenapifacadeTrustedDeviceResponse withCreatedBy(String value) { put("created_by",value);return this; }
public Admin_OpenapifacadeTrustedDeviceResponse withCreatedByEmail(String value) { put("created_by_email",value);return this; }
public Admin_OpenapifacadeTrustedDeviceResponse withCreatedByName(String value) { put("created_by_name",value);return this; }
public Admin_OpenapifacadeTrustedDeviceResponse withDeviceName(String value) { put("device_name",value);return this; }
public Admin_OpenapifacadeTrustedDeviceResponse withId(String value) { put("id",value);return this; }
public Admin_OpenapifacadeTrustedDeviceResponse withLoginUsername(String value) { put("login_username",value);return this; }
public Admin_OpenapifacadeTrustedDeviceResponse withMacAddress(String value) { put("mac_address",value);return this; }
public Admin_OpenapifacadeTrustedDeviceResponse withModel(String value) { put("model",value);return this; }
public Admin_OpenapifacadeTrustedDeviceResponse withOperatingSystem(String value) { put("operating_system",value);return this; }
public Admin_OpenapifacadeTrustedDeviceResponse withSerialNumber(String value) { put("serial_number",value);return this; }
public Admin_OpenapifacadeTrustedDeviceResponse withSource(String value) { put("source",value);return this; }
public Admin_OpenapifacadeTrustedDeviceResponse withTrusted(Boolean value) { put("trusted",value);return this; }
public Admin_OpenapifacadeTrustedDeviceResponse withUpdatedAt(String value) { put("updated_at",value);return this; }
public Admin_OpenapifacadeTrustedDeviceResponse withUpdatedBy(String value) { put("updated_by",value);return this; }
public Admin_OpenapifacadeTrustedDeviceResponse withUpdatedByEmail(String value) { put("updated_by_email",value);return this; }
public Admin_OpenapifacadeTrustedDeviceResponse withUpdatedByName(String value) { put("updated_by_name",value);return this; }
public Admin_OpenapifacadeTrustedDeviceResponse withUser(Models.Admin_OpenapifacadeTrustedDeviceUserSnapshot value) { put("user",value);return this; }
public Admin_OpenapifacadeTrustedDeviceResponse withVersion(Long value) { put("version",value);return this; }
}
public static class Admin_OpenapifacadeTrustedDeviceListResponse extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeTrustedDeviceListResponse withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeTrustedDeviceListResponse withItems(java.util.List<Models.Admin_OpenapifacadeTrustedDeviceResponse> value) { put("items",value);return this; }
public Admin_OpenapifacadeTrustedDeviceListResponse withPage(Long value) { put("page",value);return this; }
public Admin_OpenapifacadeTrustedDeviceListResponse withPageSize(Long value) { put("page_size",value);return this; }
public Admin_OpenapifacadeTrustedDeviceListResponse withTotal(Long value) { put("total",value);return this; }
}
public static class Admin_OpenapifacadeTrustedDeviceCreate extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeTrustedDeviceCreate withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeTrustedDeviceCreate withDeviceName(String value) { put("device_name",value);return this; }
public Admin_OpenapifacadeTrustedDeviceCreate withLoginUsername(String value) { put("login_username",value);return this; }
public Admin_OpenapifacadeTrustedDeviceCreate withMacAddress(String value) { put("mac_address",value);return this; }
public Admin_OpenapifacadeTrustedDeviceCreate withModel(String value) { put("model",value);return this; }
public Admin_OpenapifacadeTrustedDeviceCreate withOperatingSystem(String value) { put("operating_system",value);return this; }
public Admin_OpenapifacadeTrustedDeviceCreate withSerialNumber(String value) { put("serial_number",value);return this; }
public Admin_OpenapifacadeTrustedDeviceCreate withTrusted(Boolean value) { put("trusted",value);return this; }
public Admin_OpenapifacadeTrustedDeviceCreate withUserId(String value) { put("user_id",value);return this; }
}
public static class Admin_OpenapifacadeTrustedDeviceBatchDeleteRequest extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeTrustedDeviceBatchDeleteRequest withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeTrustedDeviceBatchDeleteRequest withIds(java.util.List<String> value) { put("ids",value);return this; }
}
public static class Admin_OpenapifacadeTrustedDeviceBatchDeleteResponse extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeTrustedDeviceBatchDeleteResponse withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeTrustedDeviceBatchDeleteResponse withDeleted(Long value) { put("deleted",value);return this; }
public Admin_OpenapifacadeTrustedDeviceBatchDeleteResponse withRequested(Long value) { put("requested",value);return this; }
}
public static class Admin_OpenapifacadeTrustedDeviceImportResponse extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeTrustedDeviceImportResponse withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeTrustedDeviceImportResponse withFailedRows(Long value) { put("failed_rows",value);return this; }
public Admin_OpenapifacadeTrustedDeviceImportResponse withRows(java.util.List<Models.Admin_OpenapifacadeTrustedDeviceImportRowResult> value) { put("rows",value);return this; }
public Admin_OpenapifacadeTrustedDeviceImportResponse withSuccessRows(Long value) { put("success_rows",value);return this; }
public Admin_OpenapifacadeTrustedDeviceImportResponse withTotalRows(Long value) { put("total_rows",value);return this; }
}
public static class Admin_OpenapifacadeTrustedDeviceImportRowResult extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeTrustedDeviceImportRowResult withDeviceId(String value) { put("device_id",value);return this; }
public Admin_OpenapifacadeTrustedDeviceImportRowResult withReason(String value) { put("reason",value);return this; }
public Admin_OpenapifacadeTrustedDeviceImportRowResult withRowNumber(Long value) { put("row_number",value);return this; }
public Admin_OpenapifacadeTrustedDeviceImportRowResult withSuccess(Boolean value) { put("success",value);return this; }
}
public static class Admin_OpenapifacadeTrustedDeviceTrustedStateUpdate extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeTrustedDeviceTrustedStateUpdate withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeTrustedDeviceTrustedStateUpdate withTrusted(Boolean value) { put("trusted",value);return this; }
public Admin_OpenapifacadeTrustedDeviceTrustedStateUpdate withVersion(Long value) { put("version",value);return this; }
}
public static class Admin_OpenapifacadeUserGroupList extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeUserGroupList withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeUserGroupList withItems(java.util.List<Models.Admin_OpenapifacadeUserGroup> value) { put("items",value);return this; }
public Admin_OpenapifacadeUserGroupList withPage(Long value) { put("page",value);return this; }
public Admin_OpenapifacadeUserGroupList withPageSize(Long value) { put("page_size",value);return this; }
public Admin_OpenapifacadeUserGroupList withTotalItems(Long value) { put("total_items",value);return this; }
public Admin_OpenapifacadeUserGroupList withTotalPages(Long value) { put("total_pages",value);return this; }
}
public static class Admin_OpenapifacadeUserGroup extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeUserGroup withCreatedAt(String value) { put("created_at",value);return this; }
public Admin_OpenapifacadeUserGroup withDepartmentCount(Long value) { put("department_count",value);return this; }
public Admin_OpenapifacadeUserGroup withDescription(String value) { put("description",value);return this; }
public Admin_OpenapifacadeUserGroup withDirectUserCount(Long value) { put("direct_user_count",value);return this; }
public Admin_OpenapifacadeUserGroup withId(String value) { put("id",value);return this; }
public Admin_OpenapifacadeUserGroup withName(String value) { put("name",value);return this; }
public Admin_OpenapifacadeUserGroup withUpdatedAt(String value) { put("updated_at",value);return this; }
}
public static class Admin_OpenapifacadeUserGroupWrite extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeUserGroupWrite withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeUserGroupWrite withDescription(String value) { put("description",value);return this; }
public Admin_OpenapifacadeUserGroupWrite withMembers(java.util.List<Models.Admin_OpenapifacadeUserGroupMember> value) { put("members",value);return this; }
public Admin_OpenapifacadeUserGroupWrite withName(String value) { put("name",value);return this; }
}
public static class Admin_OpenapifacadeUserGroupMember extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeUserGroupMember withIncludeDescendants(Boolean value) { put("include_descendants",value);return this; }
public Admin_OpenapifacadeUserGroupMember withSubjectId(String value) { put("subject_id",value);return this; }
public Admin_OpenapifacadeUserGroupMember withSubjectType(String value) { put("subject_type",value);return this; }
}
public static class Admin_OpenapifacadeUserGroupMutation extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeUserGroupMutation withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeUserGroupMutation withCreatedAt(String value) { put("created_at",value);return this; }
public Admin_OpenapifacadeUserGroupMutation withDescription(String value) { put("description",value);return this; }
public Admin_OpenapifacadeUserGroupMutation withId(String value) { put("id",value);return this; }
public Admin_OpenapifacadeUserGroupMutation withMembers(java.util.List<Models.Admin_OpenapifacadeUserGroupMember> value) { put("members",value);return this; }
public Admin_OpenapifacadeUserGroupMutation withName(String value) { put("name",value);return this; }
public Admin_OpenapifacadeUserGroupMutation withUpdatedAt(String value) { put("updated_at",value);return this; }
}
public static class Admin_OpenapifacadeClientLogUserListResponse extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeClientLogUserListResponse withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeClientLogUserListResponse withEffectiveFrom(String value) { put("effective_from",value);return this; }
public Admin_OpenapifacadeClientLogUserListResponse withEffectiveTo(String value) { put("effective_to",value);return this; }
public Admin_OpenapifacadeClientLogUserListResponse withItems(java.util.List<Models.Admin_OpenapifacadeClientLogUserListItem> value) { put("items",value);return this; }
public Admin_OpenapifacadeClientLogUserListResponse withPage(Long value) { put("page",value);return this; }
public Admin_OpenapifacadeClientLogUserListResponse withPageSize(Long value) { put("page_size",value);return this; }
public Admin_OpenapifacadeClientLogUserListResponse withTotal(Long value) { put("total",value);return this; }
}
public static class Admin_OpenapifacadeClientLogUserListItem extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeClientLogUserListItem withEventDescription(String value) { put("event_description",value);return this; }
public Admin_OpenapifacadeClientLogUserListItem withEventId(String value) { put("event_id",value);return this; }
public Admin_OpenapifacadeClientLogUserListItem withEventTime(String value) { put("event_time",value);return this; }
public Admin_OpenapifacadeClientLogUserListItem withEventType(String value) { put("event_type",value);return this; }
public Admin_OpenapifacadeClientLogUserListItem withResult(String value) { put("result",value);return this; }
public Admin_OpenapifacadeClientLogUserListItem withSource(String value) { put("source",value);return this; }
public Admin_OpenapifacadeClientLogUserListItem withSourceIp(String value) { put("source_ip",value);return this; }
public Admin_OpenapifacadeClientLogUserListItem withUserEmailSnapshot(String value) { put("user_email_snapshot",value);return this; }
public Admin_OpenapifacadeClientLogUserListItem withUserId(String value) { put("user_id",value);return this; }
public Admin_OpenapifacadeClientLogUserListItem withUserNameSnapshot(String value) { put("user_name_snapshot",value);return this; }
}
public static class Admin_OpenapifacadeClientLogUserDetailResponse extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeClientLogUserDetailResponse withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeClientLogUserDetailResponse withData(Models.Admin_OpenapifacadeClientLogUserData value) { put("data",value);return this; }
public Admin_OpenapifacadeClientLogUserDetailResponse withEventDescription(String value) { put("event_description",value);return this; }
public Admin_OpenapifacadeClientLogUserDetailResponse withEventId(String value) { put("event_id",value);return this; }
public Admin_OpenapifacadeClientLogUserDetailResponse withEventTime(String value) { put("event_time",value);return this; }
public Admin_OpenapifacadeClientLogUserDetailResponse withEventType(String value) { put("event_type",value);return this; }
public Admin_OpenapifacadeClientLogUserDetailResponse withResult(String value) { put("result",value);return this; }
public Admin_OpenapifacadeClientLogUserDetailResponse withSessionId(String value) { put("session_id",value);return this; }
public Admin_OpenapifacadeClientLogUserDetailResponse withSource(String value) { put("source",value);return this; }
public Admin_OpenapifacadeClientLogUserDetailResponse withSourceIp(String value) { put("source_ip",value);return this; }
public Admin_OpenapifacadeClientLogUserDetailResponse withUserEmailSnapshot(String value) { put("user_email_snapshot",value);return this; }
public Admin_OpenapifacadeClientLogUserDetailResponse withUserId(String value) { put("user_id",value);return this; }
public Admin_OpenapifacadeClientLogUserDetailResponse withUserNameSnapshot(String value) { put("user_name_snapshot",value);return this; }
}
public static class Admin_OpenapifacadeClientLogUserData extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeClientLogUserData withCommon(java.util.Map<String,Object> value) { put("common",value);return this; }
public Admin_OpenapifacadeClientLogUserData withExtensions(java.util.Map<String,Object> value) { put("extensions",value);return this; }
}
public static class Admin_OpenapifacadeUserList extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeUserList withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeUserList withItems(java.util.List<Models.Admin_OpenapifacadeUser> value) { put("items",value);return this; }
public Admin_OpenapifacadeUserList withPage(Long value) { put("page",value);return this; }
public Admin_OpenapifacadeUserList withPageSize(Long value) { put("page_size",value);return this; }
public Admin_OpenapifacadeUserList withTotal(Long value) { put("total",value);return this; }
}
public static class Admin_OpenapifacadeUser extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeUser withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeUser withAccount(String value) { put("account",value);return this; }
public Admin_OpenapifacadeUser withCreatedAt(String value) { put("created_at",value);return this; }
public Admin_OpenapifacadeUser withCredential(Models.Admin_OpenapifacadeUserCredential value) { put("credential",value);return this; }
public Admin_OpenapifacadeUser withDepartmentIds(java.util.List<String> value) { put("department_ids",value);return this; }
public Admin_OpenapifacadeUser withDepartments(java.util.List<Models.Admin_OpenapifacadeUserDepartment> value) { put("departments",value);return this; }
public Admin_OpenapifacadeUser withEmail(String value) { put("email",value);return this; }
public Admin_OpenapifacadeUser withEmailDomainValid(Boolean value) { put("email_domain_valid",value);return this; }
public Admin_OpenapifacadeUser withJobNumber(String value) { put("job_number",value);return this; }
public Admin_OpenapifacadeUser withLastActiveAt(String value) { put("last_active_at",value);return this; }
public Admin_OpenapifacadeUser withName(String value) { put("name",value);return this; }
public Admin_OpenapifacadeUser withNickName(String value) { put("nick_name",value);return this; }
public Admin_OpenapifacadeUser withPhone(String value) { put("phone",value);return this; }
public Admin_OpenapifacadeUser withPhoneNumberMasked(String value) { put("phone_number_masked",value);return this; }
public Admin_OpenapifacadeUser withQid(String value) { put("qid",value);return this; }
public Admin_OpenapifacadeUser withSeatStatus(String value) { put("seat_status",value);return this; }
public Admin_OpenapifacadeUser withSource(String value) { put("source",value);return this; }
public Admin_OpenapifacadeUser withStatus(String value) { put("status",value);return this; }
public Admin_OpenapifacadeUser withSyncManagement(Models.Admin_OpenapifacadeUserSyncManagement value) { put("sync_management",value);return this; }
public Admin_OpenapifacadeUser withThirdPartyUserId(String value) { put("third_party_user_id",value);return this; }
public Admin_OpenapifacadeUser withUpdatedAt(String value) { put("updated_at",value);return this; }
}
public static class Admin_OpenapifacadeUserCredential extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeUserCredential withCredentialVersion(Long value) { put("credential_version",value);return this; }
public Admin_OpenapifacadeUserCredential withFirstLoginCompletedAt(String value) { put("first_login_completed_at",value);return this; }
public Admin_OpenapifacadeUserCredential withMustChangePassword(Boolean value) { put("must_change_password",value);return this; }
public Admin_OpenapifacadeUserCredential withPasswordState(String value) { put("password_state",value);return this; }
public Admin_OpenapifacadeUserCredential withPasswordUpdatedAt(String value) { put("password_updated_at",value);return this; }
}
public static class Admin_OpenapifacadeUserDepartment extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeUserDepartment withExternalId(String value) { put("external_id",value);return this; }
public Admin_OpenapifacadeUserDepartment withId(String value) { put("id",value);return this; }
public Admin_OpenapifacadeUserDepartment withIsPrimary(Boolean value) { put("is_primary",value);return this; }
public Admin_OpenapifacadeUserDepartment withName(String value) { put("name",value);return this; }
public Admin_OpenapifacadeUserDepartment withPath(String value) { put("path",value);return this; }
}
public static class Admin_OpenapifacadeUserSyncManagement extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeUserSyncManagement withConfigRevision(Long value) { put("config_revision",value);return this; }
public Admin_OpenapifacadeUserSyncManagement withCreatedBySync(Boolean value) { put("created_by_sync",value);return this; }
public Admin_OpenapifacadeUserSyncManagement withExternalId(String value) { put("external_id",value);return this; }
public Admin_OpenapifacadeUserSyncManagement withManaged(Boolean value) { put("managed",value);return this; }
public Admin_OpenapifacadeUserSyncManagement withManagedFields(java.util.List<String> value) { put("managed_fields",value);return this; }
public Admin_OpenapifacadeUserSyncManagement withManagedOrgUnitIds(java.util.List<String> value) { put("managed_org_unit_ids",value);return this; }
public Admin_OpenapifacadeUserSyncManagement withRunId(String value) { put("run_id",value);return this; }
public Admin_OpenapifacadeUserSyncManagement withSourceId(String value) { put("source_id",value);return this; }
public Admin_OpenapifacadeUserSyncManagement withSourceType(String value) { put("source_type",value);return this; }
}
public static class Admin_OpenapifacadeUserCreate extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeUserCreate withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeUserCreate withAccount(String value) { put("account",value);return this; }
public Admin_OpenapifacadeUserCreate withActivate(Boolean value) { put("activate",value);return this; }
public Admin_OpenapifacadeUserCreate withDepartmentIds(java.util.List<String> value) { put("department_ids",value);return this; }
public Admin_OpenapifacadeUserCreate withEmail(String value) { put("email",value);return this; }
public Admin_OpenapifacadeUserCreate withInitialPassword(String value) { put("initial_password",value);return this; }
public Admin_OpenapifacadeUserCreate withJobNumber(String value) { put("job_number",value);return this; }
public Admin_OpenapifacadeUserCreate withName(String value) { put("name",value);return this; }
public Admin_OpenapifacadeUserCreate withNickName(String value) { put("nick_name",value);return this; }
public Admin_OpenapifacadeUserCreate withPhone(String value) { put("phone",value);return this; }
public Admin_OpenapifacadeUserCreate withSeatStatus(String value) { put("seat_status",value);return this; }
public Admin_OpenapifacadeUserCreate withThirdPartyUserId(String value) { put("third_party_user_id",value);return this; }
}
public static class Admin_OpenapiuserConflictError extends LinkedHashMap<String,Object> {
public Admin_OpenapiuserConflictError withCode(String value) { put("code",value);return this; }
public Admin_OpenapiuserConflictError withDetail(String value) { put("detail",value);return this; }
public Admin_OpenapiuserConflictError withDetails(Models.Admin_OpenapiuserConflictDetails value) { put("details",value);return this; }
public Admin_OpenapiuserConflictError withError(String value) { put("error",value);return this; }
}
public static class Admin_OpenapiuserConflictDetails extends LinkedHashMap<String,Object> {
public Admin_OpenapiuserConflictDetails withConflicts(java.util.List<Models.Admin_OpenapifacadeUserConflict> value) { put("conflicts",value);return this; }
}
public static class Admin_OpenapifacadeUserConflict extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeUserConflict withField(String value) { put("field",value);return this; }
public Admin_OpenapifacadeUserConflict withName(String value) { put("name",value);return this; }
public Admin_OpenapifacadeUserConflict withUserId(String value) { put("user_id",value);return this; }
}
public static class Admin_OpenapifacadeUserPatch extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeUserPatch withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeUserPatch withAccount(String value) { put("account",value);return this; }
public Admin_OpenapifacadeUserPatch withDepartmentIds(java.util.List<String> value) { put("department_ids",value);return this; }
public Admin_OpenapifacadeUserPatch withEmail(String value) { put("email",value);return this; }
public Admin_OpenapifacadeUserPatch withJobNumber(String value) { put("job_number",value);return this; }
public Admin_OpenapifacadeUserPatch withName(String value) { put("name",value);return this; }
public Admin_OpenapifacadeUserPatch withNickName(String value) { put("nick_name",value);return this; }
public Admin_OpenapifacadeUserPatch withPhone(String value) { put("phone",value);return this; }
public Admin_OpenapifacadeUserPatch withThirdPartyUserId(String value) { put("third_party_user_id",value);return this; }
}
public static class Admin_OpenapifacadeUserSeatUpdate extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeUserSeatUpdate withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeUserSeatUpdate withAuthorized(Boolean value) { put("authorized",value);return this; }
}
public static class Admin_OpenapifacadeUserStatusUpdate extends LinkedHashMap<String,Object> {
public Admin_OpenapifacadeUserStatusUpdate withSchema(String value) { put("$schema",value);return this; }
public Admin_OpenapifacadeUserStatusUpdate withEnabled(Boolean value) { put("enabled",value);return this; }
}
public static class Sessions_SessionListResponse extends LinkedHashMap<String,Object> {
public Sessions_SessionListResponse withSchema(String value) { put("$schema",value);return this; }
public Sessions_SessionListResponse withHasMore(Boolean value) { put("has_more",value);return this; }
public Sessions_SessionListResponse withItems(java.util.List<Models.Sessions_SessionSummary> value) { put("items",value);return this; }
public Sessions_SessionListResponse withNextCursor(Long value) { put("next_cursor",value);return this; }
}
public static class Sessions_SessionSummary extends LinkedHashMap<String,Object> {
public Sessions_SessionSummary withCreatedAt(String value) { put("created_at",value);return this; }
public Sessions_SessionSummary withEndReason(String value) { put("end_reason",value);return this; }
public Sessions_SessionSummary withMode(String value) { put("mode",value);return this; }
public Sessions_SessionSummary withName(String value) { put("name",value);return this; }
public Sessions_SessionSummary withSessionId(String value) { put("session_id",value);return this; }
public Sessions_SessionSummary withStatus(String value) { put("status",value);return this; }
public Sessions_SessionSummary withUpdatedAt(String value) { put("updated_at",value);return this; }
}
public static class Sessions_ErrorBody extends LinkedHashMap<String,Object> {
public Sessions_ErrorBody withCode(String value) { put("code",value);return this; }
public Sessions_ErrorBody withDetail(Object value) { put("detail",value);return this; }
public Sessions_ErrorBody withMessage(String value) { put("message",value);return this; }
public Sessions_ErrorBody withTraceId(String value) { put("trace_id",value);return this; }
}
public static class Sessions_CreateSessionRequest extends LinkedHashMap<String,Object> {
public Sessions_CreateSessionRequest withSchema(String value) { put("$schema",value);return this; }
public Sessions_CreateSessionRequest withAgentId(String value) { put("agent_id",value);return this; }
public Sessions_CreateSessionRequest withClientHint(String value) { put("client_hint",value);return this; }
public Sessions_CreateSessionRequest withInitialPrompt(Models.Sessions_InitialPrompt value) { put("initial_prompt",value);return this; }
public Sessions_CreateSessionRequest withLocale(String value) { put("locale",value);return this; }
public Sessions_CreateSessionRequest withMode(String value) { put("mode",value);return this; }
public Sessions_CreateSessionRequest withMultiAgent(Models.Sessions_MultiAgentConfig value) { put("multi_agent",value);return this; }
public Sessions_CreateSessionRequest withName(String value) { put("name",value);return this; }
public Sessions_CreateSessionRequest withParentSessionId(String value) { put("parent_session_id",value);return this; }
public Sessions_CreateSessionRequest withTimezone(String value) { put("timezone",value);return this; }
public Sessions_CreateSessionRequest withTtlSeconds(Long value) { put("ttl_seconds",value);return this; }
}
public static class Sessions_InitialPrompt extends LinkedHashMap<String,Object> {
public Sessions_InitialPrompt withFiles(java.util.List<Models.Sessions_PromptFile> value) { put("files",value);return this; }
public Sessions_InitialPrompt withReasoningEffort(String value) { put("reasoning_effort",value);return this; }
public Sessions_InitialPrompt withText(String value) { put("text",value);return this; }
}
public static class Sessions_PromptFile extends LinkedHashMap<String,Object> {
public Sessions_PromptFile withPath(String value) { put("path",value);return this; }
}
public static class Sessions_MultiAgentConfig extends LinkedHashMap<String,Object> {
public Sessions_MultiAgentConfig withChildMode(String value) { put("child_mode",value);return this; }
public Sessions_MultiAgentConfig withEnabled(Boolean value) { put("enabled",value);return this; }
}
public static class Sessions_CreateSessionResponse extends LinkedHashMap<String,Object> {
public Sessions_CreateSessionResponse withSchema(String value) { put("$schema",value);return this; }
public Sessions_CreateSessionResponse withCreatedAt(String value) { put("created_at",value);return this; }
public Sessions_CreateSessionResponse withFirstTurnId(String value) { put("first_turn_id",value);return this; }
public Sessions_CreateSessionResponse withSessionId(String value) { put("session_id",value);return this; }
public Sessions_CreateSessionResponse withStatus(String value) { put("status",value);return this; }
}
public static class Sessions_SessionFeedResponse extends LinkedHashMap<String,Object> {
public Sessions_SessionFeedResponse withSchema(String value) { put("$schema",value);return this; }
public Sessions_SessionFeedResponse withHasMore(Boolean value) { put("has_more",value);return this; }
public Sessions_SessionFeedResponse withItems(java.util.List<Models.Sessions_SessionFeedItem> value) { put("items",value);return this; }
public Sessions_SessionFeedResponse withNextCursor(Long value) { put("next_cursor",value);return this; }
}
public static class Sessions_SessionFeedItem extends LinkedHashMap<String,Object> {
public Sessions_SessionFeedItem withCreatedAt(String value) { put("created_at",value);return this; }
public Sessions_SessionFeedItem withEndReason(String value) { put("end_reason",value);return this; }
public Sessions_SessionFeedItem withMode(String value) { put("mode",value);return this; }
public Sessions_SessionFeedItem withName(String value) { put("name",value);return this; }
public Sessions_SessionFeedItem withPinned(Boolean value) { put("pinned",value);return this; }
public Sessions_SessionFeedItem withSessionId(String value) { put("session_id",value);return this; }
public Sessions_SessionFeedItem withStatus(String value) { put("status",value);return this; }
public Sessions_SessionFeedItem withTaskId(String value) { put("task_id",value);return this; }
public Sessions_SessionFeedItem withUpdatedAt(String value) { put("updated_at",value);return this; }
}
public static class Sessions_SandboxInfo extends LinkedHashMap<String,Object> {
public Sessions_SandboxInfo withSchema(String value) { put("$schema",value);return this; }
public Sessions_SandboxInfo withSandboxId(String value) { put("sandbox_id",value);return this; }
public Sessions_SandboxInfo withState(String value) { put("state",value);return this; }
public Sessions_SandboxInfo withVncUrl(String value) { put("vnc_url",value);return this; }
}
public static class Sessions_ModeListResponse extends LinkedHashMap<String,Object> {
public Sessions_ModeListResponse withSchema(String value) { put("$schema",value);return this; }
public Sessions_ModeListResponse withItems(java.util.List<Models.Sessions_ModeInfo> value) { put("items",value);return this; }
}
public static class Sessions_ModeInfo extends LinkedHashMap<String,Object> {
public Sessions_ModeInfo withBadges(java.util.List<Models.Sessions_ModeBadge> value) { put("badges",value);return this; }
public Sessions_ModeInfo withCostFactor(Double value) { put("cost_factor",value);return this; }
public Sessions_ModeInfo withCostFactorPaid(Double value) { put("cost_factor_paid",value);return this; }
public Sessions_ModeInfo withDefault(Boolean value) { put("default",value);return this; }
public Sessions_ModeInfo withDescription(String value) { put("description",value);return this; }
public Sessions_ModeInfo withDescriptions(java.util.Map<String,Object> value) { put("descriptions",value);return this; }
public Sessions_ModeInfo withFrontier(Boolean value) { put("frontier",value);return this; }
public Sessions_ModeInfo withIcon(Models.Sessions_ModeIcon value) { put("icon",value);return this; }
public Sessions_ModeInfo withIconSize(String value) { put("icon_size",value);return this; }
public Sessions_ModeInfo withIconUrl(String value) { put("icon_url",value);return this; }
public Sessions_ModeInfo withMode(String value) { put("mode",value);return this; }
public Sessions_ModeInfo withName(String value) { put("name",value);return this; }
public Sessions_ModeInfo withNames(java.util.Map<String,Object> value) { put("names",value);return this; }
public Sessions_ModeInfo withReasoningConfig(Models.Sessions_ModeReasoningConfig value) { put("reasoning_config",value);return this; }
public Sessions_ModeInfo withRevision(Long value) { put("revision",value);return this; }
}
public static class Sessions_ModeBadge extends LinkedHashMap<String,Object> {
public Sessions_ModeBadge withKey(String value) { put("key",value);return this; }
public Sessions_ModeBadge withKind(String value) { put("kind",value);return this; }
public Sessions_ModeBadge withLabels(java.util.Map<String,Object> value) { put("labels",value);return this; }
}
public static class Sessions_ModeIcon extends LinkedHashMap<String,Object> {
public Sessions_ModeIcon withSize(String value) { put("size",value);return this; }
public Sessions_ModeIcon withUrl(String value) { put("url",value);return this; }
}
public static class Sessions_ModeReasoningConfig extends LinkedHashMap<String,Object> {
public Sessions_ModeReasoningConfig withDefaultEffort(String value) { put("default_effort",value);return this; }
public Sessions_ModeReasoningConfig withEfforts(java.util.List<Models.Sessions_ModeReasoningEffort> value) { put("efforts",value);return this; }
}
public static class Sessions_ModeReasoningEffort extends LinkedHashMap<String,Object> {
public Sessions_ModeReasoningEffort withEffort(String value) { put("effort",value);return this; }
public Sessions_ModeReasoningEffort withLabels(java.util.Map<String,Object> value) { put("labels",value);return this; }
}
public static class Sessions_VoicePolishRequest extends LinkedHashMap<String,Object> {
public Sessions_VoicePolishRequest withSchema(String value) { put("$schema",value);return this; }
public Sessions_VoicePolishRequest withMode(String value) { put("mode",value);return this; }
public Sessions_VoicePolishRequest withTextAfterCursor(String value) { put("text_after_cursor",value);return this; }
public Sessions_VoicePolishRequest withTextBeforeCursor(String value) { put("text_before_cursor",value);return this; }
public Sessions_VoicePolishRequest withTranscript(String value) { put("transcript",value);return this; }
}
public static class Sessions_VoicePolishResponse extends LinkedHashMap<String,Object> {
public Sessions_VoicePolishResponse withSchema(String value) { put("$schema",value);return this; }
public Sessions_VoicePolishResponse withPolished(Boolean value) { put("polished",value);return this; }
public Sessions_VoicePolishResponse withRawText(String value) { put("raw_text",value);return this; }
public Sessions_VoicePolishResponse withText(String value) { put("text",value);return this; }
}
public static class Sessions_SessionDetail extends LinkedHashMap<String,Object> {
public Sessions_SessionDetail withSchema(String value) { put("$schema",value);return this; }
public Sessions_SessionDetail withChildren(java.util.List<Models.Sessions_ChildRef> value) { put("children",value);return this; }
public Sessions_SessionDetail withCreatedAt(String value) { put("created_at",value);return this; }
public Sessions_SessionDetail withCurrentTurn(Object value) { put("current_turn",value);return this; }
public Sessions_SessionDetail withCursor(Long value) { put("cursor",value);return this; }
public Sessions_SessionDetail withEndReason(String value) { put("end_reason",value);return this; }
public Sessions_SessionDetail withEndedAt(String value) { put("ended_at",value);return this; }
public Sessions_SessionDetail withError(Object value) { put("error",value);return this; }
public Sessions_SessionDetail withMode(String value) { put("mode",value);return this; }
public Sessions_SessionDetail withMultiAgent(Models.Sessions_MultiAgentConfig value) { put("multi_agent",value);return this; }
public Sessions_SessionDetail withName(String value) { put("name",value);return this; }
public Sessions_SessionDetail withParentSessionId(String value) { put("parent_session_id",value);return this; }
public Sessions_SessionDetail withPendingAction(Object value) { put("pending_action",value);return this; }
public Sessions_SessionDetail withSessionId(String value) { put("session_id",value);return this; }
public Sessions_SessionDetail withStatus(String value) { put("status",value);return this; }
public Sessions_SessionDetail withUpdatedAt(String value) { put("updated_at",value);return this; }
}
public static class Sessions_ChildRef extends LinkedHashMap<String,Object> {
public Sessions_ChildRef withName(String value) { put("name",value);return this; }
public Sessions_ChildRef withSessionId(String value) { put("session_id",value);return this; }
public Sessions_ChildRef withStatus(String value) { put("status",value);return this; }
}
public static class Sessions_TurnRef extends LinkedHashMap<String,Object> {
public Sessions_TurnRef withStartedAt(String value) { put("started_at",value);return this; }
public Sessions_TurnRef withTurnId(String value) { put("turn_id",value);return this; }
}
public static class Sessions_SessionError extends LinkedHashMap<String,Object> {
public Sessions_SessionError withCategory(String value) { put("category",value);return this; }
public Sessions_SessionError withCode(String value) { put("code",value);return this; }
public Sessions_SessionError withMessage(String value) { put("message",value);return this; }
public Sessions_SessionError withRemedy(String value) { put("remedy",value);return this; }
public Sessions_SessionError withTraceId(String value) { put("trace_id",value);return this; }
}
public static class Sessions_PendingAction extends LinkedHashMap<String,Object> {
public Sessions_PendingAction withAskedAt(String value) { put("asked_at",value);return this; }
public Sessions_PendingAction withQuestions(java.util.List<Models.Sessions_Question> value) { put("questions",value);return this; }
public Sessions_PendingAction withToolCallId(String value) { put("tool_call_id",value);return this; }
}
public static class Sessions_Question extends LinkedHashMap<String,Object> {
public Sessions_Question withHeader(String value) { put("header",value);return this; }
public Sessions_Question withMultiSelect(Boolean value) { put("multi_select",value);return this; }
public Sessions_Question withOptions(java.util.List<Models.Sessions_QuestionOption> value) { put("options",value);return this; }
public Sessions_Question withQuestion(String value) { put("question",value);return this; }
}
public static class Sessions_QuestionOption extends LinkedHashMap<String,Object> {
public Sessions_QuestionOption withDescription(String value) { put("description",value);return this; }
public Sessions_QuestionOption withLabel(String value) { put("label",value);return this; }
}
public static class Sessions_RenameSessionRequest extends LinkedHashMap<String,Object> {
public Sessions_RenameSessionRequest withSchema(String value) { put("$schema",value);return this; }
public Sessions_RenameSessionRequest withName(String value) { put("name",value);return this; }
}
public static class Sessions_RenameSessionResponse extends LinkedHashMap<String,Object> {
public Sessions_RenameSessionResponse withSchema(String value) { put("$schema",value);return this; }
public Sessions_RenameSessionResponse withName(String value) { put("name",value);return this; }
public Sessions_RenameSessionResponse withSessionId(String value) { put("session_id",value);return this; }
}
public static class Sessions_DeleteSessionResponse extends LinkedHashMap<String,Object> {
public Sessions_DeleteSessionResponse withSchema(String value) { put("$schema",value);return this; }
public Sessions_DeleteSessionResponse withEndReason(String value) { put("end_reason",value);return this; }
public Sessions_DeleteSessionResponse withSessionId(String value) { put("session_id",value);return this; }
public Sessions_DeleteSessionResponse withStatus(String value) { put("status",value);return this; }
}
public static class Sessions_CancelResponse extends LinkedHashMap<String,Object> {
public Sessions_CancelResponse withSchema(String value) { put("$schema",value);return this; }
public Sessions_CancelResponse withCommandId(String value) { put("command_id",value);return this; }
public Sessions_CancelResponse withReason(String value) { put("reason",value);return this; }
public Sessions_CancelResponse withStatus(String value) { put("status",value);return this; }
public Sessions_CancelResponse withTurnId(String value) { put("turn_id",value);return this; }
}
public static class Sessions_EventListResponse extends LinkedHashMap<String,Object> {
public Sessions_EventListResponse withSchema(String value) { put("$schema",value);return this; }
public Sessions_EventListResponse withHasMore(Boolean value) { put("has_more",value);return this; }
public Sessions_EventListResponse withItems(java.util.List<Models.Sessions_Event> value) { put("items",value);return this; }
public Sessions_EventListResponse withNextCursor(Long value) { put("next_cursor",value);return this; }
}
public static class Sessions_Event extends LinkedHashMap<String,Object> {
public Sessions_Event withCreatedAt(String value) { put("created_at",value);return this; }
public Sessions_Event withId(String value) { put("id",value);return this; }
public Sessions_Event withMethod(String value) { put("method",value);return this; }
public Sessions_Event withRaw(Object value) { put("raw",value);return this; }
public Sessions_Event withSeqId(Long value) { put("seq_id",value);return this; }
public Sessions_Event withSeqIds(java.util.List<Long> value) { put("seq_ids",value);return this; }
public Sessions_Event withSessionId(String value) { put("session_id",value);return this; }
public Sessions_Event withSubType(String value) { put("sub_type",value);return this; }
public Sessions_Event withTurnId(String value) { put("turn_id",value);return this; }
public Sessions_Event withType(String value) { put("type",value);return this; }
}
public static class Sessions_StreamContentBlockedFrame extends LinkedHashMap<String,Object> {
public Sessions_StreamContentBlockedFrame withReason(String value) { put("reason",value);return this; }
public Sessions_StreamContentBlockedFrame withSessionId(String value) { put("session_id",value);return this; }
public Sessions_StreamContentBlockedFrame withTurnId(String value) { put("turn_id",value);return this; }
}
public static class Sessions_StreamDoneFrame extends LinkedHashMap<String,Object> {
public Sessions_StreamDoneFrame withFinalSeqId(Long value) { put("final_seq_id",value);return this; }
public Sessions_StreamDoneFrame withReason(String value) { put("reason",value);return this; }
}
public static class Sessions_StreamErrorFrame extends LinkedHashMap<String,Object> {
public Sessions_StreamErrorFrame withCode(String value) { put("code",value);return this; }
public Sessions_StreamErrorFrame withMessage(String value) { put("message",value);return this; }
public Sessions_StreamErrorFrame withPollUrl(String value) { put("poll_url",value);return this; }
public Sessions_StreamErrorFrame withResumeFrom(Long value) { put("resume_from",value);return this; }
}
public static class Sessions_StreamStatusFrame extends LinkedHashMap<String,Object> {
public Sessions_StreamStatusFrame withSessionId(String value) { put("session_id",value);return this; }
public Sessions_StreamStatusFrame withStatus(String value) { put("status",value);return this; }
public Sessions_StreamStatusFrame withStatusInfo(String value) { put("status_info",value);return this; }
}
public static class Sessions_FeedbackLogs extends LinkedHashMap<String,Object> {
public Sessions_FeedbackLogs withSchema(String value) { put("$schema",value);return this; }
public Sessions_FeedbackLogs withArchive(String value) { put("archive",value);return this; }
public Sessions_FeedbackLogs withStatus(String value) { put("status",value);return this; }
}
public static class Sessions_SessionOutput extends LinkedHashMap<String,Object> {
public Sessions_SessionOutput withSchema(String value) { put("$schema",value);return this; }
public Sessions_SessionOutput withDegraded(java.util.List<String> value) { put("degraded",value);return this; }
public Sessions_SessionOutput withFiles(java.util.List<Models.Sessions_OutputFile> value) { put("files",value);return this; }
public Sessions_SessionOutput withHasMore(Boolean value) { put("has_more",value);return this; }
public Sessions_SessionOutput withLive(Object value) { put("live",value);return this; }
public Sessions_SessionOutput withNextCursor(Long value) { put("next_cursor",value);return this; }
public Sessions_SessionOutput withPage(Object value) { put("page",value);return this; }
}
public static class Sessions_OutputFile extends LinkedHashMap<String,Object> {
public Sessions_OutputFile withCreatedAt(String value) { put("created_at",value);return this; }
public Sessions_OutputFile withMimeType(String value) { put("mime_type",value);return this; }
public Sessions_OutputFile withName(String value) { put("name",value);return this; }
public Sessions_OutputFile withPath(String value) { put("path",value);return this; }
public Sessions_OutputFile withSize(Long value) { put("size",value);return this; }
public Sessions_OutputFile withType(String value) { put("type",value);return this; }
}
public static class Sessions_LivePreview extends LinkedHashMap<String,Object> {
public Sessions_LivePreview withAvailable(Boolean value) { put("available",value);return this; }
public Sessions_LivePreview withKind(String value) { put("kind",value);return this; }
public Sessions_LivePreview withReason(String value) { put("reason",value);return this; }
public Sessions_LivePreview withUrl(String value) { put("url",value);return this; }
}
public static class Sessions_OutputPage extends LinkedHashMap<String,Object> {
public Sessions_OutputPage withDomain(String value) { put("domain",value);return this; }
public Sessions_OutputPage withPublishedAt(String value) { put("published_at",value);return this; }
public Sessions_OutputPage withUrl(String value) { put("url",value);return this; }
public Sessions_OutputPage withVersion(String value) { put("version",value);return this; }
}
public static class Sessions_PinSessionRequest extends LinkedHashMap<String,Object> {
public Sessions_PinSessionRequest withSchema(String value) { put("$schema",value);return this; }
public Sessions_PinSessionRequest withPinned(Boolean value) { put("pinned",value);return this; }
}
public static class Sessions_PinSessionResponse extends LinkedHashMap<String,Object> {
public Sessions_PinSessionResponse withSchema(String value) { put("$schema",value);return this; }
public Sessions_PinSessionResponse withPinned(Boolean value) { put("pinned",value);return this; }
public Sessions_PinSessionResponse withSessionId(String value) { put("session_id",value);return this; }
}
public static class Sessions_PromptRequest extends LinkedHashMap<String,Object> {
public Sessions_PromptRequest withSchema(String value) { put("$schema",value);return this; }
public Sessions_PromptRequest withFiles(java.util.List<Models.Sessions_PromptFile> value) { put("files",value);return this; }
public Sessions_PromptRequest withReasoningEffort(String value) { put("reasoning_effort",value);return this; }
public Sessions_PromptRequest withText(String value) { put("text",value);return this; }
}
public static class Sessions_PromptResponse extends LinkedHashMap<String,Object> {
public Sessions_PromptResponse withSchema(String value) { put("$schema",value);return this; }
public Sessions_PromptResponse withPromptId(String value) { put("prompt_id",value);return this; }
public Sessions_PromptResponse withStatus(String value) { put("status",value);return this; }
public Sessions_PromptResponse withTurnId(String value) { put("turn_id",value);return this; }
}
public static class Sessions_PromptQueueResponse extends LinkedHashMap<String,Object> {
public Sessions_PromptQueueResponse withSchema(String value) { put("$schema",value);return this; }
public Sessions_PromptQueueResponse withItems(java.util.List<Models.Sessions_QueuedPrompt> value) { put("items",value);return this; }
}
public static class Sessions_QueuedPrompt extends LinkedHashMap<String,Object> {
public Sessions_QueuedPrompt withAttachments(java.util.List<Models.Sessions_QueuedAttachment> value) { put("attachments",value);return this; }
public Sessions_QueuedPrompt withCreatedAt(String value) { put("created_at",value);return this; }
public Sessions_QueuedPrompt withPosition(Long value) { put("position",value);return this; }
public Sessions_QueuedPrompt withPromptId(String value) { put("prompt_id",value);return this; }
public Sessions_QueuedPrompt withText(String value) { put("text",value);return this; }
}
public static class Sessions_QueuedAttachment extends LinkedHashMap<String,Object> {
public Sessions_QueuedAttachment withName(String value) { put("name",value);return this; }
}
public static class Sessions_EditQueuedPromptResponse extends LinkedHashMap<String,Object> {
public Sessions_EditQueuedPromptResponse withSchema(String value) { put("$schema",value);return this; }
public Sessions_EditQueuedPromptResponse withEdited(Boolean value) { put("edited",value);return this; }
public Sessions_EditQueuedPromptResponse withPromptId(String value) { put("prompt_id",value);return this; }
}
public static class Sessions_RemovePromptResponse extends LinkedHashMap<String,Object> {
public Sessions_RemovePromptResponse withSchema(String value) { put("$schema",value);return this; }
public Sessions_RemovePromptResponse withPromptId(String value) { put("prompt_id",value);return this; }
public Sessions_RemovePromptResponse withStatus(String value) { put("status",value);return this; }
}
public static class Sessions_QuestionResponseRequest extends LinkedHashMap<String,Object> {
public Sessions_QuestionResponseRequest withSchema(String value) { put("$schema",value);return this; }
public Sessions_QuestionResponseRequest withOptionId(String value) { put("option_id",value);return this; }
public Sessions_QuestionResponseRequest withOutcome(String value) { put("outcome",value);return this; }
public Sessions_QuestionResponseRequest withToolCallId(String value) { put("tool_call_id",value);return this; }
public Sessions_QuestionResponseRequest withUpdatedInput(Models.Sessions_AnswerPayload value) { put("updated_input",value);return this; }
}
public static class Sessions_AnswerPayload extends LinkedHashMap<String,Object> {
public Sessions_AnswerPayload withAnswers(java.util.List<String> value) { put("answers",value);return this; }
}
public static class Sessions_QuestionResponseAck extends LinkedHashMap<String,Object> {
public Sessions_QuestionResponseAck withSchema(String value) { put("$schema",value);return this; }
public Sessions_QuestionResponseAck withStatus(String value) { put("status",value);return this; }
public Sessions_QuestionResponseAck withToolCallId(String value) { put("tool_call_id",value);return this; }
}
public static class Sessions_TurnListResponse extends LinkedHashMap<String,Object> {
public Sessions_TurnListResponse withSchema(String value) { put("$schema",value);return this; }
public Sessions_TurnListResponse withHasMore(Boolean value) { put("has_more",value);return this; }
public Sessions_TurnListResponse withItems(java.util.List<Models.Sessions_TurnSummary> value) { put("items",value);return this; }
public Sessions_TurnListResponse withNextCursor(Long value) { put("next_cursor",value);return this; }
}
public static class Sessions_TurnSummary extends LinkedHashMap<String,Object> {
public Sessions_TurnSummary withEndedAt(String value) { put("ended_at",value);return this; }
public Sessions_TurnSummary withError(Object value) { put("error",value);return this; }
public Sessions_TurnSummary withFinalMessage(String value) { put("final_message",value);return this; }
public Sessions_TurnSummary withFinalMessageTruncated(Boolean value) { put("final_message_truncated",value);return this; }
public Sessions_TurnSummary withInterruptReason(String value) { put("interrupt_reason",value);return this; }
public Sessions_TurnSummary withOutputCount(Long value) { put("output_count",value);return this; }
public Sessions_TurnSummary withPendingAction(Object value) { put("pending_action",value);return this; }
public Sessions_TurnSummary withStartedAt(String value) { put("started_at",value);return this; }
public Sessions_TurnSummary withStatus(String value) { put("status",value);return this; }
public Sessions_TurnSummary withStopReason(String value) { put("stop_reason",value);return this; }
public Sessions_TurnSummary withTurnId(String value) { put("turn_id",value);return this; }
}
public static class Sessions_TurnDetail extends LinkedHashMap<String,Object> {
public Sessions_TurnDetail withSchema(String value) { put("$schema",value);return this; }
public Sessions_TurnDetail withEndedAt(String value) { put("ended_at",value);return this; }
public Sessions_TurnDetail withError(Object value) { put("error",value);return this; }
public Sessions_TurnDetail withFinalMessage(String value) { put("final_message",value);return this; }
public Sessions_TurnDetail withInterruptReason(String value) { put("interrupt_reason",value);return this; }
public Sessions_TurnDetail withItems(java.util.List<Models.Sessions_TurnItem> value) { put("items",value);return this; }
public Sessions_TurnDetail withPendingAction(Object value) { put("pending_action",value);return this; }
public Sessions_TurnDetail withSessionId(String value) { put("session_id",value);return this; }
public Sessions_TurnDetail withStartedAt(String value) { put("started_at",value);return this; }
public Sessions_TurnDetail withStatus(String value) { put("status",value);return this; }
public Sessions_TurnDetail withStopReason(String value) { put("stop_reason",value);return this; }
public Sessions_TurnDetail withTurnId(String value) { put("turn_id",value);return this; }
}
public static class Sessions_TurnItem extends LinkedHashMap<String,Object> {}
public static class Sessions_TurnItemFileItem extends LinkedHashMap<String,Object> {
public Sessions_TurnItemFileItem withCreatedAt(String value) { put("created_at",value);return this; }
public Sessions_TurnItemFileItem withFile(Models.Sessions_TurnItemFile value) { put("file",value);return this; }
public Sessions_TurnItemFileItem withToolCallId(String value) { put("tool_call_id",value);return this; }
public Sessions_TurnItemFileItem withType(String value) { put("type",value);return this; }
}
public static class Sessions_TurnItemFile extends LinkedHashMap<String,Object> {
public Sessions_TurnItemFile withAlt(String value) { put("alt",value);return this; }
public Sessions_TurnItemFile withBarnId(String value) { put("barn_id",value);return this; }
public Sessions_TurnItemFile withMimeType(String value) { put("mime_type",value);return this; }
public Sessions_TurnItemFile withPath(String value) { put("path",value);return this; }
public Sessions_TurnItemFile withSize(Long value) { put("size",value);return this; }
}
public static class Sessions_TurnItemWebAppItem extends LinkedHashMap<String,Object> {
public Sessions_TurnItemWebAppItem withCreatedAt(String value) { put("created_at",value);return this; }
public Sessions_TurnItemWebAppItem withToolCallId(String value) { put("tool_call_id",value);return this; }
public Sessions_TurnItemWebAppItem withType(String value) { put("type",value);return this; }
public Sessions_TurnItemWebAppItem withWebApp(Models.Sessions_TurnItemWebApp value) { put("web_app",value);return this; }
}
public static class Sessions_TurnItemWebApp extends LinkedHashMap<String,Object> {
public Sessions_TurnItemWebApp withLivePreview(Boolean value) { put("live_preview",value);return this; }
public Sessions_TurnItemWebApp withPublishedUrl(String value) { put("published_url",value);return this; }
public Sessions_TurnItemWebApp withSourceDir(String value) { put("source_dir",value);return this; }
public Sessions_TurnItemWebApp withStatic(Boolean value) { put("static",value);return this; }
}
public static class Sessions_TurnItemDocumentReviewItem extends LinkedHashMap<String,Object> {
public Sessions_TurnItemDocumentReviewItem withCreatedAt(String value) { put("created_at",value);return this; }
public Sessions_TurnItemDocumentReviewItem withDocumentReview(Models.Sessions_TurnItemDocumentReview value) { put("document_review",value);return this; }
public Sessions_TurnItemDocumentReviewItem withToolCallId(String value) { put("tool_call_id",value);return this; }
public Sessions_TurnItemDocumentReviewItem withType(String value) { put("type",value);return this; }
}
public static class Sessions_TurnItemDocumentReview extends LinkedHashMap<String,Object> {
public Sessions_TurnItemDocumentReview withFindings(java.util.List<String> value) { put("findings",value);return this; }
public Sessions_TurnItemDocumentReview withPath(String value) { put("path",value);return this; }
public Sessions_TurnItemDocumentReview withVerdict(String value) { put("verdict",value);return this; }
}
public static class Sessions_TurnItemUnknownItem extends LinkedHashMap<String,Object> {
public Sessions_TurnItemUnknownItem withCreatedAt(String value) { put("created_at",value);return this; }
public Sessions_TurnItemUnknownItem withToolCallId(String value) { put("tool_call_id",value);return this; }
public Sessions_TurnItemUnknownItem withType(String value) { put("type",value);return this; }
}
public static class Scheduler_ExecutionPage extends LinkedHashMap<String,Object> {
public Scheduler_ExecutionPage withSchema(String value) { put("$schema",value);return this; }
public Scheduler_ExecutionPage withItems(java.util.List<Models.Scheduler_Execution> value) { put("items",value);return this; }
public Scheduler_ExecutionPage withLimit(Long value) { put("limit",value);return this; }
public Scheduler_ExecutionPage withOffset(Long value) { put("offset",value);return this; }
}
public static class Scheduler_Execution extends LinkedHashMap<String,Object> {
public Scheduler_Execution withSchema(String value) { put("$schema",value);return this; }
public Scheduler_Execution withDispatchId(String value) { put("dispatch_id",value);return this; }
public Scheduler_Execution withErrorMessage(String value) { put("error_message",value);return this; }
public Scheduler_Execution withFinishedAt(String value) { put("finished_at",value);return this; }
public Scheduler_Execution withFiredAt(String value) { put("fired_at",value);return this; }
public Scheduler_Execution withId(String value) { put("id",value);return this; }
public Scheduler_Execution withOriginExecutionId(String value) { put("origin_execution_id",value);return this; }
public Scheduler_Execution withOriginScheduledAt(String value) { put("origin_scheduled_at",value);return this; }
public Scheduler_Execution withOwner(Models.Scheduler_Owner value) { put("owner",value);return this; }
public Scheduler_Execution withRunType(String value) { put("run_type",value);return this; }
public Scheduler_Execution withScheduledAt(String value) { put("scheduled_at",value);return this; }
public Scheduler_Execution withStatus(String value) { put("status",value);return this; }
public Scheduler_Execution withTarget(Models.Scheduler_Target value) { put("target",value);return this; }
public Scheduler_Execution withTaskId(String value) { put("task_id",value);return this; }
public Scheduler_Execution withTaskNameSnapshot(String value) { put("task_name_snapshot",value);return this; }
public Scheduler_Execution withTrigger(Models.Scheduler_Trigger value) { put("trigger",value);return this; }
}
public static class Scheduler_Owner extends LinkedHashMap<String,Object> {
public Scheduler_Owner withOrgId(String value) { put("org_id",value);return this; }
public Scheduler_Owner withTeamId(String value) { put("team_id",value);return this; }
public Scheduler_Owner withUserId(String value) { put("user_id",value);return this; }
}
public static class Scheduler_Target extends LinkedHashMap<String,Object> {
public Scheduler_Target withKind(String value) { put("kind",value);return this; }
public Scheduler_Target withPayload(Models.Scheduler_SessionTarget value) { put("payload",value);return this; }
}
public static class Scheduler_SessionTarget extends LinkedHashMap<String,Object> {
public Scheduler_SessionTarget withAgentId(String value) { put("agent_id",value);return this; }
public Scheduler_SessionTarget withDeliveryMode(String value) { put("delivery_mode",value);return this; }
public Scheduler_SessionTarget withFiles(java.util.List<Models.Scheduler_FileRef> value) { put("files",value);return this; }
public Scheduler_SessionTarget withMode(String value) { put("mode",value);return this; }
public Scheduler_SessionTarget withPrompt(String value) { put("prompt",value);return this; }
public Scheduler_SessionTarget withSessionId(String value) { put("session_id",value);return this; }
public Scheduler_SessionTarget withSessionName(String value) { put("session_name",value);return this; }
}
public static class Scheduler_FileRef extends LinkedHashMap<String,Object> {
public Scheduler_FileRef withMimeType(String value) { put("mime_type",value);return this; }
public Scheduler_FileRef withName(String value) { put("name",value);return this; }
public Scheduler_FileRef withOssId(String value) { put("oss_id",value);return this; }
}
public static class Scheduler_Trigger extends LinkedHashMap<String,Object> {
public Scheduler_Trigger withKind(String value) { put("kind",value);return this; }
public Scheduler_Trigger withSpec(Models.Scheduler_TriggerSpec value) { put("spec",value);return this; }
}
public static class Scheduler_TriggerSpec extends LinkedHashMap<String,Object> {
public Scheduler_TriggerSpec withExpr(String value) { put("expr",value);return this; }
public Scheduler_TriggerSpec withFire(String value) { put("fire",value);return this; }
public Scheduler_TriggerSpec withIntervalNs(Long value) { put("interval_ns",value);return this; }
public Scheduler_TriggerSpec withRestDay(Models.Scheduler_RestDayPolicy value) { put("rest_day",value);return this; }
public Scheduler_TriggerSpec withStartFrom(String value) { put("start_from",value);return this; }
public Scheduler_TriggerSpec withTz(String value) { put("tz",value);return this; }
}
public static class Scheduler_RestDayPolicy extends LinkedHashMap<String,Object> {
public Scheduler_RestDayPolicy withEnabled(Boolean value) { put("enabled",value);return this; }
public Scheduler_RestDayPolicy withRegion(String value) { put("region",value);return this; }
public Scheduler_RestDayPolicy withSkipOn(String value) { put("skip_on",value);return this; }
}
public static class Scheduler_ErrorModel extends LinkedHashMap<String,Object> {
public Scheduler_ErrorModel withSchema(String value) { put("$schema",value);return this; }
public Scheduler_ErrorModel withDetail(String value) { put("detail",value);return this; }
public Scheduler_ErrorModel withErrors(java.util.List<Models.Scheduler_ErrorDetail> value) { put("errors",value);return this; }
public Scheduler_ErrorModel withInstance(String value) { put("instance",value);return this; }
public Scheduler_ErrorModel withStatus(Long value) { put("status",value);return this; }
public Scheduler_ErrorModel withTitle(String value) { put("title",value);return this; }
public Scheduler_ErrorModel withType(String value) { put("type",value);return this; }
}
public static class Scheduler_ErrorDetail extends LinkedHashMap<String,Object> {
public Scheduler_ErrorDetail withLocation(String value) { put("location",value);return this; }
public Scheduler_ErrorDetail withMessage(String value) { put("message",value);return this; }
public Scheduler_ErrorDetail withValue(Object value) { put("value",value);return this; }
}
public static class Scheduler_ErrorBody extends LinkedHashMap<String,Object> {
public Scheduler_ErrorBody withSchema(String value) { put("$schema",value);return this; }
public Scheduler_ErrorBody withCode(String value) { put("code",value);return this; }
public Scheduler_ErrorBody withDetail(Object value) { put("detail",value);return this; }
public Scheduler_ErrorBody withMessage(String value) { put("message",value);return this; }
public Scheduler_ErrorBody withTraceId(String value) { put("trace_id",value);return this; }
}
public static class Scheduler_RerunBody extends LinkedHashMap<String,Object> {
public Scheduler_RerunBody withSchema(String value) { put("$schema",value);return this; }
public Scheduler_RerunBody withScheduledAt(String value) { put("scheduled_at",value);return this; }
}
public static class Scheduler_GroupPage extends LinkedHashMap<String,Object> {
public Scheduler_GroupPage withSchema(String value) { put("$schema",value);return this; }
public Scheduler_GroupPage withItems(java.util.List<Models.Scheduler_SessionGroup> value) { put("items",value);return this; }
public Scheduler_GroupPage withLimit(Long value) { put("limit",value);return this; }
public Scheduler_GroupPage withOffset(Long value) { put("offset",value);return this; }
}
public static class Scheduler_SessionGroup extends LinkedHashMap<String,Object> {
public Scheduler_SessionGroup withLatestRunAt(String value) { put("latest_run_at",value);return this; }
public Scheduler_SessionGroup withLatestStatus(String value) { put("latest_status",value);return this; }
public Scheduler_SessionGroup withSessionCount(Long value) { put("session_count",value);return this; }
public Scheduler_SessionGroup withTaskDeleted(Boolean value) { put("task_deleted",value);return this; }
public Scheduler_SessionGroup withTaskEnabled(Boolean value) { put("task_enabled",value);return this; }
public Scheduler_SessionGroup withTaskId(String value) { put("task_id",value);return this; }
public Scheduler_SessionGroup withTaskName(String value) { put("task_name",value);return this; }
}
public static class Scheduler_DeleteGroupResult extends LinkedHashMap<String,Object> {
public Scheduler_DeleteGroupResult withSchema(String value) { put("$schema",value);return this; }
public Scheduler_DeleteGroupResult withDeletedCount(Long value) { put("deleted_count",value);return this; }
}
public static class Scheduler_SessionPage extends LinkedHashMap<String,Object> {
public Scheduler_SessionPage withSchema(String value) { put("$schema",value);return this; }
public Scheduler_SessionPage withItems(java.util.List<Models.Scheduler_TaskSession> value) { put("items",value);return this; }
public Scheduler_SessionPage withLimit(Long value) { put("limit",value);return this; }
public Scheduler_SessionPage withOffset(Long value) { put("offset",value);return this; }
}
public static class Scheduler_TaskSession extends LinkedHashMap<String,Object> {
public Scheduler_TaskSession withPinned(Boolean value) { put("pinned",value);return this; }
public Scheduler_TaskSession withRunAt(String value) { put("run_at",value);return this; }
public Scheduler_TaskSession withSessionId(String value) { put("session_id",value);return this; }
public Scheduler_TaskSession withSessionName(String value) { put("session_name",value);return this; }
public Scheduler_TaskSession withStatus(String value) { put("status",value);return this; }
}
public static class Scheduler_TaskPage extends LinkedHashMap<String,Object> {
public Scheduler_TaskPage withSchema(String value) { put("$schema",value);return this; }
public Scheduler_TaskPage withItems(java.util.List<Models.Scheduler_Task> value) { put("items",value);return this; }
public Scheduler_TaskPage withLimit(Long value) { put("limit",value);return this; }
public Scheduler_TaskPage withOffset(Long value) { put("offset",value);return this; }
}
public static class Scheduler_Task extends LinkedHashMap<String,Object> {
public Scheduler_Task withSchema(String value) { put("$schema",value);return this; }
public Scheduler_Task withCreatedAt(String value) { put("created_at",value);return this; }
public Scheduler_Task withDeleteAfterRun(Boolean value) { put("delete_after_run",value);return this; }
public Scheduler_Task withDescription(String value) { put("description",value);return this; }
public Scheduler_Task withId(String value) { put("id",value);return this; }
public Scheduler_Task withName(String value) { put("name",value);return this; }
public Scheduler_Task withNextFireAt(String value) { put("next_fire_at",value);return this; }
public Scheduler_Task withOwner(Models.Scheduler_Owner value) { put("owner",value);return this; }
public Scheduler_Task withScheduleBy(String value) { put("schedule_by",value);return this; }
public Scheduler_Task withStatus(String value) { put("status",value);return this; }
public Scheduler_Task withTarget(Models.Scheduler_Target value) { put("target",value);return this; }
public Scheduler_Task withTrigger(Models.Scheduler_Trigger value) { put("trigger",value);return this; }
public Scheduler_Task withUpdatedAt(String value) { put("updated_at",value);return this; }
}
public static class Scheduler_ScheduledTaskCreateRequest extends LinkedHashMap<String,Object> {
public Scheduler_ScheduledTaskCreateRequest withSchema(String value) { put("$schema",value);return this; }
public Scheduler_ScheduledTaskCreateRequest withDeleteAfterRun(Boolean value) { put("delete_after_run",value);return this; }
public Scheduler_ScheduledTaskCreateRequest withDescription(String value) { put("description",value);return this; }
public Scheduler_ScheduledTaskCreateRequest withName(String value) { put("name",value);return this; }
public Scheduler_ScheduledTaskCreateRequest withOwner(Object value) { put("owner",value);return this; }
public Scheduler_ScheduledTaskCreateRequest withScheduleBy(String value) { put("schedule_by",value);return this; }
public Scheduler_ScheduledTaskCreateRequest withStatus(String value) { put("status",value);return this; }
public Scheduler_ScheduledTaskCreateRequest withTarget(Models.Scheduler_Target value) { put("target",value);return this; }
public Scheduler_ScheduledTaskCreateRequest withTrigger(Models.Scheduler_Trigger value) { put("trigger",value);return this; }
}
public static class Scheduler_TaskPatch extends LinkedHashMap<String,Object> {
public Scheduler_TaskPatch withSchema(String value) { put("$schema",value);return this; }
public Scheduler_TaskPatch withDeleteAfterRun(Boolean value) { put("delete_after_run",value);return this; }
public Scheduler_TaskPatch withDescription(String value) { put("description",value);return this; }
public Scheduler_TaskPatch withName(String value) { put("name",value);return this; }
public Scheduler_TaskPatch withStatus(String value) { put("status",value);return this; }
public Scheduler_TaskPatch withTarget(Models.Scheduler_Target value) { put("target",value);return this; }
public Scheduler_TaskPatch withTrigger(Models.Scheduler_Trigger value) { put("trigger",value);return this; }
}
public static class Scheduler_ExecPage extends LinkedHashMap<String,Object> {
public Scheduler_ExecPage withSchema(String value) { put("$schema",value);return this; }
public Scheduler_ExecPage withItems(java.util.List<Models.Scheduler_Execution> value) { put("items",value);return this; }
public Scheduler_ExecPage withLimit(Long value) { put("limit",value);return this; }
public Scheduler_ExecPage withOffset(Long value) { put("offset",value);return this; }
}
public static class Assets_OpenapiconnectorEmptyAuthorizationBody extends LinkedHashMap<String,Object> {
public Assets_OpenapiconnectorEmptyAuthorizationBody withSchema(String value) { put("$schema",value);return this; }
}
public static class Assets_WebassetsConnectionResponse extends LinkedHashMap<String,Object> {
public Assets_WebassetsConnectionResponse withSchema(String value) { put("$schema",value);return this; }
public Assets_WebassetsConnectionResponse withAttemptId(String value) { put("attempt_id",value);return this; }
public Assets_WebassetsConnectionResponse withAuthRevision(String value) { put("auth_revision",value);return this; }
public Assets_WebassetsConnectionResponse withAuthType(String value) { put("auth_type",value);return this; }
public Assets_WebassetsConnectionResponse withAuthorizationMode(String value) { put("authorization_mode",value);return this; }
public Assets_WebassetsConnectionResponse withAuthorizedAttemptId(String value) { put("authorized_attempt_id",value);return this; }
public Assets_WebassetsConnectionResponse withCanAuthorize(Boolean value) { put("can_authorize",value);return this; }
public Assets_WebassetsConnectionResponse withCanUse(Boolean value) { put("can_use",value);return this; }
public Assets_WebassetsConnectionResponse withCleanupPending(Boolean value) { put("cleanup_pending",value);return this; }
public Assets_WebassetsConnectionResponse withConfigurationRevision(Long value) { put("configuration_revision",value);return this; }
public Assets_WebassetsConnectionResponse withConnected(Boolean value) { put("connected",value);return this; }
public Assets_WebassetsConnectionResponse withConnectionId(String value) { put("connection_id",value);return this; }
public Assets_WebassetsConnectionResponse withOperationId(String value) { put("operation_id",value);return this; }
public Assets_WebassetsConnectionResponse withOperationPending(Boolean value) { put("operation_pending",value);return this; }
public Assets_WebassetsConnectionResponse withOperationStatus(String value) { put("operation_status",value);return this; }
public Assets_WebassetsConnectionResponse withStateAvailable(Boolean value) { put("state_available",value);return this; }
public Assets_WebassetsConnectionResponse withStateEtag(String value) { put("state_etag",value);return this; }
public Assets_WebassetsConnectionResponse withUnavailableReason(String value) { put("unavailable_reason",value);return this; }
public Assets_WebassetsConnectionResponse withUserEnabled(Boolean value) { put("user_enabled",value);return this; }
}
public static class Assets_OpenapiErrorResponse extends LinkedHashMap<String,Object> {
public Assets_OpenapiErrorResponse withSchema(String value) { put("$schema",value);return this; }
public Assets_OpenapiErrorResponse withCode(String value) { put("code",value);return this; }
public Assets_OpenapiErrorResponse withDetail(String value) { put("detail",value);return this; }
public Assets_OpenapiErrorResponse withDetails(Models.Assets_OpenapiErrorDetails value) { put("details",value);return this; }
public Assets_OpenapiErrorResponse withError(String value) { put("error",value);return this; }
}
public static class Assets_OpenapiErrorDetails extends LinkedHashMap<String,Object> {
public Assets_OpenapiErrorDetails withField(String value) { put("field",value);return this; }
public Assets_OpenapiErrorDetails withReason(String value) { put("reason",value);return this; }
public Assets_OpenapiErrorDetails withSuggestion(String value) { put("suggestion",value);return this; }
}
public static class Assets_OpenapiadmissionErrorBody extends LinkedHashMap<String,Object> {
public Assets_OpenapiadmissionErrorBody withCode(String value) { put("code",value);return this; }
public Assets_OpenapiadmissionErrorBody withDetail(String value) { put("detail",value);return this; }
public Assets_OpenapiadmissionErrorBody withError(String value) { put("error",value);return this; }
public Assets_OpenapiadmissionErrorBody withRequestId(String value) { put("request_id",value);return this; }
}
public static class Assets_WebassetsCompleteAuthorizationRequest extends LinkedHashMap<String,Object> {
public Assets_WebassetsCompleteAuthorizationRequest withSchema(String value) { put("$schema",value);return this; }
public Assets_WebassetsCompleteAuthorizationRequest withApiKey(String value) { put("api_key",value);return this; }
public Assets_WebassetsCompleteAuthorizationRequest withConnectionId(String value) { put("connection_id",value);return this; }
}
public static class Assets_WebassetsConnectResponse extends LinkedHashMap<String,Object> {
public Assets_WebassetsConnectResponse withSchema(String value) { put("$schema",value);return this; }
public Assets_WebassetsConnectResponse withAttemptId(String value) { put("attempt_id",value);return this; }
public Assets_WebassetsConnectResponse withAuthRevision(String value) { put("auth_revision",value);return this; }
public Assets_WebassetsConnectResponse withClientReturnUri(String value) { put("client_return_uri",value);return this; }
public Assets_WebassetsConnectResponse withConnectLink(String value) { put("connect_link",value);return this; }
public Assets_WebassetsConnectResponse withExpiresAt(String value) { put("expires_at",value);return this; }
public Assets_WebassetsConnectResponse withProviderConfigKey(String value) { put("provider_config_key",value);return this; }
public Assets_WebassetsConnectResponse withSessionReissued(Boolean value) { put("session_reissued",value);return this; }
public Assets_WebassetsConnectResponse withStateEtag(String value) { put("state_etag",value);return this; }
public Assets_WebassetsConnectResponse withToken(String value) { put("token",value);return this; }
}
public static class Assets_ManagedresourcePage extends LinkedHashMap<String,Object> {
public Assets_ManagedresourcePage withSchema(String value) { put("$schema",value);return this; }
public Assets_ManagedresourcePage withData(java.util.List<Models.Assets_ManagedresourceView> value) { put("data",value);return this; }
public Assets_ManagedresourcePage withNextPage(String value) { put("next_page",value);return this; }
}
public static class Assets_ManagedresourceView extends LinkedHashMap<String,Object> {
public Assets_ManagedresourceView withSchema(String value) { put("$schema",value);return this; }
public Assets_ManagedresourceView withConfig(Models.Assets_ManagedresourceCloudConfig value) { put("config",value);return this; }
public Assets_ManagedresourceView withDependencies(java.util.List<Models.Assets_ManagedresourceDependencySummary> value) { put("dependencies",value);return this; }
public Assets_ManagedresourceView withDescription(String value) { put("description",value);return this; }
public Assets_ManagedresourceView withExpertKitIds(java.util.List<String> value) { put("expert_kit_ids",value);return this; }
public Assets_ManagedresourceView withId(String value) { put("id",value);return this; }
public Assets_ManagedresourceView withModel(Models.Assets_ManagedresourceModel value) { put("model",value);return this; }
public Assets_ManagedresourceView withName(String value) { put("name",value);return this; }
public Assets_ManagedresourceView withSkills(java.util.List<Models.Assets_ManagedresourceSkill> value) { put("skills",value);return this; }
public Assets_ManagedresourceView withTools(java.util.List<Models.Assets_ManagedresourceTool> value) { put("tools",value);return this; }
public Assets_ManagedresourceView withVersion(Long value) { put("version",value);return this; }
}
public static class Assets_ManagedresourceCloudConfig extends LinkedHashMap<String,Object> {
public Assets_ManagedresourceCloudConfig withPackages(Models.Assets_ManagedresourcePackages value) { put("packages",value);return this; }
public Assets_ManagedresourceCloudConfig withType(String value) { put("type",value);return this; }
}
public static class Assets_ManagedresourcePackages extends LinkedHashMap<String,Object> {
public Assets_ManagedresourcePackages withApt(java.util.List<String> value) { put("apt",value);return this; }
public Assets_ManagedresourcePackages withGo(java.util.List<String> value) { put("go",value);return this; }
public Assets_ManagedresourcePackages withNpm(java.util.List<String> value) { put("npm",value);return this; }
public Assets_ManagedresourcePackages withPip(java.util.List<String> value) { put("pip",value);return this; }
public Assets_ManagedresourcePackages withType(String value) { put("type",value);return this; }
}
public static class Assets_ManagedresourceDependencySummary extends LinkedHashMap<String,Object> {
public Assets_ManagedresourceDependencySummary withId(String value) { put("id",value);return this; }
public Assets_ManagedresourceDependencySummary withKind(String value) { put("kind",value);return this; }
public Assets_ManagedresourceDependencySummary withName(String value) { put("name",value);return this; }
public Assets_ManagedresourceDependencySummary withVersion(String value) { put("version",value);return this; }
}
public static class Assets_ManagedresourceModel extends LinkedHashMap<String,Object> {
public Assets_ManagedresourceModel withId(String value) { put("id",value);return this; }
}
public static class Assets_ManagedresourceSkill extends LinkedHashMap<String,Object> {
public Assets_ManagedresourceSkill withSkillId(String value) { put("skill_id",value);return this; }
public Assets_ManagedresourceSkill withType(String value) { put("type",value);return this; }
public Assets_ManagedresourceSkill withVersion(String value) { put("version",value);return this; }
}
public static class Assets_ManagedresourceTool extends LinkedHashMap<String,Object> {
public Assets_ManagedresourceTool withConfigs(java.util.List<Models.Assets_ManagedresourceToolOverride> value) { put("configs",value);return this; }
public Assets_ManagedresourceTool withDefaultConfig(Models.Assets_ManagedresourceToolRule value) { put("default_config",value);return this; }
public Assets_ManagedresourceTool withType(String value) { put("type",value);return this; }
}
public static class Assets_ManagedresourceToolOverride extends LinkedHashMap<String,Object> {
public Assets_ManagedresourceToolOverride withEnabled(Boolean value) { put("enabled",value);return this; }
public Assets_ManagedresourceToolOverride withName(String value) { put("name",value);return this; }
public Assets_ManagedresourceToolOverride withPermissionPolicy(Models.Assets_ManagedresourceToolPermission value) { put("permission_policy",value);return this; }
public Assets_ManagedresourceToolOverride withType(String value) { put("type",value);return this; }
}
public static class Assets_ManagedresourceToolPermission extends LinkedHashMap<String,Object> {
public Assets_ManagedresourceToolPermission withType(String value) { put("type",value);return this; }
}
public static class Assets_ManagedresourceToolRule extends LinkedHashMap<String,Object> {
public Assets_ManagedresourceToolRule withEnabled(Boolean value) { put("enabled",value);return this; }
public Assets_ManagedresourceToolRule withPermissionPolicy(Models.Assets_ManagedresourceToolPermission value) { put("permission_policy",value);return this; }
}
public static class Assets_ErrorModel extends LinkedHashMap<String,Object> {
public Assets_ErrorModel withSchema(String value) { put("$schema",value);return this; }
public Assets_ErrorModel withDetail(String value) { put("detail",value);return this; }
public Assets_ErrorModel withErrors(java.util.List<Models.Assets_ErrorDetail> value) { put("errors",value);return this; }
public Assets_ErrorModel withInstance(String value) { put("instance",value);return this; }
public Assets_ErrorModel withStatus(Long value) { put("status",value);return this; }
public Assets_ErrorModel withTitle(String value) { put("title",value);return this; }
public Assets_ErrorModel withType(String value) { put("type",value);return this; }
}
public static class Assets_ErrorDetail extends LinkedHashMap<String,Object> {
public Assets_ErrorDetail withLocation(String value) { put("location",value);return this; }
public Assets_ErrorDetail withMessage(String value) { put("message",value);return this; }
public Assets_ErrorDetail withValue(Object value) { put("value",value);return this; }
}
public static class Assets_WebassetsManagedSelection extends LinkedHashMap<String,Object> {
public Assets_WebassetsManagedSelection withSchema(String value) { put("$schema",value);return this; }
public Assets_WebassetsManagedSelection withAcceptedOptionalDigest(String value) { put("accepted_optional_digest",value);return this; }
public Assets_WebassetsManagedSelection withAgentId(String value) { put("agent_id",value);return this; }
public Assets_WebassetsManagedSelection withAgentVersion(Long value) { put("agent_version",value);return this; }
public Assets_WebassetsManagedSelection withExpectedBundleDigest(String value) { put("expected_bundle_digest",value);return this; }
}
public static class Assets_WebassetsManagedPreflight extends LinkedHashMap<String,Object> {
public Assets_WebassetsManagedPreflight withSchema(String value) { put("$schema",value);return this; }
public Assets_WebassetsManagedPreflight withAgentVersion(Long value) { put("agent_version",value);return this; }
public Assets_WebassetsManagedPreflight withBundleDigest(String value) { put("bundle_digest",value);return this; }
public Assets_WebassetsManagedPreflight withDependencies(java.util.List<Models.Assets_ManagedresourcePreflightDependency> value) { put("dependencies",value);return this; }
public Assets_WebassetsManagedPreflight withOptionalConfirmationDigest(String value) { put("optional_confirmation_digest",value);return this; }
public Assets_WebassetsManagedPreflight withReady(Boolean value) { put("ready",value);return this; }
}
public static class Assets_ManagedresourcePreflightDependency extends LinkedHashMap<String,Object> {
public Assets_ManagedresourcePreflightDependency withAuthType(String value) { put("auth_type",value);return this; }
public Assets_ManagedresourcePreflightDependency withCanAuthorize(Boolean value) { put("can_authorize",value);return this; }
public Assets_ManagedresourcePreflightDependency withConnectorId(String value) { put("connector_id",value);return this; }
public Assets_ManagedresourcePreflightDependency withIdentityMode(String value) { put("identity_mode",value);return this; }
public Assets_ManagedresourcePreflightDependency withKind(String value) { put("kind",value);return this; }
public Assets_ManagedresourcePreflightDependency withName(String value) { put("name",value);return this; }
public Assets_ManagedresourcePreflightDependency withOrigin(String value) { put("origin",value);return this; }
public Assets_ManagedresourcePreflightDependency withReady(Boolean value) { put("ready",value);return this; }
public Assets_ManagedresourcePreflightDependency withReason(String value) { put("reason",value);return this; }
public Assets_ManagedresourcePreflightDependency withRequiredPermissions(java.util.List<String> value) { put("required_permissions",value);return this; }
public Assets_ManagedresourcePreflightDependency withRequirement(String value) { put("requirement",value);return this; }
public Assets_ManagedresourcePreflightDependency withResourceRef(String value) { put("resource_ref",value);return this; }
public Assets_ManagedresourcePreflightDependency withRevision(Long value) { put("revision",value);return this; }
public Assets_ManagedresourcePreflightDependency withSources(java.util.List<Models.Assets_ManagedresourceDependencySource> value) { put("sources",value);return this; }
}
public static class Assets_ManagedresourceDependencySource extends LinkedHashMap<String,Object> {
public Assets_ManagedresourceDependencySource withId(String value) { put("id",value);return this; }
public Assets_ManagedresourceDependencySource withKind(String value) { put("kind",value);return this; }
public Assets_ManagedresourceDependencySource withName(String value) { put("name",value);return this; }
public Assets_ManagedresourceDependencySource withRequirement(String value) { put("requirement",value);return this; }
public Assets_ManagedresourceDependencySource withVersion(String value) { put("version",value);return this; }
}
public static class Assets_ConnectorAppBuiltinConnectorList extends LinkedHashMap<String,Object> {
public Assets_ConnectorAppBuiltinConnectorList withSchema(String value) { put("$schema",value);return this; }
public Assets_ConnectorAppBuiltinConnectorList withItems(java.util.List<Models.Assets_ConnectorAppBuiltinConnector> value) { put("items",value);return this; }
}
public static class Assets_ConnectorAppBuiltinConnector extends LinkedHashMap<String,Object> {
public Assets_ConnectorAppBuiltinConnector withSchema(String value) { put("$schema",value);return this; }
public Assets_ConnectorAppBuiltinConnector withBuiltinKey(String value) { put("builtin_key",value);return this; }
public Assets_ConnectorAppBuiltinConnector withCapabilities(Models.Assets_ConnectorAppBuiltinCapabilities value) { put("capabilities",value);return this; }
public Assets_ConnectorAppBuiltinConnector withDescription(String value) { put("description",value);return this; }
public Assets_ConnectorAppBuiltinConnector withDescriptionCn(String value) { put("description_cn",value);return this; }
public Assets_ConnectorAppBuiltinConnector withId(String value) { put("id",value);return this; }
public Assets_ConnectorAppBuiltinConnector withName(String value) { put("name",value);return this; }
public Assets_ConnectorAppBuiltinConnector withNameCn(String value) { put("name_cn",value);return this; }
public Assets_ConnectorAppBuiltinConnector withSourceType(String value) { put("source_type",value);return this; }
public Assets_ConnectorAppBuiltinConnector withState(Models.Assets_ConnectorAppBuiltinState value) { put("state",value);return this; }
public Assets_ConnectorAppBuiltinConnector withSupportStatus(String value) { put("support_status",value);return this; }
public Assets_ConnectorAppBuiltinConnector withSupportedSurfaces(java.util.List<String> value) { put("supported_surfaces",value);return this; }
public Assets_ConnectorAppBuiltinConnector withSurfaceCode(String value) { put("surface_code",value);return this; }
}
public static class Assets_ConnectorAppBuiltinCapabilities extends LinkedHashMap<String,Object> {
public Assets_ConnectorAppBuiltinCapabilities withCanAuthorize(Boolean value) { put("can_authorize",value);return this; }
public Assets_ConnectorAppBuiltinCapabilities withCanInstall(Boolean value) { put("can_install",value);return this; }
public Assets_ConnectorAppBuiltinCapabilities withCanToggle(Boolean value) { put("can_toggle",value);return this; }
public Assets_ConnectorAppBuiltinCapabilities withCanUninstall(Boolean value) { put("can_uninstall",value);return this; }
public Assets_ConnectorAppBuiltinCapabilities withCanUse(Boolean value) { put("can_use",value);return this; }
}
public static class Assets_ConnectorAppBuiltinState extends LinkedHashMap<String,Object> {
public Assets_ConnectorAppBuiltinState withAuthMode(String value) { put("auth_mode",value);return this; }
public Assets_ConnectorAppBuiltinState withAuthRevision(String value) { put("auth_revision",value);return this; }
public Assets_ConnectorAppBuiltinState withAvailable(Boolean value) { put("available",value);return this; }
public Assets_ConnectorAppBuiltinState withCanAuthorize(Boolean value) { put("can_authorize",value);return this; }
public Assets_ConnectorAppBuiltinState withCanInstall(Boolean value) { put("can_install",value);return this; }
public Assets_ConnectorAppBuiltinState withCanToggle(Boolean value) { put("can_toggle",value);return this; }
public Assets_ConnectorAppBuiltinState withCanUninstall(Boolean value) { put("can_uninstall",value);return this; }
public Assets_ConnectorAppBuiltinState withConfigured(Boolean value) { put("configured",value);return this; }
public Assets_ConnectorAppBuiltinState withConnected(Boolean value) { put("connected",value);return this; }
public Assets_ConnectorAppBuiltinState withEnabled(Boolean value) { put("enabled",value);return this; }
public Assets_ConnectorAppBuiltinState withInstalled(Boolean value) { put("installed",value);return this; }
public Assets_ConnectorAppBuiltinState withPending(Boolean value) { put("pending",value);return this; }
public Assets_ConnectorAppBuiltinState withStateEtag(String value) { put("state_etag",value);return this; }
public Assets_ConnectorAppBuiltinState withUnavailableReason(String value) { put("unavailable_reason",value);return this; }
}
public static class Assets_WebassetsBuiltinConfigurationRequest extends LinkedHashMap<String,Object> {
public Assets_WebassetsBuiltinConfigurationRequest withSchema(String value) { put("$schema",value);return this; }
public Assets_WebassetsBuiltinConfigurationRequest withBotId(String value) { put("bot_id",value);return this; }
public Assets_WebassetsBuiltinConfigurationRequest withBotSecret(String value) { put("bot_secret",value);return this; }
}
public static class Assets_WebassetsMutationResult extends LinkedHashMap<String,Object> {
public Assets_WebassetsMutationResult withSchema(String value) { put("$schema",value);return this; }
public Assets_WebassetsMutationResult withResource(Models.Assets_WebassetsResource value) { put("resource",value);return this; }
public Assets_WebassetsMutationResult withStateEtag(String value) { put("state_etag",value);return this; }
}
public static class Assets_WebassetsResource extends LinkedHashMap<String,Object> {
public Assets_WebassetsResource withConfirmedGeneration(String value) { put("confirmed_generation",value);return this; }
public Assets_WebassetsResource withEnabled(Boolean value) { put("enabled",value);return this; }
public Assets_WebassetsResource withId(String value) { put("id",value);return this; }
public Assets_WebassetsResource withLifecycleEpoch(Long value) { put("lifecycle_epoch",value);return this; }
public Assets_WebassetsResource withManualInstall(Models.Assets_WebassetsInstallation value) { put("manual_install",value);return this; }
public Assets_WebassetsResource withOrigin(String value) { put("origin",value);return this; }
public Assets_WebassetsResource withResourceType(String value) { put("resource_type",value);return this; }
}
public static class Assets_WebassetsInstallation extends LinkedHashMap<String,Object> {
public Assets_WebassetsInstallation withInstallationId(String value) { put("installation_id",value);return this; }
public Assets_WebassetsInstallation withRegisteredAt(String value) { put("registered_at",value);return this; }
public Assets_WebassetsInstallation withSourceChannel(String value) { put("source_channel",value);return this; }
public Assets_WebassetsInstallation withSourceMarketItemId(String value) { put("source_market_item_id",value);return this; }
}
public static class Assets_EnterprisemarketAppAssetListResponse extends LinkedHashMap<String,Object> {
public Assets_EnterprisemarketAppAssetListResponse withSchema(String value) { put("$schema",value);return this; }
public Assets_EnterprisemarketAppAssetListResponse withItems(java.util.List<Models.Assets_EnterprisemarketAppAsset> value) { put("items",value);return this; }
public Assets_EnterprisemarketAppAssetListResponse withPage(Models.Assets_CatalogsourcePage value) { put("page",value);return this; }
}
public static class Assets_EnterprisemarketAppAsset extends LinkedHashMap<String,Object> {
public Assets_EnterprisemarketAppAsset withSchema(String value) { put("$schema",value);return this; }
public Assets_EnterprisemarketAppAsset withAuthType(String value) { put("auth_type",value);return this; }
public Assets_EnterprisemarketAppAsset withAutoProvided(Boolean value) { put("auto_provided",value);return this; }
public Assets_EnterprisemarketAppAsset withCapabilities(Models.Assets_EnterprisemarketAppAssetCapabilities value) { put("capabilities",value);return this; }
public Assets_EnterprisemarketAppAsset withCategory(String value) { put("category",value);return this; }
public Assets_EnterprisemarketAppAsset withConnectionStatus(String value) { put("connection_status",value);return this; }
public Assets_EnterprisemarketAppAsset withConnectorUpdate(Models.Assets_EnterprisemarketAppConnectorUpdate value) { put("connector_update",value);return this; }
public Assets_EnterprisemarketAppAsset withCreatorNickname(String value) { put("creator_nickname",value);return this; }
public Assets_EnterprisemarketAppAsset withDependencies(Models.Assets_EnterprisemarketAppAssetDependencies value) { put("dependencies",value);return this; }
public Assets_EnterprisemarketAppAsset withDescription(String value) { put("description",value);return this; }
public Assets_EnterprisemarketAppAsset withDescriptionCn(String value) { put("description_cn",value);return this; }
public Assets_EnterprisemarketAppAsset withIconUrl(String value) { put("icon_url",value);return this; }
public Assets_EnterprisemarketAppAsset withId(String value) { put("id",value);return this; }
public Assets_EnterprisemarketAppAsset withInstallCount(Long value) { put("install_count",value);return this; }
public Assets_EnterprisemarketAppAsset withManualInstalled(String value) { put("manual_installed",value);return this; }
public Assets_EnterprisemarketAppAsset withMarketItemId(String value) { put("market_item_id",value);return this; }
public Assets_EnterprisemarketAppAsset withName(String value) { put("name",value);return this; }
public Assets_EnterprisemarketAppAsset withNameCn(String value) { put("name_cn",value);return this; }
public Assets_EnterprisemarketAppAsset withNameEn(String value) { put("name_en",value);return this; }
public Assets_EnterprisemarketAppAsset withOrigin(String value) { put("origin",value);return this; }
public Assets_EnterprisemarketAppAsset withPreparation(Models.Assets_WebassetsPreparation value) { put("preparation",value);return this; }
public Assets_EnterprisemarketAppAsset withRequiresAuth(Boolean value) { put("requires_auth",value);return this; }
public Assets_EnterprisemarketAppAsset withResourceType(String value) { put("resource_type",value);return this; }
public Assets_EnterprisemarketAppAsset withStateEtag(String value) { put("state_etag",value);return this; }
public Assets_EnterprisemarketAppAsset withSupportedSurfaces(java.util.List<String> value) { put("supported_surfaces",value);return this; }
public Assets_EnterprisemarketAppAsset withSurfaceCode(String value) { put("surface_code",value);return this; }
public Assets_EnterprisemarketAppAsset withUnavailableReason(String value) { put("unavailable_reason",value);return this; }
public Assets_EnterprisemarketAppAsset withUserEnabled(String value) { put("user_enabled",value);return this; }
public Assets_EnterprisemarketAppAsset withVersion(String value) { put("version",value);return this; }
}
public static class Assets_EnterprisemarketAppAssetCapabilities extends LinkedHashMap<String,Object> {
public Assets_EnterprisemarketAppAssetCapabilities withCanAuthorize(Boolean value) { put("can_authorize",value);return this; }
public Assets_EnterprisemarketAppAssetCapabilities withCanInstall(Boolean value) { put("can_install",value);return this; }
public Assets_EnterprisemarketAppAssetCapabilities withCanToggle(Boolean value) { put("can_toggle",value);return this; }
public Assets_EnterprisemarketAppAssetCapabilities withCanUninstall(Boolean value) { put("can_uninstall",value);return this; }
public Assets_EnterprisemarketAppAssetCapabilities withCanUse(Boolean value) { put("can_use",value);return this; }
}
public static class Assets_EnterprisemarketAppConnectorUpdate extends LinkedHashMap<String,Object> {
public Assets_EnterprisemarketAppConnectorUpdate withCanUpdate(Boolean value) { put("can_update",value);return this; }
public Assets_EnterprisemarketAppConnectorUpdate withInstalledReleaseId(String value) { put("installed_release_id",value);return this; }
public Assets_EnterprisemarketAppConnectorUpdate withInstalledVersion(String value) { put("installed_version",value);return this; }
public Assets_EnterprisemarketAppConnectorUpdate withTarget(Models.Assets_EnterprisemarketAppConnectorRelease value) { put("target",value);return this; }
public Assets_EnterprisemarketAppConnectorUpdate withUpdateAvailable(Boolean value) { put("update_available",value);return this; }
}
public static class Assets_EnterprisemarketAppConnectorRelease extends LinkedHashMap<String,Object> {
public Assets_EnterprisemarketAppConnectorRelease withReleaseId(String value) { put("release_id",value);return this; }
public Assets_EnterprisemarketAppConnectorRelease withRevision(Long value) { put("revision",value);return this; }
public Assets_EnterprisemarketAppConnectorRelease withVersion(String value) { put("version",value);return this; }
}
public static class Assets_EnterprisemarketAppAssetDependencies extends LinkedHashMap<String,Object> {
public Assets_EnterprisemarketAppAssetDependencies withCommandCount(Long value) { put("command_count",value);return this; }
public Assets_EnterprisemarketAppAssetDependencies withConnectorCount(Long value) { put("connector_count",value);return this; }
public Assets_EnterprisemarketAppAssetDependencies withConnectors(java.util.List<Models.Assets_EnterprisemarketAppConnectorDependency> value) { put("connectors",value);return this; }
public Assets_EnterprisemarketAppAssetDependencies withSkillCount(Long value) { put("skill_count",value);return this; }
}
public static class Assets_EnterprisemarketAppConnectorDependency extends LinkedHashMap<String,Object> {
public Assets_EnterprisemarketAppConnectorDependency withAuthType(String value) { put("auth_type",value);return this; }
public Assets_EnterprisemarketAppConnectorDependency withCanAuthorize(Boolean value) { put("can_authorize",value);return this; }
public Assets_EnterprisemarketAppConnectorDependency withCanToggle(Boolean value) { put("can_toggle",value);return this; }
public Assets_EnterprisemarketAppConnectorDependency withCanUse(Boolean value) { put("can_use",value);return this; }
public Assets_EnterprisemarketAppConnectorDependency withConnectionStatus(String value) { put("connection_status",value);return this; }
public Assets_EnterprisemarketAppConnectorDependency withId(String value) { put("id",value);return this; }
public Assets_EnterprisemarketAppConnectorDependency withMarketItemId(String value) { put("market_item_id",value);return this; }
public Assets_EnterprisemarketAppConnectorDependency withName(String value) { put("name",value);return this; }
public Assets_EnterprisemarketAppConnectorDependency withOrigin(String value) { put("origin",value);return this; }
public Assets_EnterprisemarketAppConnectorDependency withRequired(Boolean value) { put("required",value);return this; }
public Assets_EnterprisemarketAppConnectorDependency withStateEtag(String value) { put("state_etag",value);return this; }
public Assets_EnterprisemarketAppConnectorDependency withUserEnabled(String value) { put("user_enabled",value);return this; }
}
public static class Assets_WebassetsPreparation extends LinkedHashMap<String,Object> {
public Assets_WebassetsPreparation withObservedAt(String value) { put("observed_at",value);return this; }
public Assets_WebassetsPreparation withState(String value) { put("state",value);return this; }
public Assets_WebassetsPreparation withVersion(String value) { put("version",value);return this; }
}
public static class Assets_CatalogsourcePage extends LinkedHashMap<String,Object> {
public Assets_CatalogsourcePage withCurrentPage(Long value) { put("current_page",value);return this; }
public Assets_CatalogsourcePage withLastPage(Long value) { put("last_page",value);return this; }
public Assets_CatalogsourcePage withNextPage(Long value) { put("next_page",value);return this; }
public Assets_CatalogsourcePage withPageSize(Long value) { put("page_size",value);return this; }
public Assets_CatalogsourcePage withPrevPage(Long value) { put("prev_page",value);return this; }
public Assets_CatalogsourcePage withTotalSize(Long value) { put("total_size",value);return this; }
}
public static class Assets_SubmissionListResponse extends LinkedHashMap<String,Object> {
public Assets_SubmissionListResponse withSchema(String value) { put("$schema",value);return this; }
public Assets_SubmissionListResponse withItems(java.util.List<Models.Assets_SubmissionResponse> value) { put("items",value);return this; }
public Assets_SubmissionListResponse withNextCursor(String value) { put("next_cursor",value);return this; }
public Assets_SubmissionListResponse withPage(Long value) { put("page",value);return this; }
public Assets_SubmissionListResponse withPageSize(Long value) { put("page_size",value);return this; }
public Assets_SubmissionListResponse withTotalPages(Long value) { put("total_pages",value);return this; }
public Assets_SubmissionListResponse withTotalRows(Long value) { put("total_rows",value);return this; }
}
public static class Assets_SubmissionResponse extends LinkedHashMap<String,Object> {
public Assets_SubmissionResponse withSchema(String value) { put("$schema",value);return this; }
public Assets_SubmissionResponse withCapabilities(Models.Assets_SubmissionReviewCapabilities value) { put("capabilities",value);return this; }
public Assets_SubmissionResponse withChangeType(String value) { put("change_type",value);return this; }
public Assets_SubmissionResponse withCreatedAt(String value) { put("created_at",value);return this; }
public Assets_SubmissionResponse withId(String value) { put("id",value);return this; }
public Assets_SubmissionResponse withRejectReason(String value) { put("reject_reason",value);return this; }
public Assets_SubmissionResponse withResourceId(String value) { put("resource_id",value);return this; }
public Assets_SubmissionResponse withResourceIdentity(String value) { put("resource_identity",value);return this; }
public Assets_SubmissionResponse withResourceType(String value) { put("resource_type",value);return this; }
public Assets_SubmissionResponse withReviewedAt(String value) { put("reviewed_at",value);return this; }
public Assets_SubmissionResponse withReviewerEmail(String value) { put("reviewer_email",value);return this; }
public Assets_SubmissionResponse withReviewerId(String value) { put("reviewer_id",value);return this; }
public Assets_SubmissionResponse withReviewerName(String value) { put("reviewer_name",value);return this; }
public Assets_SubmissionResponse withSnapshot(Models.Assets_SubmissionSnapshot value) { put("snapshot",value);return this; }
public Assets_SubmissionResponse withStatus(String value) { put("status",value);return this; }
public Assets_SubmissionResponse withSubmittedBy(String value) { put("submitted_by",value);return this; }
public Assets_SubmissionResponse withSubmittedByEmail(String value) { put("submitted_by_email",value);return this; }
public Assets_SubmissionResponse withSubmittedByName(String value) { put("submitted_by_name",value);return this; }
public Assets_SubmissionResponse withUpdatedAt(String value) { put("updated_at",value);return this; }
}
public static class Assets_SubmissionReviewCapabilities extends LinkedHashMap<String,Object> {
public Assets_SubmissionReviewCapabilities withCanReview(Boolean value) { put("can_review",value);return this; }
}
public static class Assets_SubmissionSnapshot extends LinkedHashMap<String,Object> {
public Assets_SubmissionSnapshot withCategoryId(String value) { put("category_id",value);return this; }
public Assets_SubmissionSnapshot withClients(java.util.List<String> value) { put("clients",value);return this; }
public Assets_SubmissionSnapshot withConnector(Models.Assets_ConnectorSubmissionSnapshot value) { put("connector",value);return this; }
public Assets_SubmissionSnapshot withConnectorRefs(java.util.List<Models.Assets_ExpertkitConnectorRef> value) { put("connector_refs",value);return this; }
public Assets_SubmissionSnapshot withDescription(String value) { put("description",value);return this; }
public Assets_SubmissionSnapshot withDescriptionCn(String value) { put("description_cn",value);return this; }
public Assets_SubmissionSnapshot withDisplayName(String value) { put("display_name",value);return this; }
public Assets_SubmissionSnapshot withDisplayNameCn(String value) { put("display_name_cn",value);return this; }
public Assets_SubmissionSnapshot withForceUpgrade(Boolean value) { put("force_upgrade",value);return this; }
public Assets_SubmissionSnapshot withIconUrl(String value) { put("icon_url",value);return this; }
public Assets_SubmissionSnapshot withName(String value) { put("name",value);return this; }
public Assets_SubmissionSnapshot withNameCn(String value) { put("name_cn",value);return this; }
public Assets_SubmissionSnapshot withQwappRawMeta(Object value) { put("qwapp_raw_meta",value);return this; }
public Assets_SubmissionSnapshot withUpgrade(Models.Assets_SubmissionUpgradeSnapshot value) { put("upgrade",value);return this; }
public Assets_SubmissionSnapshot withUpgradeNotes(String value) { put("upgrade_notes",value);return this; }
public Assets_SubmissionSnapshot withUploadId(String value) { put("upload_id",value);return this; }
public Assets_SubmissionSnapshot withVersion(String value) { put("version",value);return this; }
}
public static class Assets_ConnectorSubmissionSnapshot extends LinkedHashMap<String,Object> {
public Assets_ConnectorSubmissionSnapshot withConfiguration(Models.Assets_ConnectorSubmissionConfiguration value) { put("configuration",value);return this; }
public Assets_ConnectorSubmissionSnapshot withDefinition(Models.Assets_ConnectorCreate value) { put("definition",value);return this; }
public Assets_ConnectorSubmissionSnapshot withProgram(Models.Assets_ConnectorReleaseConfig value) { put("program",value);return this; }
public Assets_ConnectorSubmissionSnapshot withRequestHash(String value) { put("request_hash",value);return this; }
}
public static class Assets_ConnectorSubmissionConfiguration extends LinkedHashMap<String,Object> {
public Assets_ConnectorSubmissionConfiguration withAuthorizationEndpoint(String value) { put("authorization_endpoint",value);return this; }
public Assets_ConnectorSubmissionConfiguration withCallbackUrl(String value) { put("callback_url",value);return this; }
public Assets_ConnectorSubmissionConfiguration withClientAuthMethod(String value) { put("client_auth_method",value);return this; }
public Assets_ConnectorSubmissionConfiguration withClientId(String value) { put("client_id",value);return this; }
public Assets_ConnectorSubmissionConfiguration withEndpointSource(String value) { put("endpoint_source",value);return this; }
public Assets_ConnectorSubmissionConfiguration withRefreshEndpoint(String value) { put("refresh_endpoint",value);return this; }
public Assets_ConnectorSubmissionConfiguration withRegistration(String value) { put("registration",value);return this; }
public Assets_ConnectorSubmissionConfiguration withResourceId(String value) { put("resource_id",value);return this; }
public Assets_ConnectorSubmissionConfiguration withRevision(Long value) { put("revision",value);return this; }
public Assets_ConnectorSubmissionConfiguration withScopes(String value) { put("scopes",value);return this; }
public Assets_ConnectorSubmissionConfiguration withSecretConfigured(Boolean value) { put("secret_configured",value);return this; }
public Assets_ConnectorSubmissionConfiguration withTemplate(String value) { put("template",value);return this; }
public Assets_ConnectorSubmissionConfiguration withTokenEndpoint(String value) { put("token_endpoint",value);return this; }
}
public static class Assets_ConnectorCreate extends LinkedHashMap<String,Object> {
public Assets_ConnectorCreate withSchema(String value) { put("$schema",value);return this; }
public Assets_ConnectorCreate withApiKey(Models.Assets_ConnectorAPIKeyConfig value) { put("api_key",value);return this; }
public Assets_ConnectorCreate withAuthType(String value) { put("auth_type",value);return this; }
public Assets_ConnectorCreate withCategoryId(String value) { put("category_id",value);return this; }
public Assets_ConnectorCreate withClients(java.util.List<String> value) { put("clients",value);return this; }
public Assets_ConnectorCreate withCommand(String value) { put("command",value);return this; }
public Assets_ConnectorCreate withDescription(String value) { put("description",value);return this; }
public Assets_ConnectorCreate withDescriptionCn(String value) { put("description_cn",value);return this; }
public Assets_ConnectorCreate withDisplayName(String value) { put("display_name",value);return this; }
public Assets_ConnectorCreate withDisplayNameCn(String value) { put("display_name_cn",value);return this; }
public Assets_ConnectorCreate withGateway(Models.Assets_ConnectorGatewayConfig value) { put("gateway",value);return this; }
public Assets_ConnectorCreate withIconUploadId(String value) { put("icon_upload_id",value);return this; }
public Assets_ConnectorCreate withIconUrl(String value) { put("icon_url",value);return this; }
public Assets_ConnectorCreate withOauthClientRegistration(String value) { put("oauth_client_registration",value);return this; }
public Assets_ConnectorCreate withOauthScopes(String value) { put("oauth_scopes",value);return this; }
public Assets_ConnectorCreate withProgram(Models.Assets_ConnectorProgramInput value) { put("program",value);return this; }
public Assets_ConnectorCreate withRequestHeaders(java.util.List<Models.Assets_ConnectorRequestHeader> value) { put("request_headers",value);return this; }
public Assets_ConnectorCreate withServerKey(String value) { put("server_key",value);return this; }
public Assets_ConnectorCreate withSupportedSurfaces(java.util.List<String> value) { put("supported_surfaces",value);return this; }
public Assets_ConnectorCreate withTransport(String value) { put("transport",value);return this; }
public Assets_ConnectorCreate withUrl(String value) { put("url",value);return this; }
public Assets_ConnectorCreate withVersion(String value) { put("version",value);return this; }
}
public static class Assets_ConnectorAPIKeyConfig extends LinkedHashMap<String,Object> {
public Assets_ConnectorAPIKeyConfig withHeaderName(String value) { put("header_name",value);return this; }
public Assets_ConnectorAPIKeyConfig withSource(String value) { put("source",value);return this; }
public Assets_ConnectorAPIKeyConfig withValuePrefix(String value) { put("value_prefix",value);return this; }
}
public static class Assets_ConnectorGatewayConfig extends LinkedHashMap<String,Object> {
public Assets_ConnectorGatewayConfig withAllowRefresh(Boolean value) { put("allow_refresh",value);return this; }
public Assets_ConnectorGatewayConfig withHeaderName(String value) { put("header_name",value);return this; }
public Assets_ConnectorGatewayConfig withRouteId(String value) { put("route_id",value);return this; }
public Assets_ConnectorGatewayConfig withUrl(String value) { put("url",value);return this; }
public Assets_ConnectorGatewayConfig withValuePrefix(String value) { put("value_prefix",value);return this; }
}
public static class Assets_ConnectorProgramInput extends LinkedHashMap<String,Object> {
public Assets_ConnectorProgramInput withAddresses(java.util.List<Models.Assets_ConnectorProgramAddress> value) { put("addresses",value);return this; }
public Assets_ConnectorProgramInput withFiles(java.util.List<Models.Assets_ConnectorProgramFileInput> value) { put("files",value);return this; }
public Assets_ConnectorProgramInput withKind(String value) { put("kind",value);return this; }
public Assets_ConnectorProgramInput withUploadIds(java.util.List<String> value) { put("upload_ids",value);return this; }
public Assets_ConnectorProgramInput withUrl(String value) { put("url",value);return this; }
}
public static class Assets_ConnectorProgramAddress extends LinkedHashMap<String,Object> {
public Assets_ConnectorProgramAddress withArch(String value) { put("arch",value);return this; }
public Assets_ConnectorProgramAddress withPlatform(String value) { put("platform",value);return this; }
public Assets_ConnectorProgramAddress withUrl(String value) { put("url",value);return this; }
}
public static class Assets_ConnectorProgramFileInput extends LinkedHashMap<String,Object> {
public Assets_ConnectorProgramFileInput withArch(String value) { put("arch",value);return this; }
public Assets_ConnectorProgramFileInput withFileName(String value) { put("file_name",value);return this; }
public Assets_ConnectorProgramFileInput withPlatform(String value) { put("platform",value);return this; }
public Assets_ConnectorProgramFileInput withUploadId(String value) { put("upload_id",value);return this; }
}
public static class Assets_ConnectorRequestHeader extends LinkedHashMap<String,Object> {
public Assets_ConnectorRequestHeader withName(String value) { put("name",value);return this; }
public Assets_ConnectorRequestHeader withSource(String value) { put("source",value);return this; }
public Assets_ConnectorRequestHeader withValue(String value) { put("value",value);return this; }
public Assets_ConnectorRequestHeader withValuePrefix(String value) { put("value_prefix",value);return this; }
}
public static class Assets_ConnectorReleaseConfig extends LinkedHashMap<String,Object> {
public Assets_ConnectorReleaseConfig withAuthBindingId(String value) { put("auth_binding_id",value);return this; }
public Assets_ConnectorReleaseConfig withCommand(String value) { put("command",value);return this; }
public Assets_ConnectorReleaseConfig withCredentialRebindRequired(Boolean value) { put("credential_rebind_required",value);return this; }
public Assets_ConnectorReleaseConfig withGateway(Models.Assets_ConnectorGatewayConfig value) { put("gateway",value);return this; }
public Assets_ConnectorReleaseConfig withInvocation(String value) { put("invocation",value);return this; }
public Assets_ConnectorReleaseConfig withPackages(java.util.List<Models.Assets_ConnectorprogramPackage> value) { put("packages",value);return this; }
public Assets_ConnectorReleaseConfig withSource(Models.Assets_ConnectorProgramSource value) { put("source",value);return this; }
public Assets_ConnectorReleaseConfig withTransport(String value) { put("transport",value);return this; }
public Assets_ConnectorReleaseConfig withUrl(String value) { put("url",value);return this; }
}
public static class Assets_ConnectorprogramPackage extends LinkedHashMap<String,Object> {
public Assets_ConnectorprogramPackage withSchema(String value) { put("$schema",value);return this; }
public Assets_ConnectorprogramPackage withArch(String value) { put("arch",value);return this; }
public Assets_ConnectorprogramPackage withArtifactId(String value) { put("artifact_id",value);return this; }
public Assets_ConnectorprogramPackage withDownloadUrl(String value) { put("download_url",value);return this; }
public Assets_ConnectorprogramPackage withDownloadUrlExpiresAt(String value) { put("download_url_expires_at",value);return this; }
public Assets_ConnectorprogramPackage withFileName(String value) { put("file_name",value);return this; }
public Assets_ConnectorprogramPackage withManifest(Models.Assets_ConnectorprogramManifest value) { put("manifest",value);return this; }
public Assets_ConnectorprogramPackage withPlatform(String value) { put("platform",value);return this; }
public Assets_ConnectorprogramPackage withSha256(String value) { put("sha256",value);return this; }
public Assets_ConnectorprogramPackage withSizeBytes(Long value) { put("size_bytes",value);return this; }
}
public static class Assets_ConnectorprogramManifest extends LinkedHashMap<String,Object> {
public Assets_ConnectorprogramManifest withArch(String value) { put("arch",value);return this; }
public Assets_ConnectorprogramManifest withArgs(java.util.List<String> value) { put("args",value);return this; }
public Assets_ConnectorprogramManifest withDependencies(java.util.List<Models.Assets_ConnectorprogramDependency> value) { put("dependencies",value);return this; }
public Assets_ConnectorprogramManifest withEntry(String value) { put("entry",value);return this; }
public Assets_ConnectorprogramManifest withEnvironment(String value) { put("environment",value);return this; }
public Assets_ConnectorprogramManifest withIdentifier(String value) { put("identifier",value);return this; }
public Assets_ConnectorprogramManifest withInvocation(String value) { put("invocation",value);return this; }
public Assets_ConnectorprogramManifest withManifestVersion(Long value) { put("manifestVersion",value);return this; }
public Assets_ConnectorprogramManifest withMaxOutputBytes(Long value) { put("maxOutputBytes",value);return this; }
public Assets_ConnectorprogramManifest withName(String value) { put("name",value);return this; }
public Assets_ConnectorprogramManifest withPlatform(String value) { put("platform",value);return this; }
public Assets_ConnectorprogramManifest withRuntime(String value) { put("runtime",value);return this; }
public Assets_ConnectorprogramManifest withTimeoutSeconds(Long value) { put("timeoutSeconds",value);return this; }
public Assets_ConnectorprogramManifest withTools(java.util.List<Models.Assets_ConnectorprogramTool> value) { put("tools",value);return this; }
public Assets_ConnectorprogramManifest withVariables(java.util.List<Models.Assets_ConnectorprogramVariable> value) { put("variables",value);return this; }
public Assets_ConnectorprogramManifest withVersion(String value) { put("version",value);return this; }
public Assets_ConnectorprogramManifest withWorkingDirectory(String value) { put("workingDirectory",value);return this; }
}
public static class Assets_ConnectorprogramDependency extends LinkedHashMap<String,Object> {
public Assets_ConnectorprogramDependency withBundled(Boolean value) { put("bundled",value);return this; }
public Assets_ConnectorprogramDependency withName(String value) { put("name",value);return this; }
public Assets_ConnectorprogramDependency withVersion(String value) { put("version",value);return this; }
}
public static class Assets_ConnectorprogramTool extends LinkedHashMap<String,Object> {
public Assets_ConnectorprogramTool withArgs(java.util.List<String> value) { put("args",value);return this; }
public Assets_ConnectorprogramTool withDescription(String value) { put("description",value);return this; }
public Assets_ConnectorprogramTool withInputs(java.util.List<Models.Assets_ConnectorprogramInput> value) { put("inputs",value);return this; }
public Assets_ConnectorprogramTool withMaxOutputBytes(Long value) { put("maxOutputBytes",value);return this; }
public Assets_ConnectorprogramTool withName(String value) { put("name",value);return this; }
public Assets_ConnectorprogramTool withOutput(String value) { put("output",value);return this; }
public Assets_ConnectorprogramTool withSuccessExitCodes(java.util.List<Long> value) { put("successExitCodes",value);return this; }
public Assets_ConnectorprogramTool withTimeoutSeconds(Long value) { put("timeoutSeconds",value);return this; }
}
public static class Assets_ConnectorprogramInput extends LinkedHashMap<String,Object> {
public Assets_ConnectorprogramInput withName(String value) { put("name",value);return this; }
public Assets_ConnectorprogramInput withRequired(Boolean value) { put("required",value);return this; }
public Assets_ConnectorprogramInput withType(String value) { put("type",value);return this; }
}
public static class Assets_ConnectorprogramVariable extends LinkedHashMap<String,Object> {
public Assets_ConnectorprogramVariable withName(String value) { put("name",value);return this; }
public Assets_ConnectorprogramVariable withRequired(Boolean value) { put("required",value);return this; }
public Assets_ConnectorprogramVariable withSource(String value) { put("source",value);return this; }
public Assets_ConnectorprogramVariable withValue(String value) { put("value",value);return this; }
}
public static class Assets_ConnectorProgramSource extends LinkedHashMap<String,Object> {
public Assets_ConnectorProgramSource withAddresses(java.util.List<Models.Assets_ConnectorProgramAddress> value) { put("addresses",value);return this; }
public Assets_ConnectorProgramSource withKind(String value) { put("kind",value);return this; }
public Assets_ConnectorProgramSource withUrl(String value) { put("url",value);return this; }
}
public static class Assets_ExpertkitConnectorRef extends LinkedHashMap<String,Object> {
public Assets_ExpertkitConnectorRef withConnectorId(String value) { put("connector_id",value);return this; }
public Assets_ExpertkitConnectorRef withConnectorOrigin(String value) { put("connector_origin",value);return this; }
public Assets_ExpertkitConnectorRef withRequired(Boolean value) { put("required",value);return this; }
}
public static class Assets_SubmissionUpgradeSnapshot extends LinkedHashMap<String,Object> {
public Assets_SubmissionUpgradeSnapshot withBasePackageRevisionId(String value) { put("base_package_revision_id",value);return this; }
public Assets_SubmissionUpgradeSnapshot withBaseVersion(String value) { put("base_version",value);return this; }
public Assets_SubmissionUpgradeSnapshot withResourceId(String value) { put("resource_id",value);return this; }
}
public static class Assets_SubmissionCompatiblePluginCreateRequest extends LinkedHashMap<String,Object> {
public Assets_SubmissionCompatiblePluginCreateRequest withSchema(String value) { put("$schema",value);return this; }
public Assets_SubmissionCompatiblePluginCreateRequest withClients(java.util.List<String> value) { put("clients",value);return this; }
public Assets_SubmissionCompatiblePluginCreateRequest withCommands(java.util.List<Models.Assets_SubmissionCompatibleElement> value) { put("commands",value);return this; }
public Assets_SubmissionCompatiblePluginCreateRequest withConnectorRefs(java.util.List<String> value) { put("connector_refs",value);return this; }
public Assets_SubmissionCompatiblePluginCreateRequest withConnectors(java.util.List<Models.Assets_SubmissionCompatibleElement> value) { put("connectors",value);return this; }
public Assets_SubmissionCompatiblePluginCreateRequest withDescription(String value) { put("description",value);return this; }
public Assets_SubmissionCompatiblePluginCreateRequest withDescriptionCn(String value) { put("description_cn",value);return this; }
public Assets_SubmissionCompatiblePluginCreateRequest withDisplayName(String value) { put("display_name",value);return this; }
public Assets_SubmissionCompatiblePluginCreateRequest withDisplayNameCn(String value) { put("display_name_cn",value);return this; }
public Assets_SubmissionCompatiblePluginCreateRequest withExpectedPackageRevisionId(String value) { put("expected_package_revision_id",value);return this; }
public Assets_SubmissionCompatiblePluginCreateRequest withName(String value) { put("name",value);return this; }
public Assets_SubmissionCompatiblePluginCreateRequest withObjectKey(String value) { put("object_key",value);return this; }
public Assets_SubmissionCompatiblePluginCreateRequest withReadmeContent(String value) { put("readme_content",value);return this; }
public Assets_SubmissionCompatiblePluginCreateRequest withReadmeContentCn(String value) { put("readme_content_cn",value);return this; }
public Assets_SubmissionCompatiblePluginCreateRequest withSizeBytes(Long value) { put("size_bytes",value);return this; }
public Assets_SubmissionCompatiblePluginCreateRequest withSkills(java.util.List<Models.Assets_SubmissionCompatibleElement> value) { put("skills",value);return this; }
public Assets_SubmissionCompatiblePluginCreateRequest withUpgradeNotes(String value) { put("upgrade_notes",value);return this; }
public Assets_SubmissionCompatiblePluginCreateRequest withUpgradeResourceId(String value) { put("upgrade_resource_id",value);return this; }
public Assets_SubmissionCompatiblePluginCreateRequest withUploadId(String value) { put("upload_id",value);return this; }
public Assets_SubmissionCompatiblePluginCreateRequest withVersion(String value) { put("version",value);return this; }
}
public static class Assets_SubmissionCompatibleElement extends LinkedHashMap<String,Object> {
public Assets_SubmissionCompatibleElement withArgumentHint(String value) { put("argument_hint",value);return this; }
public Assets_SubmissionCompatibleElement withDescription(String value) { put("description",value);return this; }
public Assets_SubmissionCompatibleElement withId(String value) { put("id",value);return this; }
public Assets_SubmissionCompatibleElement withName(String value) { put("name",value);return this; }
}
public static class Assets_SubmissionCompatibleResponse extends LinkedHashMap<String,Object> {
public Assets_SubmissionCompatibleResponse withSchema(String value) { put("$schema",value);return this; }
public Assets_SubmissionCompatibleResponse withChangeType(String value) { put("change_type",value);return this; }
public Assets_SubmissionCompatibleResponse withClients(java.util.List<String> value) { put("clients",value);return this; }
public Assets_SubmissionCompatibleResponse withCreatedAt(Long value) { put("created_at",value);return this; }
public Assets_SubmissionCompatibleResponse withDescription(String value) { put("description",value);return this; }
public Assets_SubmissionCompatibleResponse withDescriptionCn(String value) { put("description_cn",value);return this; }
public Assets_SubmissionCompatibleResponse withName(String value) { put("name",value);return this; }
public Assets_SubmissionCompatibleResponse withNameCn(String value) { put("name_cn",value);return this; }
public Assets_SubmissionCompatibleResponse withRejectReason(String value) { put("reject_reason",value);return this; }
public Assets_SubmissionCompatibleResponse withResourceRef(String value) { put("resource_ref",value);return this; }
public Assets_SubmissionCompatibleResponse withReviewedAt(Long value) { put("reviewed_at",value);return this; }
public Assets_SubmissionCompatibleResponse withStatus(String value) { put("status",value);return this; }
public Assets_SubmissionCompatibleResponse withSubmissionId(String value) { put("submission_id",value);return this; }
public Assets_SubmissionCompatibleResponse withType(String value) { put("type",value);return this; }
public Assets_SubmissionCompatibleResponse withUpdatedAt(Long value) { put("updated_at",value);return this; }
public Assets_SubmissionCompatibleResponse withUserId(String value) { put("user_id",value);return this; }
public Assets_SubmissionCompatibleResponse withVersion(String value) { put("version",value);return this; }
}
public static class Assets_UploadAppSubmissionCredentialsRequest extends LinkedHashMap<String,Object> {
public Assets_UploadAppSubmissionCredentialsRequest withSchema(String value) { put("$schema",value);return this; }
public Assets_UploadAppSubmissionCredentialsRequest withName(String value) { put("name",value);return this; }
public Assets_UploadAppSubmissionCredentialsRequest withUpgradeResourceId(String value) { put("upgrade_resource_id",value);return this; }
}
public static class Assets_UploadSubmissionCredentialsResponse extends LinkedHashMap<String,Object> {
public Assets_UploadSubmissionCredentialsResponse withSchema(String value) { put("$schema",value);return this; }
public Assets_UploadSubmissionCredentialsResponse withBucketEndpoint(String value) { put("bucket_endpoint",value);return this; }
public Assets_UploadSubmissionCredentialsResponse withFormData(java.util.Map<String,Object> value) { put("form_data",value);return this; }
public Assets_UploadSubmissionCredentialsResponse withMaxFileSizeBytes(Long value) { put("max_file_size_bytes",value);return this; }
public Assets_UploadSubmissionCredentialsResponse withObjectKey(String value) { put("object_key",value);return this; }
public Assets_UploadSubmissionCredentialsResponse withUploadId(String value) { put("upload_id",value);return this; }
public Assets_UploadSubmissionCredentialsResponse withUploadUrlExpiresInSeconds(Long value) { put("upload_url_expires_in_seconds",value);return this; }
}
public static class Assets_WebassetsListResponse extends LinkedHashMap<String,Object> {
public Assets_WebassetsListResponse withSchema(String value) { put("$schema",value);return this; }
public Assets_WebassetsListResponse withItems(java.util.List<Models.Assets_WebassetsView> value) { put("items",value);return this; }
public Assets_WebassetsListResponse withPage(Long value) { put("page",value);return this; }
public Assets_WebassetsListResponse withPageSize(Long value) { put("page_size",value);return this; }
public Assets_WebassetsListResponse withStateEtag(String value) { put("state_etag",value);return this; }
public Assets_WebassetsListResponse withTotal(Long value) { put("total",value);return this; }
}
public static class Assets_WebassetsView extends LinkedHashMap<String,Object> {
public Assets_WebassetsView withSchema(String value) { put("$schema",value);return this; }
public Assets_WebassetsView withAuthorization(Models.Assets_WebassetsConnectionResponse value) { put("authorization",value);return this; }
public Assets_WebassetsView withAutoProvided(Boolean value) { put("auto_provided",value);return this; }
public Assets_WebassetsView withAvailable(Boolean value) { put("available",value);return this; }
public Assets_WebassetsView withConnectorUpdate(Models.Assets_EnterprisemarketAppConnectorUpdate value) { put("connector_update",value);return this; }
public Assets_WebassetsView withManualInstalled(Boolean value) { put("manual_installed",value);return this; }
public Assets_WebassetsView withName(String value) { put("name",value);return this; }
public Assets_WebassetsView withNameCn(String value) { put("name_cn",value);return this; }
public Assets_WebassetsView withPreparation(Models.Assets_WebassetsPreparation value) { put("preparation",value);return this; }
public Assets_WebassetsView withResource(Models.Assets_WebassetsResource value) { put("resource",value);return this; }
public Assets_WebassetsView withStateEtag(String value) { put("state_etag",value);return this; }
public Assets_WebassetsView withUnavailableReason(String value) { put("unavailable_reason",value);return this; }
public Assets_WebassetsView withUserEnabled(Boolean value) { put("user_enabled",value);return this; }
}
public static class Assets_WebassetsInstallRequest extends LinkedHashMap<String,Object> {
public Assets_WebassetsInstallRequest withSchema(String value) { put("$schema",value);return this; }
public Assets_WebassetsInstallRequest withId(String value) { put("id",value);return this; }
public Assets_WebassetsInstallRequest withMarketItemId(String value) { put("market_item_id",value);return this; }
public Assets_WebassetsInstallRequest withOrigin(String value) { put("origin",value);return this; }
public Assets_WebassetsInstallRequest withPublicCatalogId(String value) { put("public_catalog_id",value);return this; }
public Assets_WebassetsInstallRequest withResourceType(String value) { put("resource_type",value);return this; }
}
public static class Assets_WebassetsPreferenceRequest extends LinkedHashMap<String,Object> {
public Assets_WebassetsPreferenceRequest withSchema(String value) { put("$schema",value);return this; }
public Assets_WebassetsPreferenceRequest withEnabled(Boolean value) { put("enabled",value);return this; }
}
public static class Assets_SubmissionCompatibleSkillCreateRequest extends LinkedHashMap<String,Object> {
public Assets_SubmissionCompatibleSkillCreateRequest withSchema(String value) { put("$schema",value);return this; }
public Assets_SubmissionCompatibleSkillCreateRequest withClients(java.util.List<String> value) { put("clients",value);return this; }
public Assets_SubmissionCompatibleSkillCreateRequest withDescription(String value) { put("description",value);return this; }
public Assets_SubmissionCompatibleSkillCreateRequest withDescriptionCn(String value) { put("description_cn",value);return this; }
public Assets_SubmissionCompatibleSkillCreateRequest withExpectedPackageRevisionId(String value) { put("expected_package_revision_id",value);return this; }
public Assets_SubmissionCompatibleSkillCreateRequest withName(String value) { put("name",value);return this; }
public Assets_SubmissionCompatibleSkillCreateRequest withNameCn(String value) { put("name_cn",value);return this; }
public Assets_SubmissionCompatibleSkillCreateRequest withObjectKey(String value) { put("object_key",value);return this; }
public Assets_SubmissionCompatibleSkillCreateRequest withReadmeContent(String value) { put("readme_content",value);return this; }
public Assets_SubmissionCompatibleSkillCreateRequest withSizeBytes(Long value) { put("size_bytes",value);return this; }
public Assets_SubmissionCompatibleSkillCreateRequest withUpgradeNotes(String value) { put("upgrade_notes",value);return this; }
public Assets_SubmissionCompatibleSkillCreateRequest withUpgradeResourceId(String value) { put("upgrade_resource_id",value);return this; }
public Assets_SubmissionCompatibleSkillCreateRequest withUploadId(String value) { put("upload_id",value);return this; }
public Assets_SubmissionCompatibleSkillCreateRequest withVersion(String value) { put("version",value);return this; }
}
public static class Assets_BillingHistoryResponse extends LinkedHashMap<String,Object> {
public Assets_BillingHistoryResponse withSchema(String value) { put("$schema",value);return this; }
public Assets_BillingHistoryResponse withItems(java.util.List<Models.Assets_BillingRecord> value) { put("items",value);return this; }
}
public static class Assets_BillingRecord extends LinkedHashMap<String,Object> {
public Assets_BillingRecord withAmount(String value) { put("amount",value);return this; }
public Assets_BillingRecord withCreatedAt(String value) { put("created_at",value);return this; }
public Assets_BillingRecord withDetail(Models.Assets_BillingDetail value) { put("detail",value);return this; }
public Assets_BillingRecord withSessionId(String value) { put("session_id",value);return this; }
public Assets_BillingRecord withSource(String value) { put("source",value);return this; }
public Assets_BillingRecord withType(String value) { put("type",value);return this; }
}
public static class Assets_BillingDetail extends LinkedHashMap<String,Object> {
public Assets_BillingDetail withTitle(String value) { put("title",value);return this; }
}
public static class Assets_ManagedresourceClaudeAgentPage extends LinkedHashMap<String,Object> {
public Assets_ManagedresourceClaudeAgentPage withSchema(String value) { put("$schema",value);return this; }
public Assets_ManagedresourceClaudeAgentPage withData(java.util.List<Models.Assets_ManagedresourceClaudeAgent> value) { put("data",value);return this; }
public Assets_ManagedresourceClaudeAgentPage withNextPage(String value) { put("next_page",value);return this; }
}
public static class Assets_ManagedresourceClaudeAgent extends LinkedHashMap<String,Object> {
public Assets_ManagedresourceClaudeAgent withSchema(String value) { put("$schema",value);return this; }
public Assets_ManagedresourceClaudeAgent withArchivedAt(String value) { put("archived_at",value);return this; }
public Assets_ManagedresourceClaudeAgent withCreatedAt(String value) { put("created_at",value);return this; }
public Assets_ManagedresourceClaudeAgent withDescription(String value) { put("description",value);return this; }
public Assets_ManagedresourceClaudeAgent withExecutionIdentity(Models.Assets_ManagedresourceClaudeExecutionIdentity value) { put("execution_identity",value);return this; }
public Assets_ManagedresourceClaudeAgent withId(String value) { put("id",value);return this; }
public Assets_ManagedresourceClaudeAgent withMcpServers(java.util.List<Models.Assets_Item> value) { put("mcp_servers",value);return this; }
public Assets_ManagedresourceClaudeAgent withMetadata(java.util.Map<String,Object> value) { put("metadata",value);return this; }
public Assets_ManagedresourceClaudeAgent withModel(Models.Assets_ManagedresourceModel value) { put("model",value);return this; }
public Assets_ManagedresourceClaudeAgent withName(String value) { put("name",value);return this; }
public Assets_ManagedresourceClaudeAgent withSkills(java.util.List<Models.Assets_ManagedresourceSkill> value) { put("skills",value);return this; }
public Assets_ManagedresourceClaudeAgent withSystem(String value) { put("system",value);return this; }
public Assets_ManagedresourceClaudeAgent withTools(java.util.List<Models.Assets_ManagedresourceClaudeTool> value) { put("tools",value);return this; }
public Assets_ManagedresourceClaudeAgent withType(String value) { put("type",value);return this; }
public Assets_ManagedresourceClaudeAgent withUpdatedAt(String value) { put("updated_at",value);return this; }
public Assets_ManagedresourceClaudeAgent withVersion(Long value) { put("version",value);return this; }
}
public static class Assets_ManagedresourceClaudeExecutionIdentity extends LinkedHashMap<String,Object> {
public Assets_ManagedresourceClaudeExecutionIdentity withType(String value) { put("type",value);return this; }
}
public static class Assets_Item extends LinkedHashMap<String,Object> {
}
public static class Assets_ManagedresourceClaudeTool extends LinkedHashMap<String,Object> {
public Assets_ManagedresourceClaudeTool withConfigs(java.util.List<Models.Assets_ManagedresourceClaudeToolConfig> value) { put("configs",value);return this; }
public Assets_ManagedresourceClaudeTool withDefaultConfig(Models.Assets_ManagedresourceClaudeToolRule value) { put("default_config",value);return this; }
public Assets_ManagedresourceClaudeTool withType(String value) { put("type",value);return this; }
}
public static class Assets_ManagedresourceClaudeToolConfig extends LinkedHashMap<String,Object> {
public Assets_ManagedresourceClaudeToolConfig withEnabled(Boolean value) { put("enabled",value);return this; }
public Assets_ManagedresourceClaudeToolConfig withName(String value) { put("name",value);return this; }
public Assets_ManagedresourceClaudeToolConfig withPermissionPolicy(Models.Assets_ManagedresourceToolPermission value) { put("permission_policy",value);return this; }
public Assets_ManagedresourceClaudeToolConfig withType(String value) { put("type",value);return this; }
}
public static class Assets_ManagedresourceClaudeToolRule extends LinkedHashMap<String,Object> {
public Assets_ManagedresourceClaudeToolRule withEnabled(Boolean value) { put("enabled",value);return this; }
public Assets_ManagedresourceClaudeToolRule withPermissionPolicy(Models.Assets_ManagedresourceToolPermission value) { put("permission_policy",value);return this; }
}
public static class Assets_OpenapiclaudeAgentErrorResponse extends LinkedHashMap<String,Object> {
public Assets_OpenapiclaudeAgentErrorResponse withError(Models.Assets_OpenapiclaudeAgentErrorDetail value) { put("error",value);return this; }
public Assets_OpenapiclaudeAgentErrorResponse withRequestId(String value) { put("request_id",value);return this; }
public Assets_OpenapiclaudeAgentErrorResponse withType(String value) { put("type",value);return this; }
}
public static class Assets_OpenapiclaudeAgentErrorDetail extends LinkedHashMap<String,Object> {
public Assets_OpenapiclaudeAgentErrorDetail withMessage(String value) { put("message",value);return this; }
public Assets_OpenapiclaudeAgentErrorDetail withType(String value) { put("type",value);return this; }
}
public static class Assets_QuotaPersonalQuotaResponse extends LinkedHashMap<String,Object> {
public Assets_QuotaPersonalQuotaResponse withSchema(String value) { put("$schema",value);return this; }
public Assets_QuotaPersonalQuotaResponse withAllowanceMinor(String value) { put("allowance_minor",value);return this; }
public Assets_QuotaPersonalQuotaResponse withRemainingMinor(String value) { put("remaining_minor",value);return this; }
public Assets_QuotaPersonalQuotaResponse withUsedMinor(String value) { put("used_minor",value);return this; }
}
public static class Feedback_DiagnosisResponse extends LinkedHashMap<String,Object> {
public Feedback_DiagnosisResponse withSchema(String value) { put("$schema",value);return this; }
public Feedback_DiagnosisResponse withRequestId(String value) { put("requestId",value);return this; }
public Feedback_DiagnosisResponse withResult(Models.Feedback_UploadResult value) { put("result",value);return this; }
public Feedback_DiagnosisResponse withSuccess(Boolean value) { put("success",value);return this; }
}
public static class Feedback_UploadResult extends LinkedHashMap<String,Object> {
public Feedback_UploadResult withApplicationLogsStatus(String value) { put("applicationLogsStatus",value);return this; }
public Feedback_UploadResult withUrl(String value) { put("url",value);return this; }
}
public static class Feedback_AdmissionErrorBody extends LinkedHashMap<String,Object> {
public Feedback_AdmissionErrorBody withCode(String value) { put("code",value);return this; }
public Feedback_AdmissionErrorBody withDetail(String value) { put("detail",value);return this; }
public Feedback_AdmissionErrorBody withError(String value) { put("error",value);return this; }
public Feedback_AdmissionErrorBody withRequestId(String value) { put("request_id",value);return this; }
}
public static class Feedback_ErrorModel extends LinkedHashMap<String,Object> {
public Feedback_ErrorModel withSchema(String value) { put("$schema",value);return this; }
public Feedback_ErrorModel withDetail(String value) { put("detail",value);return this; }
public Feedback_ErrorModel withErrors(java.util.List<Models.Feedback_ErrorDetail> value) { put("errors",value);return this; }
public Feedback_ErrorModel withInstance(String value) { put("instance",value);return this; }
public Feedback_ErrorModel withStatus(Long value) { put("status",value);return this; }
public Feedback_ErrorModel withTitle(String value) { put("title",value);return this; }
public Feedback_ErrorModel withType(String value) { put("type",value);return this; }
}
public static class Feedback_ErrorDetail extends LinkedHashMap<String,Object> {
public Feedback_ErrorDetail withLocation(String value) { put("location",value);return this; }
public Feedback_ErrorDetail withMessage(String value) { put("message",value);return this; }
public Feedback_ErrorDetail withValue(Object value) { put("value",value);return this; }
}
public static class Feedback_FeedbackHistoryOutputBody extends LinkedHashMap<String,Object> {
public Feedback_FeedbackHistoryOutputBody withSchema(String value) { put("$schema",value);return this; }
public Feedback_FeedbackHistoryOutputBody withData(Models.Feedback_HistoryPage value) { put("data",value);return this; }
public Feedback_FeedbackHistoryOutputBody withSuccess(Boolean value) { put("success",value);return this; }
}
public static class Feedback_HistoryPage extends LinkedHashMap<String,Object> {
public Feedback_HistoryPage withHasMore(Boolean value) { put("hasMore",value);return this; }
public Feedback_HistoryPage withList(java.util.List<Models.Feedback_HistoryItem> value) { put("list",value);return this; }
public Feedback_HistoryPage withPage(Long value) { put("page",value);return this; }
public Feedback_HistoryPage withPageSize(Long value) { put("pageSize",value);return this; }
public Feedback_HistoryPage withTotal(Long value) { put("total",value);return this; }
}
public static class Feedback_HistoryItem extends LinkedHashMap<String,Object> {
public Feedback_HistoryItem withCreatedAt(String value) { put("createdAt",value);return this; }
public Feedback_HistoryItem withDescription(String value) { put("description",value);return this; }
public Feedback_HistoryItem withRequestId(String value) { put("requestId",value);return this; }
}
public static class Feedback_ImageResponse extends LinkedHashMap<String,Object> {
public Feedback_ImageResponse withSchema(String value) { put("$schema",value);return this; }
public Feedback_ImageResponse withRequestId(String value) { put("requestId",value);return this; }
public Feedback_ImageResponse withResult(Models.Feedback_ImageResult value) { put("result",value);return this; }
public Feedback_ImageResponse withSuccess(Boolean value) { put("success",value);return this; }
}
public static class Feedback_ImageResult extends LinkedHashMap<String,Object> {
public Feedback_ImageResult withImageUrls(java.util.List<String> value) { put("imageUrls",value);return this; }
}
public static class ManagedSessions_SessionList extends LinkedHashMap<String,Object> {
public ManagedSessions_SessionList withSchema(String value) { put("$schema",value);return this; }
public ManagedSessions_SessionList withData(java.util.List<Models.ManagedSessions_LifecycleSession> value) { put("data",value);return this; }
public ManagedSessions_SessionList withHasMore(Boolean value) { put("has_more",value);return this; }
public ManagedSessions_SessionList withNextPage(String value) { put("next_page",value);return this; }
public ManagedSessions_SessionList withPrevPage(String value) { put("prev_page",value);return this; }
}
public static class ManagedSessions_LifecycleSession extends LinkedHashMap<String,Object> {
public ManagedSessions_LifecycleSession withSchema(String value) { put("$schema",value);return this; }
public ManagedSessions_LifecycleSession withAgent(Models.ManagedSessions_AgentSnapshot value) { put("agent",value);return this; }
public ManagedSessions_LifecycleSession withCreatedAt(String value) { put("created_at",value);return this; }
public ManagedSessions_LifecycleSession withEnvironmentId(String value) { put("environment_id",value);return this; }
public ManagedSessions_LifecycleSession withId(String value) { put("id",value);return this; }
public ManagedSessions_LifecycleSession withMetadata(java.util.Map<String,Object> value) { put("metadata",value);return this; }
public ManagedSessions_LifecycleSession withOutcomeEvaluations(java.util.List<Models.ManagedSessions_Item> value) { put("outcome_evaluations",value);return this; }
public ManagedSessions_LifecycleSession withResources(java.util.List<Models.ManagedSessions_Item> value) { put("resources",value);return this; }
public ManagedSessions_LifecycleSession withStats(Models.ManagedSessions_LifecycleSessionStatsStruct value) { put("stats",value);return this; }
public ManagedSessions_LifecycleSession withStatus(String value) { put("status",value);return this; }
public ManagedSessions_LifecycleSession withTitle(String value) { put("title",value);return this; }
public ManagedSessions_LifecycleSession withType(String value) { put("type",value);return this; }
public ManagedSessions_LifecycleSession withUpdatedAt(String value) { put("updated_at",value);return this; }
public ManagedSessions_LifecycleSession withUsage(Models.ManagedSessions_LifecycleSessionUsageStruct value) { put("usage",value);return this; }
public ManagedSessions_LifecycleSession withVaultIds(java.util.List<String> value) { put("vault_ids",value);return this; }
}
public static class ManagedSessions_AgentSnapshot extends LinkedHashMap<String,Object> {
public ManagedSessions_AgentSnapshot withDescription(String value) { put("description",value);return this; }
public ManagedSessions_AgentSnapshot withExecutionIdentity(Models.ManagedSessions_AgentSnapshotExecutionIdentityStruct value) { put("execution_identity",value);return this; }
public ManagedSessions_AgentSnapshot withId(String value) { put("id",value);return this; }
public ManagedSessions_AgentSnapshot withMcpServers(java.util.List<Models.ManagedSessions_Item> value) { put("mcp_servers",value);return this; }
public ManagedSessions_AgentSnapshot withModel(Models.ManagedSessions_AgentSnapshotModelStruct value) { put("model",value);return this; }
public ManagedSessions_AgentSnapshot withName(String value) { put("name",value);return this; }
public ManagedSessions_AgentSnapshot withSkills(java.util.List<Object> value) { put("skills",value);return this; }
public ManagedSessions_AgentSnapshot withSystem(String value) { put("system",value);return this; }
public ManagedSessions_AgentSnapshot withTools(java.util.List<Models.ManagedSessions_Tool> value) { put("tools",value);return this; }
public ManagedSessions_AgentSnapshot withType(String value) { put("type",value);return this; }
public ManagedSessions_AgentSnapshot withVersion(Long value) { put("version",value);return this; }
}
public static class ManagedSessions_AgentSnapshotExecutionIdentityStruct extends LinkedHashMap<String,Object> {
public ManagedSessions_AgentSnapshotExecutionIdentityStruct withType(String value) { put("type",value);return this; }
}
public static class ManagedSessions_Item extends LinkedHashMap<String,Object> {
}
public static class ManagedSessions_AgentSnapshotModelStruct extends LinkedHashMap<String,Object> {
public ManagedSessions_AgentSnapshotModelStruct withId(String value) { put("id",value);return this; }
}
public static class ManagedSessions_Tool extends LinkedHashMap<String,Object> {
public ManagedSessions_Tool withConfigs(java.util.List<Models.ManagedSessions_ToolConfig> value) { put("configs",value);return this; }
public ManagedSessions_Tool withDefaultConfig(Models.ManagedSessions_ToolRule value) { put("default_config",value);return this; }
public ManagedSessions_Tool withType(String value) { put("type",value);return this; }
}
public static class ManagedSessions_ToolConfig extends LinkedHashMap<String,Object> {
public ManagedSessions_ToolConfig withEnabled(Boolean value) { put("enabled",value);return this; }
public ManagedSessions_ToolConfig withName(String value) { put("name",value);return this; }
public ManagedSessions_ToolConfig withPermissionPolicy(Models.ManagedSessions_ToolPermission value) { put("permission_policy",value);return this; }
public ManagedSessions_ToolConfig withType(String value) { put("type",value);return this; }
}
public static class ManagedSessions_ToolPermission extends LinkedHashMap<String,Object> {
public ManagedSessions_ToolPermission withType(String value) { put("type",value);return this; }
}
public static class ManagedSessions_ToolRule extends LinkedHashMap<String,Object> {
public ManagedSessions_ToolRule withEnabled(Boolean value) { put("enabled",value);return this; }
public ManagedSessions_ToolRule withPermissionPolicy(Models.ManagedSessions_ToolPermission value) { put("permission_policy",value);return this; }
}
public static class ManagedSessions_LifecycleSessionStatsStruct extends LinkedHashMap<String,Object> {
}
public static class ManagedSessions_LifecycleSessionUsageStruct extends LinkedHashMap<String,Object> {
}
public static class ManagedSessions_ErrorResponse extends LinkedHashMap<String,Object> {
public ManagedSessions_ErrorResponse withError(Models.ManagedSessions_ClaudeErrorDetail value) { put("error",value);return this; }
public ManagedSessions_ErrorResponse withRequestId(String value) { put("request_id",value);return this; }
public ManagedSessions_ErrorResponse withType(String value) { put("type",value);return this; }
}
public static class ManagedSessions_ClaudeErrorDetail extends LinkedHashMap<String,Object> {
public ManagedSessions_ClaudeErrorDetail withMessage(String value) { put("message",value);return this; }
public ManagedSessions_ClaudeErrorDetail withType(String value) { put("type",value);return this; }
}
public static class ManagedSessions_CreateRequest extends LinkedHashMap<String,Object> {
public ManagedSessions_CreateRequest withSchema(String value) { put("$schema",value);return this; }
public ManagedSessions_CreateRequest withAgent(Object value) { put("agent",value);return this; }
public ManagedSessions_CreateRequest withEnvironmentId(String value) { put("environment_id",value);return this; }
public ManagedSessions_CreateRequest withInitialEvents(java.util.List<Models.ManagedSessions_InitialEvent> value) { put("initial_events",value);return this; }
public ManagedSessions_CreateRequest withMetadata(java.util.Map<String,Object> value) { put("metadata",value);return this; }
public ManagedSessions_CreateRequest withTitle(String value) { put("title",value);return this; }
}
public static class ManagedSessions_AgentReference extends LinkedHashMap<String,Object> {
public ManagedSessions_AgentReference withId(String value) { put("id",value);return this; }
public ManagedSessions_AgentReference withType(String value) { put("type",value);return this; }
public ManagedSessions_AgentReference withVersion(Long value) { put("version",value);return this; }
}
public static class ManagedSessions_InitialEvent extends LinkedHashMap<String,Object> {
public ManagedSessions_InitialEvent withContent(java.util.List<Models.ManagedSessions_TextBlock> value) { put("content",value);return this; }
public ManagedSessions_InitialEvent withType(String value) { put("type",value);return this; }
}
public static class ManagedSessions_TextBlock extends LinkedHashMap<String,Object> {
public ManagedSessions_TextBlock withText(String value) { put("text",value);return this; }
public ManagedSessions_TextBlock withType(String value) { put("type",value);return this; }
}
public static class ManagedSessions_Session extends LinkedHashMap<String,Object> {
public ManagedSessions_Session withSchema(String value) { put("$schema",value);return this; }
public ManagedSessions_Session withAgent(Models.ManagedSessions_AgentSnapshot value) { put("agent",value);return this; }
public ManagedSessions_Session withCreatedAt(String value) { put("created_at",value);return this; }
public ManagedSessions_Session withEnvironmentId(String value) { put("environment_id",value);return this; }
public ManagedSessions_Session withId(String value) { put("id",value);return this; }
public ManagedSessions_Session withMetadata(java.util.Map<String,Object> value) { put("metadata",value);return this; }
public ManagedSessions_Session withOutcomeEvaluations(java.util.List<Models.ManagedSessions_Item> value) { put("outcome_evaluations",value);return this; }
public ManagedSessions_Session withResources(java.util.List<Models.ManagedSessions_Item> value) { put("resources",value);return this; }
public ManagedSessions_Session withStats(Models.ManagedSessions_SessionStatsStruct value) { put("stats",value);return this; }
public ManagedSessions_Session withStatus(String value) { put("status",value);return this; }
public ManagedSessions_Session withTitle(String value) { put("title",value);return this; }
public ManagedSessions_Session withType(String value) { put("type",value);return this; }
public ManagedSessions_Session withUpdatedAt(String value) { put("updated_at",value);return this; }
public ManagedSessions_Session withUsage(Models.ManagedSessions_SessionUsageStruct value) { put("usage",value);return this; }
public ManagedSessions_Session withVaultIds(java.util.List<String> value) { put("vault_ids",value);return this; }
}
public static class ManagedSessions_SessionStatsStruct extends LinkedHashMap<String,Object> {
}
public static class ManagedSessions_SessionUsageStruct extends LinkedHashMap<String,Object> {
}
public static class ManagedSessions_UpdateBody extends LinkedHashMap<String,Object> {
public ManagedSessions_UpdateBody withSchema(String value) { put("$schema",value);return this; }
public ManagedSessions_UpdateBody withMetadata(java.util.Map<String,Object> value) { put("metadata",value);return this; }
public ManagedSessions_UpdateBody withTitle(String value) { put("title",value);return this; }
}
public static class ManagedSessions_DeletedSession extends LinkedHashMap<String,Object> {
public ManagedSessions_DeletedSession withSchema(String value) { put("$schema",value);return this; }
public ManagedSessions_DeletedSession withId(String value) { put("id",value);return this; }
public ManagedSessions_DeletedSession withType(String value) { put("type",value);return this; }
}
public static class ManagedSessions_EventList extends LinkedHashMap<String,Object> {
public ManagedSessions_EventList withSchema(String value) { put("$schema",value);return this; }
public ManagedSessions_EventList withData(java.util.List<Models.ManagedSessions_Event> value) { put("data",value);return this; }
public ManagedSessions_EventList withHasMore(Boolean value) { put("has_more",value);return this; }
public ManagedSessions_EventList withNextPage(String value) { put("next_page",value);return this; }
public ManagedSessions_EventList withPrevPage(String value) { put("prev_page",value);return this; }
}
public static class ManagedSessions_Event extends LinkedHashMap<String,Object> {
public ManagedSessions_Event withContent(java.util.List<Models.ManagedSessions_TextBlock> value) { put("content",value);return this; }
public ManagedSessions_Event withCustomToolUseId(String value) { put("custom_tool_use_id",value);return this; }
public ManagedSessions_Event withError(java.util.Map<String,Object> value) { put("error",value);return this; }
public ManagedSessions_Event withId(String value) { put("id",value);return this; }
public ManagedSessions_Event withInput(java.util.Map<String,Object> value) { put("input",value);return this; }
public ManagedSessions_Event withIsError(Boolean value) { put("is_error",value);return this; }
public ManagedSessions_Event withName(String value) { put("name",value);return this; }
public ManagedSessions_Event withProcessedAt(String value) { put("processed_at",value);return this; }
public ManagedSessions_Event withStopReason(java.util.Map<String,Object> value) { put("stop_reason",value);return this; }
public ManagedSessions_Event withToolUseId(String value) { put("tool_use_id",value);return this; }
public ManagedSessions_Event withType(String value) { put("type",value);return this; }
}
public static class ManagedSessions_SendRequest extends LinkedHashMap<String,Object> {
public ManagedSessions_SendRequest withSchema(String value) { put("$schema",value);return this; }
public ManagedSessions_SendRequest withEvents(java.util.List<Models.ManagedSessions_InputEvent> value) { put("events",value);return this; }
}
public static class ManagedSessions_InputEvent extends LinkedHashMap<String,Object> {
public ManagedSessions_InputEvent withContent(java.util.List<Models.ManagedSessions_TextBlock> value) { put("content",value);return this; }
public ManagedSessions_InputEvent withCustomToolUseId(String value) { put("custom_tool_use_id",value);return this; }
public ManagedSessions_InputEvent withIsError(Boolean value) { put("is_error",value);return this; }
public ManagedSessions_InputEvent withType(String value) { put("type",value);return this; }
}
public static class ManagedSessions_SentEvents extends LinkedHashMap<String,Object> {
public ManagedSessions_SentEvents withSchema(String value) { put("$schema",value);return this; }
public ManagedSessions_SentEvents withData(java.util.List<Models.ManagedSessions_Event> value) { put("data",value);return this; }
}
}
