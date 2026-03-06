package com.smarttoilet.app.data.mapper

import com.google.firebase.Timestamp
import com.smarttoilet.app.data.remote.dto.CleaningLogDto
import com.smarttoilet.app.domain.model.CleaningLog

/**
 * Mapper between CleaningLogDto (Firestore) and CleaningLog (Domain).
 */
object CleaningLogMapper {

    fun toDomain(dto: CleaningLogDto): CleaningLog {
        return CleaningLog(
            logId = dto.logId,
            toiletId = dto.toiletId,
            toiletName = dto.toiletName,
            staffId = dto.staffId,
            staffName = dto.staffName,
            cleanedAt = dto.cleanedAt?.toDate()?.time ?: 0L,
            hygieneScoreAfter = dto.hygieneScoreAfter,
            notes = dto.notes,
            zone = dto.zone,
            createdAt = dto.createdAt?.toDate()?.time ?: 0L
        )
    }

    fun toDto(log: CleaningLog): CleaningLogDto {
        return CleaningLogDto(
            logId = log.logId,
            toiletId = log.toiletId,
            toiletName = log.toiletName,
            staffId = log.staffId,
            staffName = log.staffName,
            cleanedAt = Timestamp(java.util.Date(log.cleanedAt)),
            hygieneScoreAfter = log.hygieneScoreAfter,
            notes = log.notes,
            zone = log.zone,
            createdAt = Timestamp(java.util.Date(log.createdAt))
        )
    }
}
