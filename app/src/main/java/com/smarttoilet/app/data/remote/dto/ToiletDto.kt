package com.smarttoilet.app.data.remote.dto

import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.PropertyName

/**
 * Firestore DTO for Toilet documents.
 * Contains both toilet metadata and real-time sensor readings.
 */
data class ToiletDto(
    @DocumentId
    val toiletId: String = "",
    val name: String = "",
    val zone: String = "",
    val status: String = "GREEN",
    @get:PropertyName("currentHygieneScore") @set:PropertyName("currentHygieneScore")
    var currentHygieneScore: Int = 100,
    @get:PropertyName("usageCountToday") @set:PropertyName("usageCountToday")
    var usageCountToday: Int = 0,
    @get:PropertyName("odorPpm") @set:PropertyName("odorPpm")
    var odorPpm: Double = 0.0,
    val humidity: Double = 0.0,
    val temperature: Double = 0.0,
    @get:PropertyName("lastCleanedAt") @set:PropertyName("lastCleanedAt")
    var lastCleanedAt: Timestamp? = null,
    @get:PropertyName("lastCleanedBy") @set:PropertyName("lastCleanedBy")
    var lastCleanedBy: String = "",
    @get:PropertyName("assignedStaff") @set:PropertyName("assignedStaff")
    var assignedStaff: List<String> = emptyList(),
    @get:PropertyName("supervisorId") @set:PropertyName("supervisorId")
    var supervisorId: String = "",
    @get:PropertyName("isActive") @set:PropertyName("isActive")
    var isActive: Boolean = true,
    @get:PropertyName("createdAt") @set:PropertyName("createdAt")
    var createdAt: Timestamp? = null,
    @get:PropertyName("updatedAt") @set:PropertyName("updatedAt")
    var updatedAt: Timestamp? = null
)
