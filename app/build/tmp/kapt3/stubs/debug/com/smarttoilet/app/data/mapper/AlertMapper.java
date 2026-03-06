package com.smarttoilet.app.data.mapper;

import com.google.firebase.Timestamp;
import com.smarttoilet.app.data.remote.dto.AlertDto;
import com.smarttoilet.app.domain.model.*;

/**
 * Mapper between AlertDto (Firestore) and Alert (Domain).
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0006H\u0002J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0006H\u0002J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u000e\u00a8\u0006\u0013"}, d2 = {"Lcom/smarttoilet/app/data/mapper/AlertMapper;", "", "()V", "parseAlertType", "Lcom/smarttoilet/app/domain/model/AlertType;", "type", "", "parseSeverity", "Lcom/smarttoilet/app/domain/model/AlertSeverity;", "severity", "parseStatus", "Lcom/smarttoilet/app/domain/model/AlertStatus;", "status", "toDomain", "Lcom/smarttoilet/app/domain/model/Alert;", "dto", "Lcom/smarttoilet/app/data/remote/dto/AlertDto;", "toDto", "alert", "app_debug"})
public final class AlertMapper {
    @org.jetbrains.annotations.NotNull()
    public static final com.smarttoilet.app.data.mapper.AlertMapper INSTANCE = null;
    
    private AlertMapper() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.smarttoilet.app.domain.model.Alert toDomain(@org.jetbrains.annotations.NotNull()
    com.smarttoilet.app.data.remote.dto.AlertDto dto) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.smarttoilet.app.data.remote.dto.AlertDto toDto(@org.jetbrains.annotations.NotNull()
    com.smarttoilet.app.domain.model.Alert alert) {
        return null;
    }
    
    private final com.smarttoilet.app.domain.model.AlertType parseAlertType(java.lang.String type) {
        return null;
    }
    
    private final com.smarttoilet.app.domain.model.AlertSeverity parseSeverity(java.lang.String severity) {
        return null;
    }
    
    private final com.smarttoilet.app.domain.model.AlertStatus parseStatus(java.lang.String status) {
        return null;
    }
}