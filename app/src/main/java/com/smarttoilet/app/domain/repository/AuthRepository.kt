package com.smarttoilet.app.domain.repository

import com.smarttoilet.app.domain.model.Result
import com.smarttoilet.app.domain.model.User
import com.smarttoilet.app.domain.model.UserRole

/**
 * Repository interface for authentication operations.
 * Implementation handles Firebase Auth and Firestore user profile reads.
 */
interface AuthRepository {

    /**
     * Sign in with email and password.
     * Returns the authenticated User with role information.
     */
    suspend fun login(email: String, password: String): Result<User>

    /**
     * Sign out the current user and clear local caches.
     */
    suspend fun logout()

    /**
     * Get the currently authenticated user's profile.
     * Returns null if not authenticated.
     */
    suspend fun getCurrentUser(): User?

    /**
     * Get the role of the currently authenticated user.
     * Reads from Firestore user document.
     */
    suspend fun getCurrentUserRole(): UserRole?

    /**
     * Check if a user is currently authenticated.
     */
    fun isAuthenticated(): Boolean

    /**
     * Update the FCM token for the current user in Firestore.
     */
    suspend fun updateFcmToken(token: String): Result<Unit>
}
