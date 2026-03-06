package com.smarttoilet.app.domain.usecase.toilet;

import com.smarttoilet.app.domain.model.Result;
import com.smarttoilet.app.domain.model.Toilet;
import com.smarttoilet.app.domain.repository.ToiletRepository;
import kotlinx.coroutines.flow.Flow;
import javax.inject.Inject;

/**
 * Use case for retrieving only the toilets assigned to a specific staff member.
 * Staff users should only see their assigned toilet blocks.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J#\u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00070\u00062\u0006\u0010\n\u001a\u00020\u000bH\u0086\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f"}, d2 = {"Lcom/smarttoilet/app/domain/usecase/toilet/GetAssignedToiletsUseCase;", "", "toiletRepository", "Lcom/smarttoilet/app/domain/repository/ToiletRepository;", "(Lcom/smarttoilet/app/domain/repository/ToiletRepository;)V", "invoke", "Lkotlinx/coroutines/flow/Flow;", "Lcom/smarttoilet/app/domain/model/Result;", "", "Lcom/smarttoilet/app/domain/model/Toilet;", "userId", "", "app_debug"})
public final class GetAssignedToiletsUseCase {
    @org.jetbrains.annotations.NotNull()
    private final com.smarttoilet.app.domain.repository.ToiletRepository toiletRepository = null;
    
    @javax.inject.Inject()
    public GetAssignedToiletsUseCase(@org.jetbrains.annotations.NotNull()
    com.smarttoilet.app.domain.repository.ToiletRepository toiletRepository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<com.smarttoilet.app.domain.model.Result<java.util.List<com.smarttoilet.app.domain.model.Toilet>>> invoke(@org.jetbrains.annotations.NotNull()
    java.lang.String userId) {
        return null;
    }
}