package com.smarttoilet.app.domain.model;

/**
 * Per-toilet breakdown metrics within a report.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\bH\u00c6\u0003J\t\u0010\u001b\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\u001c\u001a\u00020\bH\u00c6\u0003J\t\u0010\u001d\u001a\u00020\u0006H\u00c6\u0003JO\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\u0006H\u00c6\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\"\u001a\u00020\u0006H\u00d6\u0001J\t\u0010#\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\t\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\n\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000e\u00a8\u0006$"}, d2 = {"Lcom/smarttoilet/app/domain/model/ToiletMetrics;", "", "toiletId", "", "toiletName", "cleaningCount", "", "avgHygieneScore", "", "alertCount", "avgResponseTimeMinutes", "totalUsage", "(Ljava/lang/String;Ljava/lang/String;IDIDI)V", "getAlertCount", "()I", "getAvgHygieneScore", "()D", "getAvgResponseTimeMinutes", "getCleaningCount", "getToiletId", "()Ljava/lang/String;", "getToiletName", "getTotalUsage", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "app_debug"})
public final class ToiletMetrics {
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String toiletId = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String toiletName = null;
    private final int cleaningCount = 0;
    private final double avgHygieneScore = 0.0;
    private final int alertCount = 0;
    private final double avgResponseTimeMinutes = 0.0;
    private final int totalUsage = 0;
    
    public ToiletMetrics(@org.jetbrains.annotations.NotNull()
    java.lang.String toiletId, @org.jetbrains.annotations.NotNull()
    java.lang.String toiletName, int cleaningCount, double avgHygieneScore, int alertCount, double avgResponseTimeMinutes, int totalUsage) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getToiletId() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getToiletName() {
        return null;
    }
    
    public final int getCleaningCount() {
        return 0;
    }
    
    public final double getAvgHygieneScore() {
        return 0.0;
    }
    
    public final int getAlertCount() {
        return 0;
    }
    
    public final double getAvgResponseTimeMinutes() {
        return 0.0;
    }
    
    public final int getTotalUsage() {
        return 0;
    }
    
    public ToiletMetrics() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component1() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component2() {
        return null;
    }
    
    public final int component3() {
        return 0;
    }
    
    public final double component4() {
        return 0.0;
    }
    
    public final int component5() {
        return 0;
    }
    
    public final double component6() {
        return 0.0;
    }
    
    public final int component7() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.smarttoilet.app.domain.model.ToiletMetrics copy(@org.jetbrains.annotations.NotNull()
    java.lang.String toiletId, @org.jetbrains.annotations.NotNull()
    java.lang.String toiletName, int cleaningCount, double avgHygieneScore, int alertCount, double avgResponseTimeMinutes, int totalUsage) {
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