package com.smarttoilet.app.data.mapper

import com.google.firebase.Timestamp
import com.smarttoilet.app.data.remote.dto.ToiletDto
import com.smarttoilet.app.domain.model.Toilet
import com.smarttoilet.app.domain.model.ToiletStatus

/**
 * Mapper between ToiletDto (Firestore) and Toilet (Domain).
 */
object ToiletMapper {

    fun toDomain(dto: ToiletDto): Toilet {
        return Toilet(
            toiletId = dto.toiletId,
            name = dto.name,
            zone = dto.zone,
            status = parseStatus(dto.status),
            currentHygieneScore = dto.currentHygieneScore,
            usageCountToday = dto.usageCountToday,
            odorPpm = dto.odorPpm,
            humidity = dto.humidity,
            temperature = dto.temperature,
            lastCleanedAt = dto.lastCleanedAt?.toDate()?.time ?: 0L,
            lastCleanedBy = dto.lastCleanedBy,
            assignedStaff = dto.assignedStaff,
            supervisorId = dto.supervisorId,
            isActive = dto.isActive,
            createdAt = dto.createdAt?.toDate()?.time ?: 0L,
            updatedAt = dto.updatedAt?.toDate()?.time ?: 0L
        )
    }

    fun toDto(toilet: Toilet): ToiletDto {
        return ToiletDto(
            toiletId = toilet.toiletId,
            name = toilet.name,
            zone = toilet.zone,
            status = toilet.status.name,
            currentHygieneScore = toilet.currentHygieneScore,
            usageCountToday = toilet.usageCountToday,
            odorPpm = toilet.odorPpm,
            humidity = toilet.humidity,
            temperature = toilet.temperature,
            lastCleanedAt = Timestamp(java.util.Date(toilet.lastCleanedAt)),
            lastCleanedBy = toilet.lastCleanedBy,
            assignedStaff = toilet.assignedStaff,
            supervisorId = toilet.supervisorId,
            isActive = toilet.isActive,
            createdAt = Timestamp(java.util.Date(toilet.createdAt)),
            updatedAt = Timestamp(java.util.Date(toilet.updatedAt))
        )
    }

    private fun parseStatus(status: String): ToiletStatus {
        return when (status.uppercase()) {
            "GREEN" -> ToiletStatus.GREEN
            "YELLOW" -> ToiletStatus.YELLOW
            "RED" -> ToiletStatus.RED
            else -> ToiletStatus.GREEN
        }
    }
}
