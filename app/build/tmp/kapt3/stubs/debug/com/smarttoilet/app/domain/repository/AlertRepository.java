package com.smarttoilet.app.domain.repository;

import com.smarttoilet.app.domain.model.Alert;
import com.smarttoilet.app.domain.model.AlertStatus;
import com.smarttoilet.app.domain.model.Result;
import kotlinx.coroutines.flow.Flow;

/**
 * Repository interface for alert management.
 * Handles creation, resolution, and real-time observation of cleaning alerts.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u00a6@\u00a2\u0006\u0002\u0010\u0007J\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\u0006\u0010\t\u001a\u00020\nH\u00a6@\u00a2\u0006\u0002\u0010\u000bJ\u001a\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u000e0\u00030\rH&J\"\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u000e0\u00030\r2\u0006\u0010\u0010\u001a\u00020\u0006H&J\"\u0010\u0011\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u000e0\u00030\r2\u0006\u0010\u0012\u001a\u00020\u0006H&J2\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u000e0\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u00a6@\u00a2\u0006\u0002\u0010\u0017J$\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0006H\u00a6@\u00a2\u0006\u0002\u0010\u001aJ$\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0006H\u00a6@\u00a2\u0006\u0002\u0010\u001aJ$\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001eH\u00a6@\u00a2\u0006\u0002\u0010\u001f\u00a8\u0006 "}, d2 = {"Lcom/smarttoilet/app/domain/repository/AlertRepository;", "", "acknowledgeAlert", "Lcom/smarttoilet/app/domain/model/Result;", "", "alertId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createAlert", "alert", "Lcom/smarttoilet/app/domain/model/Alert;", "(Lcom/smarttoilet/app/domain/model/Alert;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getActiveAlerts", "Lkotlinx/coroutines/flow/Flow;", "", "getAlertsByToilet", "toiletId", "getAlertsByZone", "zone", "getAllAlerts", "startDate", "", "endDate", "(Ljava/lang/Long;Ljava/lang/Long;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resolveAlert", "resolvedBy", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resolveAlertsForToilet", "updateAlertStatus", "status", "Lcom/smarttoilet/app/domain/model/AlertStatus;", "(Ljava/lang/String;Lcom/smarttoilet/app/domain/model/AlertStatus;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public abstract interface AlertRepository {
    
    /**
     * Observe all active (non-resolved) alerts in real-time.
     */
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<com.smarttoilet.app.domain.model.Result<java.util.List<com.smarttoilet.app.domain.model.Alert>>> getActiveAlerts();
    
    /**
     * Observe alerts for a specific toilet in real-time.
     */
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<com.smarttoilet.app.domain.model.Result<java.util.List<com.smarttoilet.app.domain.model.Alert>>> getAlertsByToilet(@org.jetbrains.annotations.NotNull()
    java.lang.String toiletId);
    
    /**
     * Observe alerts in a specific zone.
     */
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<com.smarttoilet.app.domain.model.Result<java.util.List<com.smarttoilet.app.domain.model.Alert>>> getAlertsByZone(@org.jetbrains.annotations.NotNull()
    java.lang.String zone);
    
    /**
     * Get all alerts (including resolved) for reporting.
     */
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getAllAlerts(@org.jetbrains.annotations.Nullable()
    java.lang.Long startDate, @org.jetbrains.annotations.Nullable()
    java.lang.Long endDate, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.smarttoilet.app.domain.model.Result<? extends java.util.List<com.smarttoilet.app.domain.model.Alert>>> $completion);
    
    /**
     * Create a new alert when a threshold is exceeded.
     */
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object createAlert(@org.jetbrains.annotations.NotNull()
    com.smarttoilet.app.domain.model.Alert alert, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.smarttoilet.app.domain.model.Result<java.lang.String>> $completion);
    
    /**
     * Resolve an alert (marks as RESOLVED, records resolver and timestamp).
     */
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object resolveAlert(@org.jetbrains.annotations.NotNull()
    java.lang.String alertId, @org.jetbrains.annotations.NotNull()
    java.lang.String resolvedBy, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.smarttoilet.app.domain.model.Result<kotlin.Unit>> $completion);
    
    /**
     * Acknowledge an alert (marks as ACKNOWLEDGED by staff).
     */
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object acknowledgeAlert(@org.jetbrains.annotations.NotNull()
    java.lang.String alertId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.smarttoilet.app.domain.model.Result<kotlin.Unit>> $completion);
    
    /**
     * Resolve all open alerts for a specific toilet.
     * Called when a toilet is marked as cleaned.
     */
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object resolveAlertsForToilet(@org.jetbrains.annotations.NotNull()
    java.lang.String toiletId, @org.jetbrains.annotations.NotNull()
    java.lang.String resolvedBy, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.smarttoilet.app.domain.model.Result<kotlin.Unit>> $completion);
    
    /**
     * Update alert status (used for escalation).
     */
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object updateAlertStatus(@org.jetbrains.annotations.NotNull()
    java.lang.String alertId, @org.jetbrains.annotations.NotNull()
    com.smarttoilet.app.domain.model.AlertStatus status, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.smarttoilet.app.domain.model.Result<kotlin.Unit>> $completion);
    
    /**
     * Repository interface for alert management.
     * Handles creation, resolution, and real-time observation of cleaning alerts.
     */
    @kotlin.Metadata(mv = {1, 9, 0}, k = 3, xi = 48)
    public static final class DefaultImpls {
    }
}