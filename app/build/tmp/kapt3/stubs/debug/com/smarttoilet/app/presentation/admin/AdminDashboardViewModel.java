package com.smarttoilet.app.presentation.admin;

import androidx.lifecycle.ViewModel;
import com.smarttoilet.app.data.simulator.DatabaseSeeder;
import com.smarttoilet.app.data.simulator.SensorSimulator;
import com.smarttoilet.app.domain.model.*;
import com.smarttoilet.app.domain.repository.AlertRepository;
import com.smarttoilet.app.domain.repository.AuthRepository;
import com.smarttoilet.app.domain.usecase.toilet.GetAllToiletsUseCase;
import com.smarttoilet.app.domain.usecase.auth.GetCurrentUserUseCase;
import com.smarttoilet.app.domain.usecase.report.GenerateReportUseCase;
import com.smarttoilet.app.domain.usecase.report.ExportPdfUseCase;
import com.smarttoilet.app.domain.usecase.report.ExportCsvUseCase;
import dagger.hilt.android.lifecycle.HiltViewModel;
import kotlinx.coroutines.flow.*;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001BO\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u00a2\u0006\u0002\u0010\u0014J\u0006\u0010\u001c\u001a\u00020\u001dJ\u0006\u0010\u001e\u001a\u00020\u001dJ\u0006\u0010\u001f\u001a\u00020\u001dJ\u0006\u0010 \u001a\u00020\u001dJ\u0016\u0010!\u001a\u00020\u001d2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020#J\b\u0010%\u001a\u00020\u001dH\u0002J\u0006\u0010&\u001a\u00020\u001dJ\b\u0010\'\u001a\u00020\u001dH\u0002J\b\u0010(\u001a\u00020\u001dH\u0002J\u0006\u0010)\u001a\u00020\u001dJ\u0006\u0010*\u001a\u00020\u001dJ\u000e\u0010+\u001a\u00020\u001d2\u0006\u0010,\u001a\u00020-R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0019\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b\u00a8\u0006."}, d2 = {"Lcom/smarttoilet/app/presentation/admin/AdminDashboardViewModel;", "Landroidx/lifecycle/ViewModel;", "getAllToiletsUseCase", "Lcom/smarttoilet/app/domain/usecase/toilet/GetAllToiletsUseCase;", "getCurrentUserUseCase", "Lcom/smarttoilet/app/domain/usecase/auth/GetCurrentUserUseCase;", "generateReportUseCase", "Lcom/smarttoilet/app/domain/usecase/report/GenerateReportUseCase;", "exportPdfUseCase", "Lcom/smarttoilet/app/domain/usecase/report/ExportPdfUseCase;", "exportCsvUseCase", "Lcom/smarttoilet/app/domain/usecase/report/ExportCsvUseCase;", "alertRepository", "Lcom/smarttoilet/app/domain/repository/AlertRepository;", "authRepository", "Lcom/smarttoilet/app/domain/repository/AuthRepository;", "databaseSeeder", "Lcom/smarttoilet/app/data/simulator/DatabaseSeeder;", "sensorSimulator", "Lcom/smarttoilet/app/data/simulator/SensorSimulator;", "(Lcom/smarttoilet/app/domain/usecase/toilet/GetAllToiletsUseCase;Lcom/smarttoilet/app/domain/usecase/auth/GetCurrentUserUseCase;Lcom/smarttoilet/app/domain/usecase/report/GenerateReportUseCase;Lcom/smarttoilet/app/domain/usecase/report/ExportPdfUseCase;Lcom/smarttoilet/app/domain/usecase/report/ExportCsvUseCase;Lcom/smarttoilet/app/domain/repository/AlertRepository;Lcom/smarttoilet/app/domain/repository/AuthRepository;Lcom/smarttoilet/app/data/simulator/DatabaseSeeder;Lcom/smarttoilet/app/data/simulator/SensorSimulator;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/smarttoilet/app/presentation/admin/AdminDashboardUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "clearError", "", "clearExportSuccess", "exportReportCsv", "exportReportPdf", "generateReport", "startDate", "", "endDate", "loadUser", "logout", "observeAlerts", "observeToilets", "seedDemoData", "simulateOnce", "toggleSimulator", "enable", "", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class AdminDashboardViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.smarttoilet.app.domain.usecase.toilet.GetAllToiletsUseCase getAllToiletsUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final com.smarttoilet.app.domain.usecase.auth.GetCurrentUserUseCase getCurrentUserUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final com.smarttoilet.app.domain.usecase.report.GenerateReportUseCase generateReportUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final com.smarttoilet.app.domain.usecase.report.ExportPdfUseCase exportPdfUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final com.smarttoilet.app.domain.usecase.report.ExportCsvUseCase exportCsvUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final com.smarttoilet.app.domain.repository.AlertRepository alertRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.smarttoilet.app.domain.repository.AuthRepository authRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.smarttoilet.app.data.simulator.DatabaseSeeder databaseSeeder = null;
    @org.jetbrains.annotations.NotNull()
    private final com.smarttoilet.app.data.simulator.SensorSimulator sensorSimulator = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.smarttoilet.app.presentation.admin.AdminDashboardUiState> _uiState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.smarttoilet.app.presentation.admin.AdminDashboardUiState> uiState = null;
    
    @javax.inject.Inject()
    public AdminDashboardViewModel(@org.jetbrains.annotations.NotNull()
    com.smarttoilet.app.domain.usecase.toilet.GetAllToiletsUseCase getAllToiletsUseCase, @org.jetbrains.annotations.NotNull()
    com.smarttoilet.app.domain.usecase.auth.GetCurrentUserUseCase getCurrentUserUseCase, @org.jetbrains.annotations.NotNull()
    com.smarttoilet.app.domain.usecase.report.GenerateReportUseCase generateReportUseCase, @org.jetbrains.annotations.NotNull()
    com.smarttoilet.app.domain.usecase.report.ExportPdfUseCase exportPdfUseCase, @org.jetbrains.annotations.NotNull()
    com.smarttoilet.app.domain.usecase.report.ExportCsvUseCase exportCsvUseCase, @org.jetbrains.annotations.NotNull()
    com.smarttoilet.app.domain.repository.AlertRepository alertRepository, @org.jetbrains.annotations.NotNull()
    com.smarttoilet.app.domain.repository.AuthRepository authRepository, @org.jetbrains.annotations.NotNull()
    com.smarttoilet.app.data.simulator.DatabaseSeeder databaseSeeder, @org.jetbrains.annotations.NotNull()
    com.smarttoilet.app.data.simulator.SensorSimulator sensorSimulator) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.smarttoilet.app.presentation.admin.AdminDashboardUiState> getUiState() {
        return null;
    }
    
    private final void loadUser() {
    }
    
    private final void observeToilets() {
    }
    
    private final void observeAlerts() {
    }
    
    public final void generateReport(long startDate, long endDate) {
    }
    
    public final void exportReportPdf() {
    }
    
    public final void exportReportCsv() {
    }
    
    public final void logout() {
    }
    
    public final void seedDemoData() {
    }
    
    public final void toggleSimulator(boolean enable) {
    }
    
    public final void simulateOnce() {
    }
    
    public final void clearError() {
    }
    
    public final void clearExportSuccess() {
    }
}