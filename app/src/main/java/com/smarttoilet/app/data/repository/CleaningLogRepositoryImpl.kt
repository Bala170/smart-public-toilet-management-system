package com.smarttoilet.app.data.repository

import com.smarttoilet.app.data.mapper.CleaningLogMapper
import com.smarttoilet.app.data.remote.firebase.firestore.CleaningLogFirestoreSource
import com.smarttoilet.app.domain.model.CleaningLog
import com.smarttoilet.app.domain.model.Result
import com.smarttoilet.app.domain.repository.CleaningLogRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Implementation of CleaningLogRepository using Firestore.
 */
@Singleton
class CleaningLogRepositoryImpl @Inject constructor(
    private val cleaningLogSource: CleaningLogFirestoreSource
) : CleaningLogRepository {

    override fun getCleaningLogsForToilet(toiletId: String, limit: Int): Flow<Result<List<CleaningLog>>> {
        return cleaningLogSource.observeCleaningLogs(toiletId, limit)
            .map { dtos ->
                Result.Success(dtos.map { CleaningLogMapper.toDomain(it) }) as Result<List<CleaningLog>>
            }
            .catch { e ->
                emit(Result.Error("Failed to load cleaning logs: ${e.message}", e))
            }
    }

    override suspend fun getCleaningLogs(
        startDate: Long?,
        endDate: Long?,
        zone: String?
    ): Result<List<CleaningLog>> {
        return try {
            val dtos = cleaningLogSource.getCleaningLogs(startDate, endDate, zone)
            Result.Success(dtos.map { CleaningLogMapper.toDomain(it) })
        } catch (e: Exception) {
            Result.Error("Failed to load cleaning logs: ${e.message}", e)
        }
    }

    override suspend fun getCleaningLogsByStaff(staffId: String): Result<List<CleaningLog>> {
        return try {
            val dtos = cleaningLogSource.getCleaningLogsByStaff(staffId)
            Result.Success(dtos.map { CleaningLogMapper.toDomain(it) })
        } catch (e: Exception) {
            Result.Error("Failed to load cleaning logs: ${e.message}", e)
        }
    }

    override suspend fun logCleaning(cleaningLog: CleaningLog): Result<String> {
        return try {
            val dto = CleaningLogMapper.toDto(cleaningLog)
            val id = cleaningLogSource.logCleaning(dto)
            Result.Success(id)
        } catch (e: Exception) {
            Result.Error("Failed to log cleaning: ${e.message}", e)
        }
    }

    override suspend fun getCleaningCount(startDate: Long, endDate: Long): Result<Int> {
        return try {
            val count = cleaningLogSource.getCleaningCount(startDate, endDate)
            Result.Success(count)
        } catch (e: Exception) {
            Result.Error("Failed to get cleaning count: ${e.message}", e)
        }
    }
}
