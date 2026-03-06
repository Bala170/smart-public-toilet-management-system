package com.smarttoilet.app.domain.usecase.cleaning;

import com.smarttoilet.app.domain.model.CleaningLog;
import com.smarttoilet.app.domain.model.Result;
import com.smarttoilet.app.domain.model.Toilet;
import com.smarttoilet.app.domain.repository.AlertRepository;
import com.smarttoilet.app.domain.repository.CleaningLogRepository;
import com.smarttoilet.app.domain.repository.ToiletRepository;
import javax.inject.Inject;

/**
 * Use case for marking a toilet as cleaned.
 * This is a compound operation that:
 * 1. Updates the toilet status to GREEN with score = 100
 * 2. Creates a cleaning log entry
 * 3. Resolves all active alerts for that toilet
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ6\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000fH\u0086B\u00a2\u0006\u0002\u0010\u0012R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0013"}, d2 = {"Lcom/smarttoilet/app/domain/usecase/cleaning/MarkAsCleanedUseCase;", "", "toiletRepository", "Lcom/smarttoilet/app/domain/repository/ToiletRepository;", "cleaningLogRepository", "Lcom/smarttoilet/app/domain/repository/CleaningLogRepository;", "alertRepository", "Lcom/smarttoilet/app/domain/repository/AlertRepository;", "(Lcom/smarttoilet/app/domain/repository/ToiletRepository;Lcom/smarttoilet/app/domain/repository/CleaningLogRepository;Lcom/smarttoilet/app/domain/repository/AlertRepository;)V", "invoke", "Lcom/smarttoilet/app/domain/model/Result;", "", "toilet", "Lcom/smarttoilet/app/domain/model/Toilet;", "staffId", "", "staffName", "notes", "(Lcom/smarttoilet/app/domain/model/Toilet;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class MarkAsCleanedUseCase {
    @org.jetbrains.annotations.NotNull()
    private final com.smarttoilet.app.domain.repository.ToiletRepository toiletRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.smarttoilet.app.domain.repository.CleaningLogRepository cleaningLogRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.smarttoilet.app.domain.repository.AlertRepository alertRepository = null;
    
    @javax.inject.Inject()
    public MarkAsCleanedUseCase(@org.jetbrains.annotations.NotNull()
    com.smarttoilet.app.domain.repository.ToiletRepository toiletRepository, @org.jetbrains.annotations.NotNull()
    com.smarttoilet.app.domain.repository.CleaningLogRepository cleaningLogRepository, @org.jetbrains.annotations.NotNull()
    com.smarttoilet.app.domain.repository.AlertRepository alertRepository) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object invoke(@org.jetbrains.annotations.NotNull()
    com.smarttoilet.app.domain.model.Toilet toilet, @org.jetbrains.annotations.NotNull()
    java.lang.String staffId, @org.jetbrains.annotations.NotNull()
    java.lang.String staffName, @org.jetbrains.annotations.NotNull()
    java.lang.String notes, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.smarttoilet.app.domain.model.Result<kotlin.Unit>> $completion) {
        return null;
    }
}