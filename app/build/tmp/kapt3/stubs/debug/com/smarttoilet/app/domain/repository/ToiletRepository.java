package com.smarttoilet.app.domain.repository;

import com.smarttoilet.app.domain.model.Result;
import com.smarttoilet.app.domain.model.Toilet;
import kotlinx.coroutines.flow.Flow;

/**
 * Repository interface for toilet CRUD and real-time monitoring.
 * All Flow-returning methods provide real-time Firestore snapshot updates.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00040\u0003H&J\"\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00040\u00032\u0006\u0010\b\u001a\u00020\tH&J\u001c\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u000b\u001a\u00020\tH\u00a6@\u00a2\u0006\u0002\u0010\fJ$\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00042\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\tH\u00a6@\u00a2\u0006\u0002\u0010\u0010J\u001c\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00040\u00032\u0006\u0010\u000b\u001a\u00020\tH&JL\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00042\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\tH\u00a6@\u00a2\u0006\u0002\u0010\u001b\u00a8\u0006\u001c"}, d2 = {"Lcom/smarttoilet/app/domain/repository/ToiletRepository;", "", "getAllToilets", "Lkotlinx/coroutines/flow/Flow;", "Lcom/smarttoilet/app/domain/model/Result;", "", "Lcom/smarttoilet/app/domain/model/Toilet;", "getAssignedToilets", "userId", "", "getToiletById", "toiletId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "markAsCleaned", "", "staffId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observeToilet", "updateSensorData", "usageCount", "", "odorPpm", "", "humidity", "temperature", "hygieneScore", "status", "(Ljava/lang/String;IDDDILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public abstract interface ToiletRepository {
    
    /**
     * Observe all active toilets in real-time.
     * Used by Supervisor and Admin dashboards.
     */
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<com.smarttoilet.app.domain.model.Result<java.util.List<com.smarttoilet.app.domain.model.Toilet>>> getAllToilets();
    
    /**
     * Observe only the toilets assigned to a specific staff member.
     * Used by Cleaning Staff dashboard.
     */
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<com.smarttoilet.app.domain.model.Result<java.util.List<com.smarttoilet.app.domain.model.Toilet>>> getAssignedToilets(@org.jetbrains.annotations.NotNull()
    java.lang.String userId);
    
    /**
     * Get a single toilet by ID (one-shot).
     */
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getToiletById(@org.jetbrains.annotations.NotNull()
    java.lang.String toiletId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.smarttoilet.app.domain.model.Result<com.smarttoilet.app.domain.model.Toilet>> $completion);
    
    /**
     * Observe a single toilet in real-time.
     */
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<com.smarttoilet.app.domain.model.Result<com.smarttoilet.app.domain.model.Toilet>> observeToilet(@org.jetbrains.annotations.NotNull()
    java.lang.String toiletId);
    
    /**
     * Mark a toilet as cleaned:
     * - Reset hygiene score to 100
     * - Update lastCleanedAt to now
     * - Update lastCleanedBy to current user
     * - Set status to GREEN
     */
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object markAsCleaned(@org.jetbrains.annotations.NotNull()
    java.lang.String toiletId, @org.jetbrains.annotations.NotNull()
    java.lang.String staffId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.smarttoilet.app.domain.model.Result<kotlin.Unit>> $completion);
    
    /**
     * Update toilet sensor data (used by simulator).
     */
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object updateSensorData(@org.jetbrains.annotations.NotNull()
    java.lang.String toiletId, int usageCount, double odorPpm, double humidity, double temperature, int hygieneScore, @org.jetbrains.annotations.NotNull()
    java.lang.String status, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.smarttoilet.app.domain.model.Result<kotlin.Unit>> $completion);
}