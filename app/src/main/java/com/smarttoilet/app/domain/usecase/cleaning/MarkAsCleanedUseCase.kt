package com.smarttoilet.app.domain.usecase.cleaning

import com.smarttoilet.app.domain.model.CleaningLog
import com.smarttoilet.app.domain.model.Result
import com.smarttoilet.app.domain.model.Toilet
import com.smarttoilet.app.domain.repository.AlertRepository
import com.smarttoilet.app.domain.repository.CleaningLogRepository
import com.smarttoilet.app.domain.repository.ToiletRepository
import javax.inject.Inject

/**
 * Use case for marking a toilet as cleaned.
 * This is a compound operation that:
 * 1. Updates the toilet status to GREEN with score = 100
 * 2. Creates a cleaning log entry
 * 3. Resolves all active alerts for that toilet
 */
class MarkAsCleanedUseCase @Inject constructor(
    private val toiletRepository: ToiletRepository,
    private val cleaningLogRepository: CleaningLogRepository,
    private val alertRepository: AlertRepository
) {
    suspend operator fun invoke(
        toilet: Toilet,
        staffId: String,
        staffName: String,
        notes: String = ""
    ): Result<Unit> {
        return try {
            // Step 1: Mark toilet as cleaned (reset score, update timestamp, set GREEN)
            val markResult = toiletRepository.markAsCleaned(toilet.toiletId, staffId)
            if (markResult is Result.Error) return markResult

            // Step 2: Create cleaning log entry
            val cleaningLog = CleaningLog(
                toiletId = toilet.toiletId,
                toiletName = toilet.name,
                staffId = staffId,
                staffName = staffName,
                cleanedAt = System.currentTimeMillis(),
                hygieneScoreAfter = 100,
                notes = notes,
                zone = toilet.zone,
                createdAt = System.currentTimeMillis()
            )
            val logResult = cleaningLogRepository.logCleaning(cleaningLog)
            if (logResult is Result.Error) return Result.Error(logResult.message)

            // Step 3: Resolve all active alerts for this toilet
            val resolveResult = alertRepository.resolveAlertsForToilet(toilet.toiletId, staffId)
            if (resolveResult is Result.Error) {
                // Non-critical: log but don't fail the entire operation
                // Alerts can be resolved separately if this fails
            }

            Result.Success(Unit)
        } catch (e: Exception) {
            Result.Error("Failed to mark toilet as cleaned: ${e.message}", e)
        }
    }
}
