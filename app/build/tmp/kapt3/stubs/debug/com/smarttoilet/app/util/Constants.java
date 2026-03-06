package com.smarttoilet.app.util;

/**
 * Constants used throughout the application.
 * Centralized to avoid magic strings and enable easy configuration.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b$\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\'\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u00060"}, d2 = {"Lcom/smarttoilet/app/util/Constants;", "", "()V", "COLLECTION_ALERTS", "", "COLLECTION_CLEANING_LOGS", "COLLECTION_CONFIG", "COLLECTION_REPORTS", "COLLECTION_TOILETS", "COLLECTION_USERS", "DATASTORE_NAME", "ESCALATION_ADMIN_TIMEOUT_MINUTES", "", "ESCALATION_TIMEOUT_MINUTES", "FIELD_ASSIGNED_STAFF", "FIELD_CREATED_AT", "FIELD_ESCALATED_AT", "FIELD_ESCALATED_TO", "FIELD_ESCALATION_LEVEL", "FIELD_FCM_TOKEN", "FIELD_HUMIDITY", "FIELD_HYGIENE_SCORE", "FIELD_IS_ACTIVE", "FIELD_LAST_CLEANED_AT", "FIELD_LAST_CLEANED_BY", "FIELD_ODOR_PPM", "FIELD_RESOLVED_AT", "FIELD_RESOLVED_BY", "FIELD_STAFF_ID", "FIELD_STATUS", "FIELD_TEMPERATURE", "FIELD_TOILET_ID", "FIELD_UPDATED_AT", "FIELD_USAGE_COUNT", "FIELD_ZONE", "PREF_USER_ID", "PREF_USER_NAME", "PREF_USER_ROLE", "STATUS_ACKNOWLEDGED", "STATUS_ESCALATED", "STATUS_GREEN", "STATUS_OPEN", "STATUS_RED", "STATUS_RESOLVED", "STATUS_YELLOW", "TOPIC_ADMIN", "TOPIC_PREFIX_STAFF", "TOPIC_PREFIX_SUPERVISOR", "app_debug"})
public final class Constants {
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String COLLECTION_USERS = "users";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String COLLECTION_TOILETS = "toilets";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String COLLECTION_ALERTS = "alerts";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String COLLECTION_CLEANING_LOGS = "cleaning_logs";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String COLLECTION_REPORTS = "reports";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String COLLECTION_CONFIG = "config";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String FIELD_STATUS = "status";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String FIELD_TOILET_ID = "toiletId";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String FIELD_STAFF_ID = "staffId";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String FIELD_ZONE = "zone";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String FIELD_CREATED_AT = "createdAt";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String FIELD_UPDATED_AT = "updatedAt";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String FIELD_IS_ACTIVE = "isActive";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String FIELD_ASSIGNED_STAFF = "assignedStaff";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String FIELD_HYGIENE_SCORE = "currentHygieneScore";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String FIELD_LAST_CLEANED_AT = "lastCleanedAt";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String FIELD_LAST_CLEANED_BY = "lastCleanedBy";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String FIELD_USAGE_COUNT = "usageCountToday";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String FIELD_ODOR_PPM = "odorPpm";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String FIELD_HUMIDITY = "humidity";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String FIELD_TEMPERATURE = "temperature";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String FIELD_ESCALATION_LEVEL = "escalationLevel";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String FIELD_RESOLVED_AT = "resolvedAt";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String FIELD_RESOLVED_BY = "resolvedBy";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String FIELD_ESCALATED_AT = "escalatedAt";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String FIELD_ESCALATED_TO = "escalatedTo";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String FIELD_FCM_TOKEN = "fcmToken";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String STATUS_OPEN = "OPEN";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String STATUS_ACKNOWLEDGED = "ACKNOWLEDGED";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String STATUS_ESCALATED = "ESCALATED";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String STATUS_RESOLVED = "RESOLVED";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String STATUS_GREEN = "GREEN";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String STATUS_YELLOW = "YELLOW";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String STATUS_RED = "RED";
    public static final long ESCALATION_TIMEOUT_MINUTES = 15L;
    public static final long ESCALATION_ADMIN_TIMEOUT_MINUTES = 30L;
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String DATASTORE_NAME = "smart_toilet_prefs";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String PREF_USER_ROLE = "user_role";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String PREF_USER_ID = "user_id";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String PREF_USER_NAME = "user_name";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String TOPIC_ADMIN = "admin";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String TOPIC_PREFIX_SUPERVISOR = "supervisor_";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String TOPIC_PREFIX_STAFF = "staff_";
    @org.jetbrains.annotations.NotNull()
    public static final com.smarttoilet.app.util.Constants INSTANCE = null;
    
    private Constants() {
        super();
    }
}