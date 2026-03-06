package com.smarttoilet.app.util

/**
 * Constants used throughout the application.
 * Centralized to avoid magic strings and enable easy configuration.
 */
object Constants {
    // Firestore collection names
    const val COLLECTION_USERS = "users"
    const val COLLECTION_TOILETS = "toilets"
    const val COLLECTION_ALERTS = "alerts"
    const val COLLECTION_CLEANING_LOGS = "cleaning_logs"
    const val COLLECTION_REPORTS = "reports"
    const val COLLECTION_CONFIG = "config"

    // Firestore field names
    const val FIELD_STATUS = "status"
    const val FIELD_TOILET_ID = "toiletId"
    const val FIELD_STAFF_ID = "staffId"
    const val FIELD_ZONE = "zone"
    const val FIELD_CREATED_AT = "createdAt"
    const val FIELD_UPDATED_AT = "updatedAt"
    const val FIELD_IS_ACTIVE = "isActive"
    const val FIELD_ASSIGNED_STAFF = "assignedStaff"
    const val FIELD_HYGIENE_SCORE = "currentHygieneScore"
    const val FIELD_LAST_CLEANED_AT = "lastCleanedAt"
    const val FIELD_LAST_CLEANED_BY = "lastCleanedBy"
    const val FIELD_USAGE_COUNT = "usageCountToday"
    const val FIELD_ODOR_PPM = "odorPpm"
    const val FIELD_HUMIDITY = "humidity"
    const val FIELD_TEMPERATURE = "temperature"
    const val FIELD_ESCALATION_LEVEL = "escalationLevel"
    const val FIELD_RESOLVED_AT = "resolvedAt"
    const val FIELD_RESOLVED_BY = "resolvedBy"
    const val FIELD_ESCALATED_AT = "escalatedAt"
    const val FIELD_ESCALATED_TO = "escalatedTo"
    const val FIELD_FCM_TOKEN = "fcmToken"

    // Alert status values
    const val STATUS_OPEN = "OPEN"
    const val STATUS_ACKNOWLEDGED = "ACKNOWLEDGED"
    const val STATUS_ESCALATED = "ESCALATED"
    const val STATUS_RESOLVED = "RESOLVED"

    // Toilet status values
    const val STATUS_GREEN = "GREEN"
    const val STATUS_YELLOW = "YELLOW"
    const val STATUS_RED = "RED"

    // Escalation settings
    const val ESCALATION_TIMEOUT_MINUTES = 15L
    const val ESCALATION_ADMIN_TIMEOUT_MINUTES = 30L

    // DataStore keys
    const val DATASTORE_NAME = "smart_toilet_prefs"
    const val PREF_USER_ROLE = "user_role"
    const val PREF_USER_ID = "user_id"
    const val PREF_USER_NAME = "user_name"

    // FCM Topics
    const val TOPIC_ADMIN = "admin"
    const val TOPIC_PREFIX_SUPERVISOR = "supervisor_"
    const val TOPIC_PREFIX_STAFF = "staff_"
}
