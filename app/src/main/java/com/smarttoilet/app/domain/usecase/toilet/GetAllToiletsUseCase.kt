package com.smarttoilet.app.domain.usecase.toilet

import com.smarttoilet.app.domain.model.Result
import com.smarttoilet.app.domain.model.Toilet
import com.smarttoilet.app.domain.repository.ToiletRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

/**
 * Use case for retrieving all toilets (Supervisor/Admin view).
 * Returns a real-time Flow that emits whenever any toilet document changes.
 */
class GetAllToiletsUseCase @Inject constructor(
    private val toiletRepository: ToiletRepository
) {
    operator fun invoke(): Flow<Result<List<Toilet>>> {
        return toiletRepository.getAllToilets()
    }
}
