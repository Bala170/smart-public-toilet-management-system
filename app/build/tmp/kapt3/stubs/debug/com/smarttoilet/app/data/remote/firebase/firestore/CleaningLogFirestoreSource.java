package com.smarttoilet.app.data.remote.firebase.firestore;

import com.google.firebase.Timestamp;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.Query;
import com.smarttoilet.app.data.remote.dto.CleaningLogDto;
import com.smarttoilet.app.util.Constants;
import kotlinx.coroutines.flow.Flow;
import javax.inject.Inject;
import javax.inject.Singleton;

/**
 * Firestore data source for cleaning log operations.
 */
@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u001e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010\u000eJ2\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0086@\u00a2\u0006\u0002\u0010\u0014J\u001c\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0016\u001a\u00020\u0013H\u0086@\u00a2\u0006\u0002\u0010\u0017J\u0016\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0011H\u0086@\u00a2\u0006\u0002\u0010\u001aJ\"\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u001c2\u0006\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\nR\u0014\u0010\u0005\u001a\u00020\u00068BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001f"}, d2 = {"Lcom/smarttoilet/app/data/remote/firebase/firestore/CleaningLogFirestoreSource;", "", "firestore", "Lcom/google/firebase/firestore/FirebaseFirestore;", "(Lcom/google/firebase/firestore/FirebaseFirestore;)V", "collection", "Lcom/google/firebase/firestore/CollectionReference;", "getCollection", "()Lcom/google/firebase/firestore/CollectionReference;", "getCleaningCount", "", "startDate", "", "endDate", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCleaningLogs", "", "Lcom/smarttoilet/app/data/remote/dto/CleaningLogDto;", "zone", "", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCleaningLogsByStaff", "staffId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logCleaning", "dto", "(Lcom/smarttoilet/app/data/remote/dto/CleaningLogDto;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observeCleaningLogs", "Lkotlinx/coroutines/flow/Flow;", "toiletId", "limit", "app_debug"})
public final class CleaningLogFirestoreSource {
    @org.jetbrains.annotations.NotNull()
    private final com.google.firebase.firestore.FirebaseFirestore firestore = null;
    
    @javax.inject.Inject()
    public CleaningLogFirestoreSource(@org.jetbrains.annotations.NotNull()
    com.google.firebase.firestore.FirebaseFirestore firestore) {
        super();
    }
    
    private final com.google.firebase.firestore.CollectionReference getCollection() {
        return null;
    }
    
    /**
     * Observe recent cleaning logs for a toilet in real-time.
     */
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.smarttoilet.app.data.remote.dto.CleaningLogDto>> observeCleaningLogs(@org.jetbrains.annotations.NotNull()
    java.lang.String toiletId, int limit) {
        return null;
    }
    
    /**
     * Get cleaning logs within a date range (one-shot, for reporting).
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getCleaningLogs(@org.jetbrains.annotations.Nullable()
    java.lang.Long startDate, @org.jetbrains.annotations.Nullable()
    java.lang.Long endDate, @org.jetbrains.annotations.Nullable()
    java.lang.String zone, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.smarttoilet.app.data.remote.dto.CleaningLogDto>> $completion) {
        return null;
    }
    
    /**
     * Get cleaning logs by staff member (one-shot).
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getCleaningLogsByStaff(@org.jetbrains.annotations.NotNull()
    java.lang.String staffId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.smarttoilet.app.data.remote.dto.CleaningLogDto>> $completion) {
        return null;
    }
    
    /**
     * Create a new cleaning log document.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object logCleaning(@org.jetbrains.annotations.NotNull()
    com.smarttoilet.app.data.remote.dto.CleaningLogDto dto, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.String> $completion) {
        return null;
    }
    
    /**
     * Get count of cleaning logs in a date range.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getCleaningCount(long startDate, long endDate, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion) {
        return null;
    }
}