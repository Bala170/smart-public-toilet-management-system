package com.smarttoilet.app.data.remote.dto

import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.PropertyName

/**
 * Firestore DTO for User documents.
 * Maps directly to/from Firestore document fields.
 * Uses default values for Firestore deserialization compatibility.
 */
data class UserDto(
    @DocumentId
    val uid: String = "",
    val email: String = "",
    @get:PropertyName("displayName") @set:PropertyName("displayName")
    var displayName: String = "",
    val phone: String = "",
    val role: String = "staff",
    @get:PropertyName("assignedZone") @set:PropertyName("assignedZone")
    var assignedZone: String = "",
    @get:PropertyName("assignedToilets") @set:PropertyName("assignedToilets")
    var assignedToilets: List<String> = emptyList(),
    @get:PropertyName("fcmToken") @set:PropertyName("fcmToken")
    var fcmToken: String = "",
    @get:PropertyName("isActive") @set:PropertyName("isActive")
    var isActive: Boolean = true,
    @get:PropertyName("createdAt") @set:PropertyName("createdAt")
    var createdAt: Timestamp? = null,
    @get:PropertyName("updatedAt") @set:PropertyName("updatedAt")
    var updatedAt: Timestamp? = null
)
