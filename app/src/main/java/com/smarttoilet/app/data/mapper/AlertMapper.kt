package com.smarttoilet.app.data.mapper

import com.google.firebase.Timestamp
import com.smarttoilet.app.data.remote.dto.AlertDto
import com.smarttoilet.app.domain.model.*

/**
 * Mapper between AlertDto (Firestore) and Alert (Domain).
 */
object AlertMapper {

    fun toDomain(dto: AlertDto): Alert {
        return Alert(
            alertId = dto.alertId,
            toiletId = dto.toiletId,
            toiletName = dto.toiletName,
            type = parseAlertType(dto.type),
            severity = parseSeverity(dto.severity),
            description = dto.description,
            reportedBy = dto.reportedBy,
            status = parseStatus(dto.status),
            assignedTo = dto.assignedTo,
            escalatedTo = dto.escalatedTo,
            escalationLevel = dto.escalationLevel,
            escalatedAt = dto.escalatedAt?.toDate()?.time ?: 0L,
            resolvedAt = dto.resolvedAt?.toDate()?.time ?: 0L,
            resolvedBy = dto.resolvedBy,
            createdAt = dto.createdAt?.toDate()?.time ?: 0L,
            updatedAt = dto.updatedAt?.toDate()?.time ?: 0L,
            zone = dto.zone
        )
    }

    fun toDto(alert: Alert): AlertDto {
        return AlertDto(
            alertId = alert.alertId,
            toiletId = alert.toiletId,
            toiletName = alert.toiletName,
            type = alert.type.name,
            severity = alert.severity.name,
            description = alert.description,
            reportedBy = alert.reportedBy,
            status = alert.status.name,
            assignedTo = alert.assignedTo,
            escalatedTo = alert.escalatedTo,
            escalationLevel = alert.escalationLevel,
            escalatedAt = if (alert.escalatedAt > 0) Timestamp(java.util.Date(alert.escalatedAt)) else null,
            resolvedAt = if (alert.resolvedAt > 0) Timestamp(java.util.Date(alert.resolvedAt)) else null,
            resolvedBy = alert.resolvedBy,
            createdAt = Timestamp(java.util.Date(alert.createdAt)),
            updatedAt = Timestamp(java.util.Date(alert.updatedAt)),
            zone = alert.zone
        )
    }

    private fun parseAlertType(type: String): AlertType {
        return try { AlertType.valueOf(type.uppercase()) } catch (e: Exception) { AlertType.HYGIENE_LOW }
    }

    private fun parseSeverity(severity: String): AlertSeverity {
        return try { AlertSeverity.valueOf(severity.uppercase()) } catch (e: Exception) { AlertSeverity.MEDIUM }
    }

    private fun parseStatus(status: String): AlertStatus {
        return try { AlertStatus.valueOf(status.uppercase()) } catch (e: Exception) { AlertStatus.OPEN }
    }
}
