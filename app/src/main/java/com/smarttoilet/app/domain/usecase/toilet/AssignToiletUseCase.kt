package com.smarttoilet.app.domain.usecase.toilet

import com.smarttoilet.app.domain.model.Result
import com.smarttoilet.app.domain.repository.ToiletRepository
import javax.inject.Inject

/**
 * Use case for an Admin to assign a toilet block to specific staff members.
 */
class AssignToiletUseCase @Inject constructor(
    private val repository: ToiletRepository
) {
    suspend operator fun invoke(toiletId: String, staffIds: List<String>): Result<Unit> {
        if (toiletId.isBlank()) return Result.Error("Invalid Toilet ID")
        return repository.assignToiletToStaff(toiletId, staffIds)
    }
}
