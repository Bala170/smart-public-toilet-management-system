package com.smarttoilet.app.domain.usecase.auth

import com.smarttoilet.app.domain.repository.AuthRepository
import javax.inject.Inject

/**
 * Use case for logging out the current user.
 * Clears Firebase Auth session and local caches.
 */
class LogoutUseCase @Inject constructor(
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke() {
        authRepository.logout()
    }
}
