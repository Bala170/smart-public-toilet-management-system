package com.smarttoilet.app.domain.usecase.toilet

import com.smarttoilet.app.domain.model.Result
import com.smarttoilet.app.domain.model.Toilet
import com.smarttoilet.app.domain.repository.ToiletRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

/**
 * Use case for retrieving only the toilets assigned to a specific staff member.
 * Staff users should only see their assigned toilet blocks.
 */
class GetAssignedToiletsUseCase @Inject constructor(
    private val toiletRepository: ToiletRepository
) {
    operator fun invoke(userId: String): Flow<Result<List<Toilet>>> {
        return toiletRepository.getAssignedToilets(userId)
    }
}
