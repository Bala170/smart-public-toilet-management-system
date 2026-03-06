package com.smarttoilet.app.presentation.admin;

import android.app.DatePickerDialog;
import androidx.compose.foundation.layout.*;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.*;
import androidx.compose.material3.*;
import androidx.compose.runtime.*;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.font.FontWeight;
import com.smarttoilet.app.presentation.common.components.*;
import java.util.*;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000$\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a \u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007\u001a\"\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0003\u00a8\u0006\f"}, d2 = {"AdminReportsScreen", "", "onNavigateBack", "Lkotlin/Function0;", "viewModel", "Lcom/smarttoilet/app/presentation/admin/AdminDashboardViewModel;", "MetricItem", "label", "", "value", "modifier", "Landroidx/compose/ui/Modifier;", "app_debug"})
public final class AdminReportsScreenKt {
    
    /**
     * Admin Reports screen.
     * Date range picker, generate report, view report metrics,
     * and export to PDF/CSV.
     */
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable()
    public static final void AdminReportsScreen(@org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onNavigateBack, @org.jetbrains.annotations.NotNull()
    com.smarttoilet.app.presentation.admin.AdminDashboardViewModel viewModel) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void MetricItem(java.lang.String label, java.lang.String value, androidx.compose.ui.Modifier modifier) {
    }
}