package com.smarttoilet.app.presentation.supervisor;

import androidx.lifecycle.ViewModel;
import com.smarttoilet.app.domain.model.Alert;
import com.smarttoilet.app.domain.model.Result;
import com.smarttoilet.app.domain.model.Toilet;
import com.smarttoilet.app.domain.model.User;
import com.smarttoilet.app.domain.usecase.toilet.GetAllToiletsUseCase;
import com.smarttoilet.app.domain.usecase.auth.GetCurrentUserUseCase;
import com.smarttoilet.app.domain.repository.AlertRepository;
import com.smarttoilet.app.domain.repository.AuthRepository;
import dagger.hilt.android.lifecycle.HiltViewModel;
import kotlinx.coroutines.flow.*;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u0006\u0010\u001e\u001a\u00020\u001fJ\b\u0010 \u001a\u00020\u001fH\u0002J\u0006\u0010!\u001a\u00020\u001fJ\b\u0010\"\u001a\u00020\u001fH\u0002J\b\u0010#\u001a\u00020\u001fH\u0002J\u000e\u0010$\u001a\u00020\u001f2\u0006\u0010%\u001a\u00020\u000fR\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u000e\u001a\u00020\u000f8F\u00a2\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0012\u001a\u00020\u000f8F\u00a2\u0006\u0006\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0014\u001a\u00020\u000f8F\u00a2\u0006\u0006\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\u0016\u001a\u00020\u000f8F\u00a2\u0006\u0006\u001a\u0004\b\u0017\u0010\u0011R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\r0\u0019\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u001c\u001a\u00020\u000f8F\u00a2\u0006\u0006\u001a\u0004\b\u001d\u0010\u0011\u00a8\u0006&"}, d2 = {"Lcom/smarttoilet/app/presentation/supervisor/SupervisorDashboardViewModel;", "Landroidx/lifecycle/ViewModel;", "getAllToiletsUseCase", "Lcom/smarttoilet/app/domain/usecase/toilet/GetAllToiletsUseCase;", "getCurrentUserUseCase", "Lcom/smarttoilet/app/domain/usecase/auth/GetCurrentUserUseCase;", "alertRepository", "Lcom/smarttoilet/app/domain/repository/AlertRepository;", "authRepository", "Lcom/smarttoilet/app/domain/repository/AuthRepository;", "(Lcom/smarttoilet/app/domain/usecase/toilet/GetAllToiletsUseCase;Lcom/smarttoilet/app/domain/usecase/auth/GetCurrentUserUseCase;Lcom/smarttoilet/app/domain/repository/AlertRepository;Lcom/smarttoilet/app/domain/repository/AuthRepository;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/smarttoilet/app/presentation/supervisor/SupervisorDashboardUiState;", "averageHygieneScore", "", "getAverageHygieneScore", "()I", "greenCount", "getGreenCount", "redCount", "getRedCount", "totalToilets", "getTotalToilets", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "yellowCount", "getYellowCount", "clearError", "", "loadUser", "logout", "observeAlerts", "observeToilets", "selectTab", "index", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class SupervisorDashboardViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.smarttoilet.app.domain.usecase.toilet.GetAllToiletsUseCase getAllToiletsUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final com.smarttoilet.app.domain.usecase.auth.GetCurrentUserUseCase getCurrentUserUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final com.smarttoilet.app.domain.repository.AlertRepository alertRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.smarttoilet.app.domain.repository.AuthRepository authRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.smarttoilet.app.presentation.supervisor.SupervisorDashboardUiState> _uiState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.smarttoilet.app.presentation.supervisor.SupervisorDashboardUiState> uiState = null;
    
    @javax.inject.Inject()
    public SupervisorDashboardViewModel(@org.jetbrains.annotations.NotNull()
    com.smarttoilet.app.domain.usecase.toilet.GetAllToiletsUseCase getAllToiletsUseCase, @org.jetbrains.annotations.NotNull()
    com.smarttoilet.app.domain.usecase.auth.GetCurrentUserUseCase getCurrentUserUseCase, @org.jetbrains.annotations.NotNull()
    com.smarttoilet.app.domain.repository.AlertRepository alertRepository, @org.jetbrains.annotations.NotNull()
    com.smarttoilet.app.domain.repository.AuthRepository authRepository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.smarttoilet.app.presentation.supervisor.SupervisorDashboardUiState> getUiState() {
        return null;
    }
    
    private final void loadUser() {
    }
    
    private final void observeToilets() {
    }
    
    private final void observeAlerts() {
    }
    
    public final void selectTab(int index) {
    }
    
    public final void logout() {
    }
    
    public final void clearError() {
    }
    
    public final int getTotalToilets() {
        return 0;
    }
    
    public final int getGreenCount() {
        return 0;
    }
    
    public final int getYellowCount() {
        return 0;
    }
    
    public final int getRedCount() {
        return 0;
    }
    
    public final int getAverageHygieneScore() {
        return 0;
    }
}