package com.smarttoilet.app.data.repository

import com.smarttoilet.app.data.mapper.ToiletMapper
import com.smarttoilet.app.data.remote.firebase.firestore.ToiletFirestoreSource
import com.smarttoilet.app.domain.model.Result
import com.smarttoilet.app.domain.model.Toilet
import com.smarttoilet.app.domain.repository.ToiletRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Implementation of ToiletRepository using Firestore.
 * Maps Firestore DTOs to domain models and wraps responses in Result.
 */
@Singleton
class ToiletRepositoryImpl @Inject constructor(
    private val toiletSource: ToiletFirestoreSource
) : ToiletRepository {

    override fun getAllToilets(): Flow<Result<List<Toilet>>> {
        return toiletSource.observeAllToilets()
            .map { dtos ->
                Result.Success(dtos.map { ToiletMapper.toDomain(it) }) as Result<List<Toilet>>
            }
            .catch { e ->
                emit(Result.Error("Failed to load toilets: ${e.message}", e))
            }
    }

    override fun getAssignedToilets(userId: String): Flow<Result<List<Toilet>>> {
        return toiletSource.observeAssignedToilets(userId)
            .map { dtos ->
                Result.Success(dtos.map { ToiletMapper.toDomain(it) }) as Result<List<Toilet>>
            }
            .catch { e ->
                emit(Result.Error("Failed to load assigned toilets: ${e.message}", e))
            }
    }

    override suspend fun getToiletById(toiletId: String): Result<Toilet> {
        return try {
            val dto = toiletSource.getToiletById(toiletId)
                ?: return Result.Error("Toilet not found")
            Result.Success(ToiletMapper.toDomain(dto))
        } catch (e: Exception) {
            Result.Error("Failed to get toilet: ${e.message}", e)
        }
    }

    override fun observeToilet(toiletId: String): Flow<Result<Toilet>> {
        return toiletSource.observeToilet(toiletId)
            .map { dto ->
                if (dto != null) {
                    Result.Success(ToiletMapper.toDomain(dto)) as Result<Toilet>
                } else {
                    Result.Error("Toilet not found")
                }
            }
            .catch { e ->
                emit(Result.Error("Failed to observe toilet: ${e.message}", e))
            }
    }

    override suspend fun markAsCleaned(toiletId: String, staffId: String): Result<Unit> {
        return try {
            toiletSource.markAsCleaned(toiletId, staffId)
            Result.Success(Unit)
        } catch (e: Exception) {
            Result.Error("Failed to mark as cleaned: ${e.message}", e)
        }
    }

    override suspend fun updateSensorData(
        toiletId: String,
        usageCount: Int,
        odorPpm: Double,
        humidity: Double,
        temperature: Double,
        hygieneScore: Int,
        status: String
    ): Result<Unit> {
        return try {
            toiletSource.updateSensorData(toiletId, usageCount, odorPpm, humidity, temperature, hygieneScore, status)
            Result.Success(Unit)
        } catch (e: Exception) {
            Result.Error("Failed to update sensor data: ${e.message}", e)
        }
    }
}
