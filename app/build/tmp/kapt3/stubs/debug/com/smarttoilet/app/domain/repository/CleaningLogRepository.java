package com.smarttoilet.app.domain.repository;

import com.smarttoilet.app.domain.model.CleaningLog;
import com.smarttoilet.app.domain.model.Result;
import kotlinx.coroutines.flow.Flow;

/**
 * Repository interface for cleaning log management.
 * Tracks all cleaning events for analytics and accountability.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u00a6@\u00a2\u0006\u0002\u0010\bJ>\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rH\u00a6@\u00a2\u0006\u0002\u0010\u000eJ\"\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\u00032\u0006\u0010\u0010\u001a\u00020\rH\u00a6@\u00a2\u0006\u0002\u0010\u0011J,\u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\u00030\u00132\u0006\u0010\u0014\u001a\u00020\r2\b\b\u0002\u0010\u0015\u001a\u00020\u0004H&J\u001c\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\r0\u00032\u0006\u0010\u0017\u001a\u00020\u000bH\u00a6@\u00a2\u0006\u0002\u0010\u0018\u00a8\u0006\u0019"}, d2 = {"Lcom/smarttoilet/app/domain/repository/CleaningLogRepository;", "", "getCleaningCount", "Lcom/smarttoilet/app/domain/model/Result;", "", "startDate", "", "endDate", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCleaningLogs", "", "Lcom/smarttoilet/app/domain/model/CleaningLog;", "zone", "", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCleaningLogsByStaff", "staffId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCleaningLogsForToilet", "Lkotlinx/coroutines/flow/Flow;", "toiletId", "limit", "logCleaning", "cleaningLog", "(Lcom/smarttoilet/app/domain/model/CleaningLog;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public abstract interface CleaningLogRepository {
    
    /**
     * Observe recent cleaning logs for a specific toilet.
     */
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<com.smarttoilet.app.domain.model.Result<java.util.List<com.smarttoilet.app.domain.model.CleaningLog>>> getCleaningLogsForToilet(@org.jetbrains.annotations.NotNull()
    java.lang.String toiletId, int limit);
    
    /**
     * Get all cleaning logs within a date range (for reporting).
     */
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getCleaningLogs(@org.jetbrains.annotations.Nullable()
    java.lang.Long startDate, @org.jetbrains.annotations.Nullable()
    java.lang.Long endDate, @org.jetbrains.annotations.Nullable()
    java.lang.String zone, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.smarttoilet.app.domain.model.Result<? extends java.util.List<com.smarttoilet.app.domain.model.CleaningLog>>> $completion);
    
    /**
     * Get cleaning logs by a specific staff member.
     */
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getCleaningLogsByStaff(@org.jetbrains.annotations.NotNull()
    java.lang.String staffId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.smarttoilet.app.domain.model.Result<? extends java.util.List<com.smarttoilet.app.domain.model.CleaningLog>>> $completion);
    
    /**
     * Log a new cleaning event.
     */
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object logCleaning(@org.jetbrains.annotations.NotNull()
    com.smarttoilet.app.domain.model.CleaningLog cleaningLog, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.smarttoilet.app.domain.model.Result<java.lang.String>> $completion);
    
    /**
     * Get total cleanings count for a date range (for metrics).
     */
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getCleaningCount(long startDate, long endDate, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.smarttoilet.app.domain.model.Result<java.lang.Integer>> $completion);
    
    /**
     * Repository interface for cleaning log management.
     * Tracks all cleaning events for analytics and accountability.
     */
    @kotlin.Metadata(mv = {1, 9, 0}, k = 3, xi = 48)
    public static final class DefaultImpls {
    }
}