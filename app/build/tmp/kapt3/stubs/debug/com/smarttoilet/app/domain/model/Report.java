package com.smarttoilet.app.domain.model;

/**
 * Domain model representing a generated report (daily/weekly/monthly).
 * Contains aggregated metrics computed over a specified time period.
 * Used by Admin dashboard for performance analysis and export.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bq\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\t\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u00a2\u0006\u0002\u0010\u0013J\t\u0010$\u001a\u00020\u0003H\u00c6\u0003J\t\u0010%\u001a\u00020\u0012H\u00c6\u0003J\t\u0010&\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010\'\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010(\u001a\u00020\u0003H\u00c6\u0003J\t\u0010)\u001a\u00020\tH\u00c6\u0003J\t\u0010*\u001a\u00020\tH\u00c6\u0003J\t\u0010+\u001a\u00020\fH\u00c6\u0003J\u000f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u00c6\u0003J\t\u0010-\u001a\u00020\tH\u00c6\u0003Ju\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\t2\b\b\u0002\u0010\u0011\u001a\u00020\u0012H\u00c6\u0001J\u0013\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u00102\u001a\u000203H\u00d6\u0001J\t\u00104\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0010\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\n\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017R\u0011\u0010\u0011\u001a\u00020\u0012\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0017\u00a8\u00065"}, d2 = {"Lcom/smarttoilet/app/domain/model/Report;", "", "reportId", "", "type", "Lcom/smarttoilet/app/domain/model/ReportType;", "zone", "generatedBy", "periodStart", "", "periodEnd", "metrics", "Lcom/smarttoilet/app/domain/model/ReportMetrics;", "toiletBreakdown", "", "Lcom/smarttoilet/app/domain/model/ToiletMetrics;", "createdAt", "status", "Lcom/smarttoilet/app/domain/model/ReportStatus;", "(Ljava/lang/String;Lcom/smarttoilet/app/domain/model/ReportType;Ljava/lang/String;Ljava/lang/String;JJLcom/smarttoilet/app/domain/model/ReportMetrics;Ljava/util/List;JLcom/smarttoilet/app/domain/model/ReportStatus;)V", "getCreatedAt", "()J", "getGeneratedBy", "()Ljava/lang/String;", "getMetrics", "()Lcom/smarttoilet/app/domain/model/ReportMetrics;", "getPeriodEnd", "getPeriodStart", "getReportId", "getStatus", "()Lcom/smarttoilet/app/domain/model/ReportStatus;", "getToiletBreakdown", "()Ljava/util/List;", "getType", "()Lcom/smarttoilet/app/domain/model/ReportType;", "getZone", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"})
public final class Report {
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String reportId = null;
    @org.jetbrains.annotations.NotNull()
    private final com.smarttoilet.app.domain.model.ReportType type = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String zone = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String generatedBy = null;
    private final long periodStart = 0L;
    private final long periodEnd = 0L;
    @org.jetbrains.annotations.NotNull()
    private final com.smarttoilet.app.domain.model.ReportMetrics metrics = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.smarttoilet.app.domain.model.ToiletMetrics> toiletBreakdown = null;
    private final long createdAt = 0L;
    @org.jetbrains.annotations.NotNull()
    private final com.smarttoilet.app.domain.model.ReportStatus status = null;
    
    public Report(@org.jetbrains.annotations.NotNull()
    java.lang.String reportId, @org.jetbrains.annotations.NotNull()
    com.smarttoilet.app.domain.model.ReportType type, @org.jetbrains.annotations.Nullable()
    java.lang.String zone, @org.jetbrains.annotations.NotNull()
    java.lang.String generatedBy, long periodStart, long periodEnd, @org.jetbrains.annotations.NotNull()
    com.smarttoilet.app.domain.model.ReportMetrics metrics, @org.jetbrains.annotations.NotNull()
    java.util.List<com.smarttoilet.app.domain.model.ToiletMetrics> toiletBreakdown, long createdAt, @org.jetbrains.annotations.NotNull()
    com.smarttoilet.app.domain.model.ReportStatus status) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getReportId() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.smarttoilet.app.domain.model.ReportType getType() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getZone() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getGeneratedBy() {
        return null;
    }
    
    public final long getPeriodStart() {
        return 0L;
    }
    
    public final long getPeriodEnd() {
        return 0L;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.smarttoilet.app.domain.model.ReportMetrics getMetrics() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.smarttoilet.app.domain.model.ToiletMetrics> getToiletBreakdown() {
        return null;
    }
    
    public final long getCreatedAt() {
        return 0L;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.smarttoilet.app.domain.model.ReportStatus getStatus() {
        return null;
    }
    
    public Report() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component1() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.smarttoilet.app.domain.model.ReportStatus component10() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.smarttoilet.app.domain.model.ReportType component2() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component3() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component4() {
        return null;
    }
    
    public final long component5() {
        return 0L;
    }
    
    public final long component6() {
        return 0L;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.smarttoilet.app.domain.model.ReportMetrics component7() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.smarttoilet.app.domain.model.ToiletMetrics> component8() {
        return null;
    }
    
    public final long component9() {
        return 0L;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.smarttoilet.app.domain.model.Report copy(@org.jetbrains.annotations.NotNull()
    java.lang.String reportId, @org.jetbrains.annotations.NotNull()
    com.smarttoilet.app.domain.model.ReportType type, @org.jetbrains.annotations.Nullable()
    java.lang.String zone, @org.jetbrains.annotations.NotNull()
    java.lang.String generatedBy, long periodStart, long periodEnd, @org.jetbrains.annotations.NotNull()
    com.smarttoilet.app.domain.model.ReportMetrics metrics, @org.jetbrains.annotations.NotNull()
    java.util.List<com.smarttoilet.app.domain.model.ToiletMetrics> toiletBreakdown, long createdAt, @org.jetbrains.annotations.NotNull()
    com.smarttoilet.app.domain.model.ReportStatus status) {
        return null;
    }
    
    @java.lang.Override()
    public boolean equals(@org.jetbrains.annotations.Nullable()
    java.lang.Object other) {
        return false;
    }
    
    @java.lang.Override()
    public int hashCode() {
        return 0;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.lang.String toString() {
        return null;
    }
}