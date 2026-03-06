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

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Be\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\n\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\u0002\u0010\u0010J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\b0\u0005H\u00c6\u0003J\t\u0010\u001e\u001a\u00020\nH\u00c6\u0003J\t\u0010\u001f\u001a\u00020\nH\u00c6\u0003J\t\u0010 \u001a\u00020\nH\u00c6\u0003J\t\u0010!\u001a\u00020\nH\u00c6\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u000fH\u00c6\u0003Ji\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u00c6\u0001J\u0013\u0010$\u001a\u00020\n2\b\u0010%\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010&\u001a\u00020\'H\u00d6\u0001J\t\u0010(\u001a\u00020\u000fH\u00d6\u0001R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\r\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0015R\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0015R\u0011\u0010\f\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a\u00a8\u0006)"}, d2 = {"Lcom/smarttoilet/app/presentation/staff/StaffToiletDetailUiState;", "", "toilet", "Lcom/smarttoilet/app/domain/model/Toilet;", "alerts", "", "Lcom/smarttoilet/app/domain/model/Alert;", "cleaningLogs", "Lcom/smarttoilet/app/domain/model/CleaningLog;", "isLoading", "", "isCleaning", "showConfirmDialog", "cleaningSuccess", "errorMessage", "", "(Lcom/smarttoilet/app/domain/model/Toilet;Ljava/util/List;Ljava/util/List;ZZZZLjava/lang/String;)V", "getAlerts", "()Ljava/util/List;", "getCleaningLogs", "getCleaningSuccess", "()Z", "getErrorMessage", "()Ljava/lang/String;", "getShowConfirmDialog", "getToilet", "()Lcom/smarttoilet/app/domain/model/Toilet;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "", "toString", "app_debug"})
public final class StaffToiletDetailUiState {
    @org.jetbrains.annotations.Nullable()
    private final com.smarttoilet.app.domain.model.Toilet toilet = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.smarttoilet.app.domain.model.Alert> alerts = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.smarttoilet.app.domain.model.CleaningLog> cleaningLogs = null;
    private final boolean isLoading = false;
    private final boolean isCleaning = false;
    private final boolean showConfirmDialog = false;
    private final boolean cleaningSuccess = false;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String errorMessage = null;
    
    public StaffToiletDetailUiState(@org.jetbrains.annotations.Nullable()
    com.smarttoilet.app.domain.model.Toilet toilet, @org.jetbrains.annotations.NotNull()
    java.util.List<com.smarttoilet.app.domain.model.Alert> alerts, @org.jetbrains.annotations.NotNull()
    java.util.List<com.smarttoilet.app.domain.model.CleaningLog> cleaningLogs, boolean isLoading, boolean isCleaning, boolean showConfirmDialog, boolean cleaningSuccess, @org.jetbrains.annotations.Nullable()
    java.lang.String errorMessage) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.smarttoilet.app.domain.model.Toilet getToilet() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.smarttoilet.app.domain.model.Alert> getAlerts() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.smarttoilet.app.domain.model.CleaningLog> getCleaningLogs() {
        return null;
    }
    
    public final boolean isLoading() {
        return false;
    }
    
    public final boolean isCleaning() {
        return false;
    }
    
    public final boolean getShowConfirmDialog() {
        return false;
    }
    
    public final boolean getCleaningSuccess() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getErrorMessage() {
        return null;
    }
    
    public StaffToiletDetailUiState() {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.smarttoilet.app.domain.model.Toilet component1() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.smarttoilet.app.domain.model.Alert> component2() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.smarttoilet.app.domain.model.CleaningLog> component3() {
        return null;
    }
    
    public final boolean component4() {
        return false;
    }
    
    public final boolean component5() {
        return false;
    }
    
    public final boolean component6() {
        return false;
    }
    
    public final boolean component7() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component8() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.smarttoilet.app.presentation.staff.StaffToiletDetailUiState copy(@org.jetbrains.annotations.Nullable()
    com.smarttoilet.app.domain.model.Toilet toilet, @org.jetbrains.annotations.NotNull()
    java.util.List<com.smarttoilet.app.domain.model.Alert> alerts, @org.jetbrains.annotations.NotNull()
    java.util.List<com.smarttoilet.app.domain.model.CleaningLog> cleaningLogs, boolean isLoading, boolean isCleaning, boolean showConfirmDialog, boolean cleaningSuccess, @org.jetbrains.annotations.Nullable()
    java.lang.String errorMessage) {
        return null;
    }
    
    @java.lang.Override()
    public boolean equals(@org.jetbrains.annotations.Nullable()
    java.lang.Object other) {
        return false;
    }
    
    @java.lang.Override()
    public int hashCode() {
        return 0;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.lang.String toString() {
        return null;
    }
}