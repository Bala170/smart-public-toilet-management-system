package com.smarttoilet.app.domain.model

/**
 * Enum representing the hygiene/cleaning status of a toilet.
 * Color-coded for visual indicators in the UI.
 */
enum class ToiletStatus {
    GREEN,   // Clean - hygiene score >= 80
    YELLOW,  // Warning - hygiene score 60-79
    RED      // Cleaning Required - hygiene score < 60 or alert triggered
}

/**
 * Domain model representing a toilet unit with its current sensor data and status.
 * This is the core entity of the system, combining physical location info
 * with real-time sensor readings and hygiene metrics.
 */
data class Toilet(
    val toiletId: String = "",
    val name: String = "",
    val zone: String = "",
    val status: ToiletStatus = ToiletStatus.GREEN,
    val currentHygieneScore: Int = 100,
    val usageCountToday: Int = 0,
    val odorPpm: Double = 0.0,          // MQ-135 sensor reading in PPM
    val humidity: Double = 0.0,          // Percentage (0-100)
    val temperature: Double = 0.0,       // Celsius
    val lastCleanedAt: Long = 0L,        // epoch millis
    val lastCleanedBy: String = "",      // user ID of cleaning staff
    val assignedStaff: List<String> = emptyList(),
    val supervisorId: String = "",
    val isActive: Boolean = true,
    val createdAt: Long = 0L,
    val updatedAt: Long = 0L
)
