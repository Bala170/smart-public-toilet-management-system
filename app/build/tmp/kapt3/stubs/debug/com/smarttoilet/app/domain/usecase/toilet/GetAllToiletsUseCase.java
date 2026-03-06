package com.smarttoilet.app.domain.usecase.toilet;

import com.smarttoilet.app.domain.model.Result;
import com.smarttoilet.app.domain.model.Toilet;
import com.smarttoilet.app.domain.repository.ToiletRepository;
import kotlinx.coroutines.flow.Flow;
import javax.inject.Inject;

/**
 * Use case for retrieving all toilets (Supervisor/Admin view).
 * Returns a real-time Flow that emits whenever any toilet document changes.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u001b\u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00070\u0006H\u0086\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n"}, d2 = {"Lcom/smarttoilet/app/domain/usecase/toilet/GetAllToiletsUseCase;", "", "toiletRepository", "Lcom/smarttoilet/app/domain/repository/ToiletRepository;", "(Lcom/smarttoilet/app/domain/repository/ToiletRepository;)V", "invoke", "Lkotlinx/coroutines/flow/Flow;", "Lcom/smarttoilet/app/domain/model/Result;", "", "Lcom/smarttoilet/app/domain/model/Toilet;", "app_debug"})
public final class GetAllToiletsUseCase {
    @org.jetbrains.annotations.NotNull()
    private final com.smarttoilet.app.domain.repository.ToiletRepository toiletRepository = null;
    
    @javax.inject.Inject()
    public GetAllToiletsUseCase(@org.jetbrains.annotations.NotNull()
    com.smarttoilet.app.domain.repository.ToiletRepository toiletRepository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<com.smarttoilet.app.domain.model.Result<java.util.List<com.smarttoilet.app.domain.model.Toilet>>> invoke() {
        return null;
    }
}