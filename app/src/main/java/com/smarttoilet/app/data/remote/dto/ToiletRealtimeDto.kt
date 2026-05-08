package com.smarttoilet.app.data.remote.dto

import com.google.firebase.database.IgnoreExtraProperties

/**
 * Realtime Database DTO for Toilet sensor data.
 * Matches the structure sent by IoT devices (like ESP32).
 */
@IgnoreExtraProperties
data class ToiletRealtimeDto(
    val usageCount: Int = 0,
    val gasLevel: Double = 0.0,
    val humidity: Double = 0.0,
    val lightStatus: String = "OFF",
    val cleaningStatus: String = "CLEAN"
)
