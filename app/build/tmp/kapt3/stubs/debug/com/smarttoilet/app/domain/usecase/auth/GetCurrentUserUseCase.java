package com.smarttoilet.app.domain.usecase.auth;

import com.smarttoilet.app.domain.model.User;
import com.smarttoilet.app.domain.repository.AuthRepository;
import javax.inject.Inject;

/**
 * Use case for retrieving the currently authenticated user's profile.
 * Returns null if no user is signed in.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0086B\u00a2\u0006\u0002\u0010\u0007J\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n"}, d2 = {"Lcom/smarttoilet/app/domain/usecase/auth/GetCurrentUserUseCase;", "", "authRepository", "Lcom/smarttoilet/app/domain/repository/AuthRepository;", "(Lcom/smarttoilet/app/domain/repository/AuthRepository;)V", "invoke", "Lcom/smarttoilet/app/domain/model/User;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isAuthenticated", "", "app_debug"})
public final class GetCurrentUserUseCase {
    @org.jetbrains.annotations.NotNull()
    private final com.smarttoilet.app.domain.repository.AuthRepository authRepository = null;
    
    @javax.inject.Inject()
    public GetCurrentUserUseCase(@org.jetbrains.annotations.NotNull()
    com.smarttoilet.app.domain.repository.AuthRepository authRepository) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object invoke(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.smarttoilet.app.domain.model.User> $completion) {
        return null;
    }
    
    /**
     * Quick check without fetching full profile.
     */
    public final boolean isAuthenticated() {
        return false;
    }
}