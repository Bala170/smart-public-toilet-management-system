package com.smarttoilet.app.domain.usecase.auth

import com.smarttoilet.app.domain.model.Result
import com.smarttoilet.app.domain.model.User
import com.smarttoilet.app.domain.repository.AuthRepository
import javax.inject.Inject

/**
 * Use case for user login.
 * Delegates to AuthRepository which performs local credential validation
 * and returns a User with the appropriate role derived from the email.
 */
class LoginUseCase @Inject constructor(
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke(email: String, password: String): Result<User> {
        return authRepository.login(email.trim(), password)
    }
}
