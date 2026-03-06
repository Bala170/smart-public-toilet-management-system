package com.smarttoilet.app.presentation.common.components;

import androidx.compose.foundation.layout.*;
import androidx.compose.material3.*;
import androidx.compose.runtime.Composable;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.font.FontWeight;
import com.smarttoilet.app.domain.model.Toilet;
import com.smarttoilet.app.domain.model.ToiletStatus;
import com.smarttoilet.app.presentation.common.theme.*;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000&\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a>\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0007\u00a8\u0006\f"}, d2 = {"ToiletCard", "", "toilet", "Lcom/smarttoilet/app/domain/model/Toilet;", "onClick", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "showSensorData", "", "alertMessage", "", "app_debug"})
public final class ToiletCardKt {
    
    /**
     * Reusable card composable displaying toilet information.
     * Shows different levels of detail based on the showSensorData flag.
     * Staff view: hides raw sensor data. Supervisor/Admin view: shows all data.
     */
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable()
    public static final void ToiletCard(@org.jetbrains.annotations.NotNull()
    com.smarttoilet.app.domain.model.Toilet toilet, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onClick, @org.jetbrains.annotations.NotNull()
    androidx.compose.ui.Modifier modifier, boolean showSensorData, @org.jetbrains.annotations.Nullable()
    java.lang.String alertMessage) {
    }
}