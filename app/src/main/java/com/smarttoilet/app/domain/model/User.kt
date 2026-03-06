package com.smarttoilet.app.domain.model

/**
 * Enum representing the three user roles in the system.
 * Each role has different access levels and dashboard views.
 */
enum class UserRole {
    STAFF,       // Cleaning staff - can view assigned toilets, mark as cleaned
    SUPERVISOR,  // Supervisor - can view all toilets, analytics, manage alerts
    ADMIN        // Admin - full access, reports, system health, user management
}

/**
 * Domain model representing a user in the system.
 * Pure Kotlin - no Android or Firebase dependencies.
 */
data class User(
    val uid: String = "",
    val email: String = "",
    val displayName: String = "",
    val phone: String = "",
    val role: UserRole = UserRole.STAFF,
    val assignedZone: String = "",
    val assignedToilets: List<String> = emptyList(),
    val fcmToken: String = "",
    val isActive: Boolean = true,
    val createdAt: Long = 0L,   // epoch millis
    val updatedAt: Long = 0L
)
