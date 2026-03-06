package com.smarttoilet.app.domain.model

/**
 * Severity levels for alerts, determining priority and escalation speed.
 */
enum class AlertSeverity {
    LOW,
    MEDIUM,
    HIGH,
    CRITICAL
}

/**
 * Status lifecycle of an alert from creation to resolution.
 */
enum class AlertStatus {
    OPEN,           // Just created, not yet acknowledged
    ACKNOWLEDGED,   // Staff has seen the alert
    ESCALATED,      // Not resolved in time, escalated to supervisor/admin
    RESOLVED        // Cleaned and resolved
}

/**
 * Type of alert indicating what triggered it.
 */
enum class AlertType {
    HYGIENE_LOW,       // Hygiene score dropped below threshold
    ODOR_HIGH,         // Odor PPM exceeded threshold
    USAGE_HIGH,        // Usage count exceeded threshold
    HUMIDITY_HIGH,     // Humidity spike detected
    MAINTENANCE,       // General maintenance required
    EMERGENCY          // Emergency situation
}

/**
 * Domain model representing an alert generated when a toilet requires attention.
 * Alerts are automatically created by the system when sensor thresholds are exceeded,
 * and can be escalated if not resolved within configured timeframes.
 */
data class Alert(
    val alertId: String = "",
    val toiletId: String = "",
    val toiletName: String = "",         // Denormalized for display
    val type: AlertType = AlertType.HYGIENE_LOW,
    val severity: AlertSeverity = AlertSeverity.MEDIUM,
    val description: String = "",
    val reportedBy: String = "system",   // "system" or user ID
    val status: AlertStatus = AlertStatus.OPEN,
    val assignedTo: String = "",         // Staff user ID
    val escalatedTo: String = "",        // Supervisor user ID (after escalation)
    val escalationLevel: Int = 0,        // 0=none, 1=supervisor, 2=admin
    val escalatedAt: Long = 0L,
    val resolvedAt: Long = 0L,
    val resolvedBy: String = "",
    val createdAt: Long = 0L,
    val updatedAt: Long = 0L,
    val zone: String = ""
)
