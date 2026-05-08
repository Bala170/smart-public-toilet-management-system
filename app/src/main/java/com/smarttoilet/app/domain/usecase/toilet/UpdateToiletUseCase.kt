package com.smarttoilet.app.domain.usecase.toilet

import com.smarttoilet.app.domain.model.Result
import com.smarttoilet.app.domain.repository.ToiletRepository
import javax.inject.Inject

/**
 * Use case for an Admin to update toilet metadata like name, zone, or supervisor.
 */
class UpdateToiletUseCase @Inject constructor(
    private val repository: ToiletRepository
) {
    suspend operator fun invoke(
        toiletId: String,
        name: String,
        zone: String,
        supervisorId: String
    ): Result<Unit> {
        if (name.isBlank()) return Result.Error("Name cannot be empty")
        if (zone.isBlank()) return Result.Error("Zone cannot be empty")
        
        return repository.updateToiletMetadata(toiletId, name, zone, supervisorId)
    }
}
