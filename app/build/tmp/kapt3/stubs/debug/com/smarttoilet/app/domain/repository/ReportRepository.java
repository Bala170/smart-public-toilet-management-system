package com.smarttoilet.app.domain.repository;

import com.smarttoilet.app.domain.model.Report;
import com.smarttoilet.app.domain.model.Result;

/**
 * Repository interface for report generation and retrieval.
 * Handles aggregation logic for admin-level analytics.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J>\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0006H\u00a6@\u00a2\u0006\u0002\u0010\fJ\u001c\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u000e\u001a\u00020\u0006H\u00a6@\u00a2\u0006\u0002\u0010\u000fJ$\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00110\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u0013H\u00a6@\u00a2\u0006\u0002\u0010\u0014\u00a8\u0006\u0015"}, d2 = {"Lcom/smarttoilet/app/domain/repository/ReportRepository;", "", "generateReport", "Lcom/smarttoilet/app/domain/model/Result;", "Lcom/smarttoilet/app/domain/model/Report;", "type", "", "zone", "periodStart", "", "periodEnd", "generatedBy", "(Ljava/lang/String;Ljava/lang/String;JJLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getReportById", "reportId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getReports", "", "limit", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public abstract interface ReportRepository {
    
    /**
     * Generate a report for the given parameters.
     * Aggregates data from toilets, cleaning logs, and alerts collections.
     */
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object generateReport(@org.jetbrains.annotations.NotNull()
    java.lang.String type, @org.jetbrains.annotations.Nullable()
    java.lang.String zone, long periodStart, long periodEnd, @org.jetbrains.annotations.NotNull()
    java.lang.String generatedBy, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.smarttoilet.app.domain.model.Result<com.smarttoilet.app.domain.model.Report>> $completion);
    
    /**
     * Get previously generated reports.
     */
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getReports(int limit, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.smarttoilet.app.domain.model.Result<? extends java.util.List<com.smarttoilet.app.domain.model.Report>>> $completion);
    
    /**
     * Get a specific report by ID.
     */
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getReportById(@org.jetbrains.annotations.NotNull()
    java.lang.String reportId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.smarttoilet.app.domain.model.Result<com.smarttoilet.app.domain.model.Report>> $completion);
    
    /**
     * Repository interface for report generation and retrieval.
     * Handles aggregation logic for admin-level analytics.
     */
    @kotlin.Metadata(mv = {1, 9, 0}, k = 3, xi = 48)
    public static final class DefaultImpls {
    }
}