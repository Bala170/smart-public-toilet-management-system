package com.smarttoilet.app.domain.repository

import com.smarttoilet.app.domain.model.CleaningLog
import com.smarttoilet.app.domain.model.Result
import kotlinx.coroutines.flow.Flow

/**
 * Repository interface for cleaning log management.
 * Tracks all cleaning events for analytics and accountability.
 */
interface CleaningLogRepository {

    /**
     * Observe recent cleaning logs for a specific toilet.
     */
    fun getCleaningLogsForToilet(toiletId: String, limit: Int = 10): Flow<Result<List<CleaningLog>>>

    /**
     * Get all cleaning logs within a date range (for reporting).
     */
    suspend fun getCleaningLogs(
        startDate: Long? = null,
        endDate: Long? = null,
        zone: String? = null
    ): Result<List<CleaningLog>>

    /**
     * Get cleaning logs by a specific staff member.
     */
    suspend fun getCleaningLogsByStaff(staffId: String): Result<List<CleaningLog>>

    /**
     * Log a new cleaning event.
     */
    suspend fun logCleaning(cleaningLog: CleaningLog): Result<String>

    /**
     * Get total cleanings count for a date range (for metrics).
     */
    suspend fun getCleaningCount(startDate: Long, endDate: Long): Result<Int>
}
