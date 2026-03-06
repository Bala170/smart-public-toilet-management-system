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

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0017\b\u0086\b\u0018\u00002\u00020\u0001BQ\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u00a2\u0006\u0002\u0010\u000fJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\b0\u0005H\u00c6\u0003J\t\u0010\u001d\u001a\u00020\nH\u00c6\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\fH\u00c6\u0003J\t\u0010\u001f\u001a\u00020\u000eH\u00c6\u0003JU\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\u000eH\u00c6\u0001J\u0013\u0010!\u001a\u00020\n2\b\u0010\"\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010#\u001a\u00020\u000eH\u00d6\u0001J\t\u0010$\u001a\u00020\fH\u00d6\u0001R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0014R\u0011\u0010\r\u001a\u00020\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019\u00a8\u0006%"}, d2 = {"Lcom/smarttoilet/app/presentation/supervisor/SupervisorDashboardUiState;", "", "user", "Lcom/smarttoilet/app/domain/model/User;", "toilets", "", "Lcom/smarttoilet/app/domain/model/Toilet;", "activeAlerts", "Lcom/smarttoilet/app/domain/model/Alert;", "isLoading", "", "errorMessage", "", "selectedTabIndex", "", "(Lcom/smarttoilet/app/domain/model/User;Ljava/util/List;Ljava/util/List;ZLjava/lang/String;I)V", "getActiveAlerts", "()Ljava/util/List;", "getErrorMessage", "()Ljava/lang/String;", "()Z", "getSelectedTabIndex", "()I", "getToilets", "getUser", "()Lcom/smarttoilet/app/domain/model/User;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "app_debug"})
public final class SupervisorDashboardUiState {
    @org.jetbrains.annotations.Nullable()
    private final com.smarttoilet.app.domain.model.User user = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.smarttoilet.app.domain.model.Toilet> toilets = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.smarttoilet.app.domain.model.Alert> activeAlerts = null;
    private final boolean isLoading = false;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String errorMessage = null;
    private final int selectedTabIndex = 0;
    
    public SupervisorDashboardUiState(@org.jetbrains.annotations.Nullable()
    com.smarttoilet.app.domain.model.User user, @org.jetbrains.annotations.NotNull()
    java.util.List<com.smarttoilet.app.domain.model.Toilet> toilets, @org.jetbrains.annotations.NotNull()
    java.util.List<com.smarttoilet.app.domain.model.Alert> activeAlerts, boolean isLoading, @org.jetbrains.annotations.Nullable()
    java.lang.String errorMessage, int selectedTabIndex) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.smarttoilet.app.domain.model.User getUser() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.smarttoilet.app.domain.model.Toilet> getToilets() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.smarttoilet.app.domain.model.Alert> getActiveAlerts() {
        return null;
    }
    
    public final boolean isLoading() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getErrorMessage() {
        return null;
    }
    
    public final int getSelectedTabIndex() {
        return 0;
    }
    
    public SupervisorDashboardUiState() {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.smarttoilet.app.domain.model.User component1() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.smarttoilet.app.domain.model.Toilet> component2() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.smarttoilet.app.domain.model.Alert> component3() {
        return null;
    }
    
    public final boolean component4() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component5() {
        return null;
    }
    
    public final int component6() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.smarttoilet.app.presentation.supervisor.SupervisorDashboardUiState copy(@org.jetbrains.annotations.Nullable()
    com.smarttoilet.app.domain.model.User user, @org.jetbrains.annotations.NotNull()
    java.util.List<com.smarttoilet.app.domain.model.Toilet> toilets, @org.jetbrains.annotations.NotNull()
    java.util.List<com.smarttoilet.app.domain.model.Alert> activeAlerts, boolean isLoading, @org.jetbrains.annotations.Nullable()
    java.lang.String errorMessage, int selectedTabIndex) {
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