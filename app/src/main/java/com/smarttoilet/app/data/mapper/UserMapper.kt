package com.smarttoilet.app.data.mapper

import com.google.firebase.Timestamp
import com.smarttoilet.app.data.remote.dto.UserDto
import com.smarttoilet.app.domain.model.User
import com.smarttoilet.app.domain.model.UserRole

/**
 * Mapper between UserDto (Firestore) and User (Domain).
 * Handles Timestamp↔Long and String↔Enum conversions.
 */
object UserMapper {

    fun toDomain(dto: UserDto): User {
        return User(
            uid = dto.uid,
            email = dto.email,
            displayName = dto.displayName,
            phone = dto.phone,
            role = parseRole(dto.role),
            assignedZone = dto.assignedZone,
            assignedToilets = dto.assignedToilets,
            fcmToken = dto.fcmToken,
            isActive = dto.isActive,
            createdAt = dto.createdAt?.toDate()?.time ?: 0L,
            updatedAt = dto.updatedAt?.toDate()?.time ?: 0L
        )
    }

    fun toDto(user: User): UserDto {
        return UserDto(
            uid = user.uid,
            email = user.email,
            displayName = user.displayName,
            phone = user.phone,
            role = user.role.name.lowercase(),
            assignedZone = user.assignedZone,
            assignedToilets = user.assignedToilets,
            fcmToken = user.fcmToken,
            isActive = user.isActive,
            createdAt = Timestamp(java.util.Date(user.createdAt)),
            updatedAt = Timestamp(java.util.Date(user.updatedAt))
        )
    }

    private fun parseRole(role: String): UserRole {
        return when (role.uppercase()) {
            "ADMIN" -> UserRole.ADMIN
            "SUPERVISOR" -> UserRole.SUPERVISOR
            else -> UserRole.STAFF
        }
    }
}
