package com.smarttoilet.app.presentation.supervisor;

import androidx.compose.foundation.layout.*;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.*;
import androidx.compose.material3.*;
import androidx.compose.runtime.*;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.font.FontWeight;
import com.smarttoilet.app.domain.model.AlertStatus;
import com.smarttoilet.app.presentation.common.components.*;
import com.smarttoilet.app.presentation.common.theme.*;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a(\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u0007\u00a8\u0006\b"}, d2 = {"SupervisorToiletDetailScreen", "", "toiletId", "", "onNavigateBack", "Lkotlin/Function0;", "viewModel", "Lcom/smarttoilet/app/presentation/supervisor/SupervisorToiletDetailViewModel;", "app_debug"})
public final class SupervisorToiletDetailScreenKt {
    
    /**
     * Supervisor Toilet Detail screen.
     * Shows full sensor data, cleaning log table, alert history,
     * and the ability to acknowledge alerts.
     */
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable()
    public static final void SupervisorToiletDetailScreen(@org.jetbrains.annotations.NotNull()
    java.lang.String toiletId, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onNavigateBack, @org.jetbrains.annotations.NotNull()
    com.smarttoilet.app.presentation.supervisor.SupervisorToiletDetailViewModel viewModel) {
    }
}