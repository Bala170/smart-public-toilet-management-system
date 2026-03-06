package com.smarttoilet.app.presentation.supervisor;

import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import com.smarttoilet.app.domain.model.*;
import com.smarttoilet.app.domain.repository.AlertRepository;
import com.smarttoilet.app.domain.repository.CleaningLogRepository;
import com.smarttoilet.app.domain.repository.ToiletRepository;
import dagger.hilt.android.lifecycle.HiltViewModel;
import kotlinx.coroutines.flow.*;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000fJ\u0006\u0010\u0017\u001a\u00020\u0015J\b\u0010\u0018\u001a\u00020\u0015H\u0002J\b\u0010\u0019\u001a\u00020\u0015H\u0002J\b\u0010\u001a\u001a\u00020\u0015H\u0002R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013\u00a8\u0006\u001b"}, d2 = {"Lcom/smarttoilet/app/presentation/supervisor/SupervisorToiletDetailViewModel;", "Landroidx/lifecycle/ViewModel;", "savedStateHandle", "Landroidx/lifecycle/SavedStateHandle;", "toiletRepository", "Lcom/smarttoilet/app/domain/repository/ToiletRepository;", "alertRepository", "Lcom/smarttoilet/app/domain/repository/AlertRepository;", "cleaningLogRepository", "Lcom/smarttoilet/app/domain/repository/CleaningLogRepository;", "(Landroidx/lifecycle/SavedStateHandle;Lcom/smarttoilet/app/domain/repository/ToiletRepository;Lcom/smarttoilet/app/domain/repository/AlertRepository;Lcom/smarttoilet/app/domain/repository/CleaningLogRepository;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/smarttoilet/app/presentation/supervisor/SupervisorToiletDetailUiState;", "toiletId", "", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "acknowledgeAlert", "", "alertId", "clearError", "observeAlerts", "observeCleaningLogs", "observeToilet", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class SupervisorToiletDetailViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.smarttoilet.app.domain.repository.ToiletRepository toiletRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.smarttoilet.app.domain.repository.AlertRepository alertRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.smarttoilet.app.domain.repository.CleaningLogRepository cleaningLogRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String toiletId = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.smarttoilet.app.presentation.supervisor.SupervisorToiletDetailUiState> _uiState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.smarttoilet.app.presentation.supervisor.SupervisorToiletDetailUiState> uiState = null;
    
    @javax.inject.Inject()
    public SupervisorToiletDetailViewModel(@org.jetbrains.annotations.NotNull()
    androidx.lifecycle.SavedStateHandle savedStateHandle, @org.jetbrains.annotations.NotNull()
    com.smarttoilet.app.domain.repository.ToiletRepository toiletRepository, @org.jetbrains.annotations.NotNull()
    com.smarttoilet.app.domain.repository.AlertRepository alertRepository, @org.jetbrains.annotations.NotNull()
    com.smarttoilet.app.domain.repository.CleaningLogRepository cleaningLogRepository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.smarttoilet.app.presentation.supervisor.SupervisorToiletDetailUiState> getUiState() {
        return null;
    }
    
    private final void observeToilet() {
    }
    
    private final void observeAlerts() {
    }
    
    private final void observeCleaningLogs() {
    }
    
    public final void acknowledgeAlert(@org.jetbrains.annotations.NotNull()
    java.lang.String alertId) {
    }
    
    public final void clearError() {
    }
}