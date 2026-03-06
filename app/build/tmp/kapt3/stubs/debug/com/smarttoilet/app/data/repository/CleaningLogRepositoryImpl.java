package com.smarttoilet.app.data.repository;

import com.smarttoilet.app.data.mapper.CleaningLogMapper;
import com.smarttoilet.app.data.remote.firebase.firestore.CleaningLogFirestoreSource;
import com.smarttoilet.app.domain.model.CleaningLog;
import com.smarttoilet.app.domain.model.Result;
import com.smarttoilet.app.domain.repository.CleaningLogRepository;
import kotlinx.coroutines.flow.Flow;
import javax.inject.Inject;
import javax.inject.Singleton;

/**
 * Implementation of CleaningLogRepository using Firestore.
 */
@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J$\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0096@\u00a2\u0006\u0002\u0010\u000bJ8\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\u00062\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0096@\u00a2\u0006\u0002\u0010\u0011J\"\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\u00062\u0006\u0010\u0013\u001a\u00020\u0010H\u0096@\u00a2\u0006\u0002\u0010\u0014J*\u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\u00060\u00162\u0006\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0007H\u0016J\u001c\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00100\u00062\u0006\u0010\u001a\u001a\u00020\u000eH\u0096@\u00a2\u0006\u0002\u0010\u001bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001c"}, d2 = {"Lcom/smarttoilet/app/data/repository/CleaningLogRepositoryImpl;", "Lcom/smarttoilet/app/domain/repository/CleaningLogRepository;", "cleaningLogSource", "Lcom/smarttoilet/app/data/remote/firebase/firestore/CleaningLogFirestoreSource;", "(Lcom/smarttoilet/app/data/remote/firebase/firestore/CleaningLogFirestoreSource;)V", "getCleaningCount", "Lcom/smarttoilet/app/domain/model/Result;", "", "startDate", "", "endDate", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCleaningLogs", "", "Lcom/smarttoilet/app/domain/model/CleaningLog;", "zone", "", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCleaningLogsByStaff", "staffId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCleaningLogsForToilet", "Lkotlinx/coroutines/flow/Flow;", "toiletId", "limit", "logCleaning", "cleaningLog", "(Lcom/smarttoilet/app/domain/model/CleaningLog;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class CleaningLogRepositoryImpl implements com.smarttoilet.app.domain.repository.CleaningLogRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.smarttoilet.app.data.remote.firebase.firestore.CleaningLogFirestoreSource cleaningLogSource = null;
    
    @javax.inject.Inject()
    public CleaningLogRepositoryImpl(@org.jetbrains.annotations.NotNull()
    com.smarttoilet.app.data.remote.firebase.firestore.CleaningLogFirestoreSource cleaningLogSource) {
        super();
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<com.smarttoilet.app.domain.model.Result<java.util.List<com.smarttoilet.app.domain.model.CleaningLog>>> getCleaningLogsForToilet(@org.jetbrains.annotations.NotNull()
    java.lang.String toiletId, int limit) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object getCleaningLogs(@org.jetbrains.annotations.Nullable()
    java.lang.Long startDate, @org.jetbrains.annotations.Nullable()
    java.lang.Long endDate, @org.jetbrains.annotations.Nullable()
    java.lang.String zone, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.smarttoilet.app.domain.model.Result<? extends java.util.List<com.smarttoilet.app.domain.model.CleaningLog>>> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object getCleaningLogsByStaff(@org.jetbrains.annotations.NotNull()
    java.lang.String staffId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.smarttoilet.app.domain.model.Result<? extends java.util.List<com.smarttoilet.app.domain.model.CleaningLog>>> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object logCleaning(@org.jetbrains.annotations.NotNull()
    com.smarttoilet.app.domain.model.CleaningLog cleaningLog, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.smarttoilet.app.domain.model.Result<java.lang.String>> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object getCleaningCount(long startDate, long endDate, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.smarttoilet.app.domain.model.Result<java.lang.Integer>> $completion) {
        return null;
    }
}