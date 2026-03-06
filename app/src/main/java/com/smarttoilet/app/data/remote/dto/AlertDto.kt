package com.smarttoilet.app.data.remote.dto

import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.PropertyName

/**
 * Firestore DTO for Alert documents.
 */
data class AlertDto(
    @DocumentId
    val alertId: String = "",
    @get:PropertyName("toiletId") @set:PropertyName("toiletId")
    var toiletId: String = "",
    @get:PropertyName("toiletName") @set:PropertyName("toiletName")
    var toiletName: String = "",
    val type: String = "HYGIENE_LOW",
    val severity: String = "MEDIUM",
    val description: String = "",
    @get:PropertyName("reportedBy") @set:PropertyName("reportedBy")
    var reportedBy: String = "system",
    val status: String = "OPEN",
    @get:PropertyName("assignedTo") @set:PropertyName("assignedTo")
    var assignedTo: String = "",
    @get:PropertyName("escalatedTo") @set:PropertyName("escalatedTo")
    var escalatedTo: String = "",
    @get:PropertyName("escalationLevel") @set:PropertyName("escalationLevel")
    var escalationLevel: Int = 0,
    @get:PropertyName("escalatedAt") @set:PropertyName("escalatedAt")
    var escalatedAt: Timestamp? = null,
    @get:PropertyName("resolvedAt") @set:PropertyName("resolvedAt")
    var resolvedAt: Timestamp? = null,
    @get:PropertyName("resolvedBy") @set:PropertyName("resolvedBy")
    var resolvedBy: String = "",
    @get:PropertyName("createdAt") @set:PropertyName("createdAt")
    var createdAt: Timestamp? = null,
    @get:PropertyName("updatedAt") @set:PropertyName("updatedAt")
    var updatedAt: Timestamp? = null,
    val zone: String = ""
)
