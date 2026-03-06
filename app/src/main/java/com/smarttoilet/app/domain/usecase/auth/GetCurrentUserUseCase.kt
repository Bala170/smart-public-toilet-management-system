package com.smarttoilet.app.domain.usecase.auth

import com.smarttoilet.app.domain.model.User
import com.smarttoilet.app.domain.repository.AuthRepository
import javax.inject.Inject

/**
 * Use case for retrieving the currently authenticated user's profile.
 * Returns null if no user is signed in.
 */
class GetCurrentUserUseCase @Inject constructor(
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke(): User? {
        return authRepository.getCurrentUser()
    }

    /**
     * Quick check without fetching full profile.
     */
    fun isAuthenticated(): Boolean {
        return authRepository.isAuthenticated()
    }
}
