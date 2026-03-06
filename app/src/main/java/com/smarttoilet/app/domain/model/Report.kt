package com.smarttoilet.app.domain.model

/**
 * Domain model representing a generated report (daily/weekly/monthly).
 * Contains aggregated metrics computed over a specified time period.
 * Used by Admin dashboard for performance analysis and export.
 */
data class Report(
    val reportId: String = "",
    val type: ReportType = ReportType.DAILY,
    val zone: String? = null,            // null = all zones
    val generatedBy: String = "",
    val periodStart: Long = 0L,
    val periodEnd: Long = 0L,
    val metrics: ReportMetrics = ReportMetrics(),
    val toiletBreakdown: List<ToiletMetrics> = emptyList(),
    val createdAt: Long = 0L,
    val status: ReportStatus = ReportStatus.READY
)

enum class ReportType {
    DAILY, WEEKLY, MONTHLY, CUSTOM
}

enum class ReportStatus {
    GENERATING, READY, FAILED
}

/**
 * Aggregated metrics for a report period.
 */
data class ReportMetrics(
    val totalCleanings: Int = 0,
    val avgHygieneScore: Double = 0.0,
    val alertsRaised: Int = 0,
    val alertsResolved: Int = 0,
    val avgResponseTimeMinutes: Double = 0.0,
    val complianceRate: Double = 0.0      // percentage (0–100)
)

/**
 * Per-toilet breakdown metrics within a report.
 */
data class ToiletMetrics(
    val toiletId: String = "",
    val toiletName: String = "",
    val cleaningCount: Int = 0,
    val avgHygieneScore: Double = 0.0,
    val alertCount: Int = 0,
    val avgResponseTimeMinutes: Double = 0.0,
    val totalUsage: Int = 0
)
