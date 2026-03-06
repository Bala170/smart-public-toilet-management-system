package com.smarttoilet.app.domain.repository

import com.smarttoilet.app.domain.model.Alert
import com.smarttoilet.app.domain.model.AlertStatus
import com.smarttoilet.app.domain.model.Result
import kotlinx.coroutines.flow.Flow

/**
 * Repository interface for alert management.
 * Handles creation, resolution, and real-time observation of cleaning alerts.
 */
interface AlertRepository {

    /**
     * Observe all active (non-resolved) alerts in real-time.
     */
    fun getActiveAlerts(): Flow<Result<List<Alert>>>

    /**
     * Observe alerts for a specific toilet in real-time.
     */
    fun getAlertsByToilet(toiletId: String): Flow<Result<List<Alert>>>

    /**
     * Observe alerts in a specific zone.
     */
    fun getAlertsByZone(zone: String): Flow<Result<List<Alert>>>

    /**
     * Get all alerts (including resolved) for reporting.
     */
    suspend fun getAllAlerts(
        startDate: Long? = null,
        endDate: Long? = null
    ): Result<List<Alert>>

    /**
     * Create a new alert when a threshold is exceeded.
     */
    suspend fun createAlert(alert: Alert): Result<String>

    /**
     * Resolve an alert (marks as RESOLVED, records resolver and timestamp).
     */
    suspend fun resolveAlert(alertId: String, resolvedBy: String): Result<Unit>

    /**
     * Acknowledge an alert (marks as ACKNOWLEDGED by staff).
     */
    suspend fun acknowledgeAlert(alertId: String): Result<Unit>

    /**
     * Resolve all open alerts for a specific toilet.
     * Called when a toilet is marked as cleaned.
     */
    suspend fun resolveAlertsForToilet(toiletId: String, resolvedBy: String): Result<Unit>

    /**
     * Update alert status (used for escalation).
     */
    suspend fun updateAlertStatus(alertId: String, status: AlertStatus): Result<Unit>
}
