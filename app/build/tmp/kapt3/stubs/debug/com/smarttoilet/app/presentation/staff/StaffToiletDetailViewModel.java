package com.smarttoilet.app.presentation.staff;

import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import com.smarttoilet.app.domain.model.*;
import com.smarttoilet.app.domain.repository.AlertRepository;
import com.smarttoilet.app.domain.repository.AuthRepository;
import com.smarttoilet.app.domain.repository.CleaningLogRepository;
import com.smarttoilet.app.domain.repository.ToiletRepository;
import com.smarttoilet.app.domain.usecase.cleaning.MarkAsCleanedUseCase;
import dagger.hilt.android.lifecycle.HiltViewModel;
import kotlinx.coroutines.flow.*;
import javax.inject.Inject;

/**
 * ViewModel for Staff Toilet Detail screen.
 * Provides toilet info, active alerts, cleaning logs,
 * and the "Mark as Cleaned" action.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B7\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u00a2\u0006\u0002\u0010\u000eJ\u0006\u0010\u0018\u001a\u00020\u0019J\u0006\u0010\u001a\u001a\u00020\u0019J\b\u0010\u001b\u001a\u00020\u0019H\u0002J\b\u0010\u001c\u001a\u00020\u0019H\u0002J\b\u0010\u001d\u001a\u00020\u0019H\u0002J\u0006\u0010\u001e\u001a\u00020\u0019J\u0006\u0010\u001f\u001a\u00020\u0019R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u0015\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017\u00a8\u0006 "}, d2 = {"Lcom/smarttoilet/app/presentation/staff/StaffToiletDetailViewModel;", "Landroidx/lifecycle/ViewModel;", "savedStateHandle", "Landroidx/lifecycle/SavedStateHandle;", "toiletRepository", "Lcom/smarttoilet/app/domain/repository/ToiletRepository;", "alertRepository", "Lcom/smarttoilet/app/domain/repository/AlertRepository;", "cleaningLogRepository", "Lcom/smarttoilet/app/domain/repository/CleaningLogRepository;", "authRepository", "Lcom/smarttoilet/app/domain/repository/AuthRepository;", "markAsCleanedUseCase", "Lcom/smarttoilet/app/domain/usecase/cleaning/MarkAsCleanedUseCase;", "(Landroidx/lifecycle/SavedStateHandle;Lcom/smarttoilet/app/domain/repository/ToiletRepository;Lcom/smarttoilet/app/domain/repository/AlertRepository;Lcom/smarttoilet/app/domain/repository/CleaningLogRepository;Lcom/smarttoilet/app/domain/repository/AuthRepository;Lcom/smarttoilet/app/domain/usecase/cleaning/MarkAsCleanedUseCase;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/smarttoilet/app/presentation/staff/StaffToiletDetailUiState;", "toiletId", "", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "clearMessages", "", "dismissConfirmDialog", "loadAlerts", "loadCleaningLogs", "loadToiletData", "markAsCleaned", "showConfirmDialog", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class StaffToiletDetailViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.smarttoilet.app.domain.repository.ToiletRepository toiletRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.smarttoilet.app.domain.repository.AlertRepository alertRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.smarttoilet.app.domain.repository.CleaningLogRepository cleaningLogRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.smarttoilet.app.domain.repository.AuthRepository authRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.smarttoilet.app.domain.usecase.cleaning.MarkAsCleanedUseCase markAsCleanedUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String toiletId = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.smarttoilet.app.presentation.staff.StaffToiletDetailUiState> _uiState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.smarttoilet.app.presentation.staff.StaffToiletDetailUiState> uiState = null;
    
    @javax.inject.Inject()
    public StaffToiletDetailViewModel(@org.jetbrains.annotations.NotNull()
    androidx.lifecycle.SavedStateHandle savedStateHandle, @org.jetbrains.annotations.NotNull()
    com.smarttoilet.app.domain.repository.ToiletRepository toiletRepository, @org.jetbrains.annotations.NotNull()
    com.smarttoilet.app.domain.repository.AlertRepository alertRepository, @org.jetbrains.annotations.NotNull()
    com.smarttoilet.app.domain.repository.CleaningLogRepository cleaningLogRepository, @org.jetbrains.annotations.NotNull()
    com.smarttoilet.app.domain.repository.AuthRepository authRepository, @org.jetbrains.annotations.NotNull()
    com.smarttoilet.app.domain.usecase.cleaning.MarkAsCleanedUseCase markAsCleanedUseCase) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.smarttoilet.app.presentation.staff.StaffToiletDetailUiState> getUiState() {
        return null;
    }
    
    private final void loadToiletData() {
    }
    
    private final void loadAlerts() {
    }
    
    private final void loadCleaningLogs() {
    }
    
    public final void showConfirmDialog() {
    }
    
    public final void dismissConfirmDialog() {
    }
    
    /**
     * Mark the toilet as cleaned.
     * Resets hygiene score, resolves alerts, creates cleaning log.
     */
    public final void markAsCleaned() {
    }
    
    public final void clearMessages() {
    }
}