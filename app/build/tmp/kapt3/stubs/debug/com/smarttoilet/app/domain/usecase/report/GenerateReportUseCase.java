package com.smarttoilet.app.domain.usecase.report;

import com.smarttoilet.app.domain.model.*;
import com.smarttoilet.app.domain.repository.AlertRepository;
import com.smarttoilet.app.domain.repository.CleaningLogRepository;
import com.smarttoilet.app.domain.repository.ReportRepository;
import com.smarttoilet.app.domain.repository.ToiletRepository;
import javax.inject.Inject;

/**
 * Use case for generating analytical reports.
 * Aggregates data from toilets, cleaning logs, and alerts
 * to produce comprehensive metrics for admin dashboard.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ>\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u000fH\u0086B\u00a2\u0006\u0002\u0010\u0014R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0015"}, d2 = {"Lcom/smarttoilet/app/domain/usecase/report/GenerateReportUseCase;", "", "reportRepository", "Lcom/smarttoilet/app/domain/repository/ReportRepository;", "cleaningLogRepository", "Lcom/smarttoilet/app/domain/repository/CleaningLogRepository;", "alertRepository", "Lcom/smarttoilet/app/domain/repository/AlertRepository;", "(Lcom/smarttoilet/app/domain/repository/ReportRepository;Lcom/smarttoilet/app/domain/repository/CleaningLogRepository;Lcom/smarttoilet/app/domain/repository/AlertRepository;)V", "invoke", "Lcom/smarttoilet/app/domain/model/Result;", "Lcom/smarttoilet/app/domain/model/Report;", "type", "Lcom/smarttoilet/app/domain/model/ReportType;", "zone", "", "periodStart", "", "periodEnd", "generatedBy", "(Lcom/smarttoilet/app/domain/model/ReportType;Ljava/lang/String;JJLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class GenerateReportUseCase {
    @org.jetbrains.annotations.NotNull()
    private final com.smarttoilet.app.domain.repository.ReportRepository reportRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.smarttoilet.app.domain.repository.CleaningLogRepository cleaningLogRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.smarttoilet.app.domain.repository.AlertRepository alertRepository = null;
    
    @javax.inject.Inject()
    public GenerateReportUseCase(@org.jetbrains.annotations.NotNull()
    com.smarttoilet.app.domain.repository.ReportRepository reportRepository, @org.jetbrains.annotations.NotNull()
    com.smarttoilet.app.domain.repository.CleaningLogRepository cleaningLogRepository, @org.jetbrains.annotations.NotNull()
    com.smarttoilet.app.domain.repository.AlertRepository alertRepository) {
        super();
    }
    
    /**
     * Generate a report for the given period and optional zone filter.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object invoke(@org.jetbrains.annotations.NotNull()
    com.smarttoilet.app.domain.model.ReportType type, @org.jetbrains.annotations.Nullable()
    java.lang.String zone, long periodStart, long periodEnd, @org.jetbrains.annotations.NotNull()
    java.lang.String generatedBy, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.smarttoilet.app.domain.model.Result<com.smarttoilet.app.domain.model.Report>> $completion) {
        return null;
    }
}