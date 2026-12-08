package com.qwenwork.enterprise;
import java.io.*;
import java.util.*;
public class AdminResource {
protected final Client client;
public AdminResource(Client client) {this.client=client;}
public AdminAdminMenuPermissionsResource adminMenuPermissions() { return new AdminAdminMenuPermissionsResource(client); }
public AdminAdminRolesResource adminRoles() { return new AdminAdminRolesResource(client); }
public AdminAiLogsResource aiLogs() { return new AdminAiLogsResource(client); }
public AdminAnalyticsResource analytics() { return new AdminAnalyticsResource(client); }
public AdminAppUserTokensResource appUserTokens() { return new AdminAppUserTokensResource(client); }
public AdminAuditLogsResource auditLogs() { return new AdminAuditLogsResource(client); }
public AdminClientAppVersionsResource clientAppVersions() { return new AdminClientAppVersionsResource(client); }
public AdminClientDownloadsResource clientDownloads() { return new AdminClientDownloadsResource(client); }
public AdminClientFeedbackResource clientFeedback() { return new AdminClientFeedbackResource(client); }
public AdminConnectorAccessPolicyResource connectorAccessPolicy() { return new AdminConnectorAccessPolicyResource(client); }
public AdminConnectorCategoriesResource connectorCategories() { return new AdminConnectorCategoriesResource(client); }
public AdminConnectorPoliciesResource connectorPolicies() { return new AdminConnectorPoliciesResource(client); }
public AdminConnectorsResource connectors() { return new AdminConnectorsResource(client); }
public AdminDepartmentsResource departments() { return new AdminDepartmentsResource(client); }
public AdminDirectorySyncResource directorySync() { return new AdminDirectorySyncResource(client); }
public AdminEnvironmentPackagesResource environmentPackages() { return new AdminEnvironmentPackagesResource(client); }
public AdminEnvironmentVariablesResource environmentVariables() { return new AdminEnvironmentVariablesResource(client); }
public AdminExpertSuiteCategoriesResource expertSuiteCategories() { return new AdminExpertSuiteCategoriesResource(client); }
public AdminExpertSuitePoliciesResource expertSuitePolicies() { return new AdminExpertSuitePoliciesResource(client); }
public AdminExpertSuiteUploadReviewsResource expertSuiteUploadReviews() { return new AdminExpertSuiteUploadReviewsResource(client); }
public AdminExpertSuitesResource expertSuites() { return new AdminExpertSuitesResource(client); }
public AdminForceLogoutTasksResource forceLogoutTasks() { return new AdminForceLogoutTasksResource(client); }
public AdminHookPoliciesResource hookPolicies() { return new AdminHookPoliciesResource(client); }
public AdminImChannelsResource imChannels() { return new AdminImChannelsResource(client); }
public AdminIndividualQuotaConfigsResource individualQuotaConfigs() { return new AdminIndividualQuotaConfigsResource(client); }
public AdminJoinRequestsResource joinRequests() { return new AdminJoinRequestsResource(client); }
public AdminMailServersResource mailServers() { return new AdminMailServersResource(client); }
public AdminMailTemplatesResource mailTemplates() { return new AdminMailTemplatesResource(client); }
public AdminMailTestsResource mailTests() { return new AdminMailTestsResource(client); }
public AdminManagedAgentPoliciesResource managedAgentPolicies() { return new AdminManagedAgentPoliciesResource(client); }
public AdminManagedAgentsResource managedAgents() { return new AdminManagedAgentsResource(client); }
public AdminMeteringPolicyResource meteringPolicy() { return new AdminMeteringPolicyResource(client); }
public AdminModelPoliciesResource modelPolicies() { return new AdminModelPoliciesResource(client); }
public AdminModelsResource models() { return new AdminModelsResource(client); }
public AdminNetworkRangesResource networkRanges() { return new AdminNetworkRangesResource(client); }
public AdminOpenPlatformResource openPlatform() { return new AdminOpenPlatformResource(client); }
public AdminOrganizationResource organization() { return new AdminOrganizationResource(client); }
public AdminPersonalizationResource personalization() { return new AdminPersonalizationResource(client); }
public AdminPolicyDeliveryConfigsResource policyDeliveryConfigs() { return new AdminPolicyDeliveryConfigsResource(client); }
public AdminQuotaBalanceResource quotaBalance() { return new AdminQuotaBalanceResource(client); }
public AdminQuotaPoliciesResource quotaPolicies() { return new AdminQuotaPoliciesResource(client); }
public AdminResolvedUserQuotaQueriesResource resolvedUserQuotaQueries() { return new AdminResolvedUserQuotaQueriesResource(client); }
public AdminResourceUploadsResource resourceUploads() { return new AdminResourceUploadsResource(client); }
public AdminSeatRequestsResource seatRequests() { return new AdminSeatRequestsResource(client); }
public AdminSeatsResource seats() { return new AdminSeatsResource(client); }
public AdminSensitiveWordLibrariesResource sensitiveWordLibraries() { return new AdminSensitiveWordLibrariesResource(client); }
public AdminSkillCategoriesResource skillCategories() { return new AdminSkillCategoriesResource(client); }
public AdminSkillPoliciesResource skillPolicies() { return new AdminSkillPoliciesResource(client); }
public AdminSkillUploadReviewsResource skillUploadReviews() { return new AdminSkillUploadReviewsResource(client); }
public AdminSkillsResource skills() { return new AdminSkillsResource(client); }
public AdminTrustedDevicePoliciesResource trustedDevicePolicies() { return new AdminTrustedDevicePoliciesResource(client); }
public AdminTrustedDeviceRequestsResource trustedDeviceRequests() { return new AdminTrustedDeviceRequestsResource(client); }
public AdminTrustedDevicesResource trustedDevices() { return new AdminTrustedDevicesResource(client); }
public AdminUserGroupsResource userGroups() { return new AdminUserGroupsResource(client); }
public AdminUserLogsResource userLogs() { return new AdminUserLogsResource(client); }
public AdminUsersResource users() { return new AdminUsersResource(client); }
public AdminManagedAgentReleaseRequestsResource managedAgentReleaseRequests() { return new AdminManagedAgentReleaseRequestsResource(client); }
}
