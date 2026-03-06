package com.smarttoilet.app.presentation.staff;

import androidx.lifecycle.ViewModel;
import com.smarttoilet.app.domain.model.Alert;
import com.smarttoilet.app.domain.model.Result;
import com.smarttoilet.app.domain.model.Toilet;
import com.smarttoilet.app.domain.model.User;
import com.smarttoilet.app.domain.repository.AlertRepository;
import com.smarttoilet.app.domain.repository.AuthRepository;
import com.smarttoilet.app.domain.usecase.toilet.GetAssignedToiletsUseCase;
import dagger.hilt.android.lifecycle.HiltViewModel;
import kotlinx.coroutines.flow.*;
import javax.inject.Inject;

/**
 * ViewModel for the Cleaning Staff Dashboard.
 * Loads assigned toilets and their active alerts in real-time.
 * Staff can only see their assigned toilet blocks.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\b\u0010\u0010\u001a\u00020\u0011H\u0002J\u0006\u0010\u0012\u001a\u00020\u0011R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f\u00a8\u0006\u0013"}, d2 = {"Lcom/smarttoilet/app/presentation/staff/StaffDashboardViewModel;", "Landroidx/lifecycle/ViewModel;", "getAssignedToiletsUseCase", "Lcom/smarttoilet/app/domain/usecase/toilet/GetAssignedToiletsUseCase;", "authRepository", "Lcom/smarttoilet/app/domain/repository/AuthRepository;", "alertRepository", "Lcom/smarttoilet/app/domain/repository/AlertRepository;", "(Lcom/smarttoilet/app/domain/usecase/toilet/GetAssignedToiletsUseCase;Lcom/smarttoilet/app/domain/repository/AuthRepository;Lcom/smarttoilet/app/domain/repository/AlertRepository;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/smarttoilet/app/presentation/staff/StaffDashboardUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "loadData", "", "logout", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class StaffDashboardViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.smarttoilet.app.domain.usecase.toilet.GetAssignedToiletsUseCase getAssignedToiletsUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final com.smarttoilet.app.domain.repository.AuthRepository authRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.smarttoilet.app.domain.repository.AlertRepository alertRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.smarttoilet.app.presentation.staff.StaffDashboardUiState> _uiState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.smarttoilet.app.presentation.staff.StaffDashboardUiState> uiState = null;
    
    @javax.inject.Inject()
    public StaffDashboardViewModel(@org.jetbrains.annotations.NotNull()
    com.smarttoilet.app.domain.usecase.toilet.GetAssignedToiletsUseCase getAssignedToiletsUseCase, @org.jetbrains.annotations.NotNull()
    com.smarttoilet.app.domain.repository.AuthRepository authRepository, @org.jetbrains.annotations.NotNull()
    com.smarttoilet.app.domain.repository.AlertRepository alertRepository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.smarttoilet.app.presentation.staff.StaffDashboardUiState> getUiState() {
        return null;
    }
    
    private final void loadData() {
    }
    
    public final void logout() {
    }
}