package com.smarttoilet.app.domain.repository

import com.smarttoilet.app.domain.model.Result
import com.smarttoilet.app.domain.model.Toilet
import kotlinx.coroutines.flow.Flow

/**
 * Repository interface for toilet CRUD and real-time monitoring.
 * All Flow-returning methods provide real-time Firestore snapshot updates.
 */
interface ToiletRepository {

    /**
     * Observe all active toilets in real-time.
     * Used by Supervisor and Admin dashboards.
     */
    fun getAllToilets(): Flow<Result<List<Toilet>>>

    /**
     * Observe only the toilets assigned to a specific staff member.
     * Used by Cleaning Staff dashboard.
     */
    fun getAssignedToilets(userId: String): Flow<Result<List<Toilet>>>

    /**
     * Get a single toilet by ID (one-shot).
     */
    suspend fun getToiletById(toiletId: String): Result<Toilet>

    /**
     * Observe a single toilet in real-time.
     */
    fun observeToilet(toiletId: String): Flow<Result<Toilet>>

    /**
     * Mark a toilet as cleaned:
     * - Reset hygiene score to 100
     * - Update lastCleanedAt to now
     * - Update lastCleanedBy to current user
     * - Set status to GREEN
     */
    suspend fun markAsCleaned(toiletId: String, staffId: String): Result<Unit>

    /**
     * Update toilet sensor data (used by simulator).
     */
    suspend fun updateSensorData(
        toiletId: String,
        usageCount: Int,
        odorPpm: Double,
        humidity: Double,
        temperature: Double,
        hygieneScore: Int,
        status: String
    ): Result<Unit>
}
