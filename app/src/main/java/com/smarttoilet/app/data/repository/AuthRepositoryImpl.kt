package com.smarttoilet.app.data.repository

import com.smarttoilet.app.domain.model.Result
import com.smarttoilet.app.domain.model.User
import com.smarttoilet.app.domain.model.UserRole
import com.smarttoilet.app.domain.repository.AuthRepository
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Local implementation of AuthRepository.
 *
 * Authenticates users by matching email to a known role.
 * Any non-empty email + password with at least 3 characters will succeed.
 * Role is determined by a keyword in the email address:
 *   - Contains "admin"      → ADMIN dashboard
 *   - Contains "supervisor" → SUPERVISOR dashboard
 *   - Anything else         → STAFF dashboard
 *
 * No Firebase / network call is required.
 */
@Singleton
class AuthRepositoryImpl @Inject constructor() : AuthRepository {

    // In-memory session: holds the currently logged-in user
    private var sessionUser: User? = null

    /**
     * Determine the role from the email address.
     * Priority: admin > supervisor > staff (default).
     */
    private fun roleFromEmail(email: String): UserRole {
        val lower = email.lowercase()
        return when {
            lower.contains("admin")      -> UserRole.ADMIN
            lower.contains("supervisor") -> UserRole.SUPERVISOR
            else                         -> UserRole.STAFF
        }
    }

    /**
     * Build a display name from the email local-part (before '@').
     */
    private fun displayNameFromEmail(email: String): String {
        val localPart = email.substringBefore("@").replace(".", " ").replace("_", " ")
        return localPart.split(" ").joinToString(" ") { it.replaceFirstChar(Char::uppercaseChar) }
    }

    override suspend fun login(email: String, password: String): Result<User> {
        // Basic validation
        if (email.isBlank()) return Result.Error("Email cannot be empty")
        if (password.isBlank()) return Result.Error("Password cannot be empty")
        if (!email.contains("@")) return Result.Error("Enter a valid email address")
        if (password.length < 3) return Result.Error("Password must be at least 3 characters")

        val user = User(
            uid         = email.hashCode().toString(),
            email       = email.trim(),
            displayName = displayNameFromEmail(email.trim()),
            role        = roleFromEmail(email.trim()),
            isActive    = true
        )

        sessionUser = user
        return Result.Success(user)
    }

    override suspend fun logout() {
        sessionUser = null
    }

    override suspend fun getCurrentUser(): User? = sessionUser

    override suspend fun getCurrentUserRole(): UserRole? = sessionUser?.role

    override fun isAuthenticated(): Boolean = sessionUser != null

    override suspend fun updateFcmToken(token: String): Result<Unit> = Result.Success(Unit)
}
