package com.smarttoilet.app.domain.model

/**
 * Domain model representing a cleaning log entry.
 * Created each time a staff member marks a toilet as cleaned.
 * Tracks who cleaned, when, and the resulting hygiene score.
 */
data class CleaningLog(
    val logId: String = "",
    val toiletId: String = "",
    val toiletName: String = "",         // Denormalized for display
    val staffId: String = "",
    val staffName: String = "",          // Denormalized for display
    val cleanedAt: Long = 0L,            // epoch millis
    val hygieneScoreAfter: Int = 100,    // Score recorded after cleaning
    val notes: String = "",
    val zone: String = "",
    val createdAt: Long = 0L
)
