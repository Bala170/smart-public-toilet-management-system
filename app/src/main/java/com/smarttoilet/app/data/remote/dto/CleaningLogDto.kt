package com.smarttoilet.app.data.remote.dto

import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.PropertyName

/**
 * Firestore DTO for CleaningLog documents.
 */
data class CleaningLogDto(
    @DocumentId
    val logId: String = "",
    @get:PropertyName("toiletId") @set:PropertyName("toiletId")
    var toiletId: String = "",
    @get:PropertyName("toiletName") @set:PropertyName("toiletName")
    var toiletName: String = "",
    @get:PropertyName("staffId") @set:PropertyName("staffId")
    var staffId: String = "",
    @get:PropertyName("staffName") @set:PropertyName("staffName")
    var staffName: String = "",
    @get:PropertyName("cleanedAt") @set:PropertyName("cleanedAt")
    var cleanedAt: Timestamp? = null,
    @get:PropertyName("hygieneScoreAfter") @set:PropertyName("hygieneScoreAfter")
    var hygieneScoreAfter: Int = 100,
    val notes: String = "",
    val zone: String = "",
    @get:PropertyName("createdAt") @set:PropertyName("createdAt")
    var createdAt: Timestamp? = null
)
