package com.smarttoilet.app.data.repository

import com.smarttoilet.app.data.mapper.AlertMapper
import com.smarttoilet.app.data.remote.firebase.firestore.AlertFirestoreSource
import com.smarttoilet.app.domain.model.Alert
import com.smarttoilet.app.domain.model.AlertStatus
import com.smarttoilet.app.domain.model.Result
import com.smarttoilet.app.domain.repository.AlertRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Implementation of AlertRepository using Firestore.
 */
@Singleton
class AlertRepositoryImpl @Inject constructor(
    private val alertSource: AlertFirestoreSource
) : AlertRepository {

    override fun getActiveAlerts(): Flow<Result<List<Alert>>> {
        return alertSource.observeActiveAlerts()
            .map { dtos ->
                Result.Success(dtos.map { AlertMapper.toDomain(it) }) as Result<List<Alert>>
            }
            .catch { e ->
                emit(Result.Error("Failed to load alerts: ${e.message}", e))
            }
    }

    override fun getAlertsByToilet(toiletId: String): Flow<Result<List<Alert>>> {
        return alertSource.observeAlertsByToilet(toiletId)
            .map { dtos ->
                Result.Success(dtos.map { AlertMapper.toDomain(it) }) as Result<List<Alert>>
            }
            .catch { e ->
                emit(Result.Error("Failed to load alerts: ${e.message}", e))
            }
    }

    override fun getAlertsByZone(zone: String): Flow<Result<List<Alert>>> {
        return alertSource.observeAlertsByZone(zone)
            .map { dtos ->
                Result.Success(dtos.map { AlertMapper.toDomain(it) }) as Result<List<Alert>>
            }
            .catch { e ->
                emit(Result.Error("Failed to load alerts: ${e.message}", e))
            }
    }

    override suspend fun getAllAlerts(startDate: Long?, endDate: Long?): Result<List<Alert>> {
        return try {
            val dtos = alertSource.getAllAlerts(startDate, endDate)
            Result.Success(dtos.map { AlertMapper.toDomain(it) })
        } catch (e: Exception) {
            Result.Error("Failed to load alerts: ${e.message}", e)
        }
    }

    override suspend fun createAlert(alert: Alert): Result<String> {
        return try {
            val dto = AlertMapper.toDto(alert)
            val id = alertSource.createAlert(dto)
            Result.Success(id)
        } catch (e: Exception) {
            Result.Error("Failed to create alert: ${e.message}", e)
        }
    }

    override suspend fun resolveAlert(alertId: String, resolvedBy: String): Result<Unit> {
        return try {
            alertSource.resolveAlert(alertId, resolvedBy)
            Result.Success(Unit)
        } catch (e: Exception) {
            Result.Error("Failed to resolve alert: ${e.message}", e)
        }
    }

    override suspend fun acknowledgeAlert(alertId: String): Result<Unit> {
        return try {
            alertSource.acknowledgeAlert(alertId)
            Result.Success(Unit)
        } catch (e: Exception) {
            Result.Error("Failed to acknowledge alert: ${e.message}", e)
        }
    }

    override suspend fun resolveAlertsForToilet(toiletId: String, resolvedBy: String): Result<Unit> {
        return try {
            alertSource.resolveAlertsForToilet(toiletId, resolvedBy)
            Result.Success(Unit)
        } catch (e: Exception) {
            Result.Error("Failed to resolve alerts: ${e.message}", e)
        }
    }

    override suspend fun updateAlertStatus(alertId: String, status: AlertStatus): Result<Unit> {
        return try {
            alertSource.updateAlertStatus(alertId, status.name)
            Result.Success(Unit)
        } catch (e: Exception) {
            Result.Error("Failed to update alert status: ${e.message}", e)
        }
    }
}
