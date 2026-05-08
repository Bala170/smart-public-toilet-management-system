package com.smarttoilet.app.domain.usecase.auth

import com.smarttoilet.app.domain.model.Result
import com.smarttoilet.app.domain.model.User
import com.smarttoilet.app.domain.model.UserRole
import com.smarttoilet.app.domain.repository.AuthRepository
import javax.inject.Inject

/**
 * Use case for user registration.
 */
class RegisterUseCase @Inject constructor(
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke(
        email: String,
        password: String,
        displayName: String,
        role: UserRole
    ): Result<User> {
        if (email.isBlank() || !email.contains("@")) {
            return Result.Error("Enter a valid email")
        }
        if (password.length < 6) {
            return Result.Error("Password must be at least 6 characters")
        }
        if (displayName.isBlank()) {
            return Result.Error("Display name cannot be empty")
        }
        
        return authRepository.register(email.trim(), password, displayName.trim(), role)
    }
}
