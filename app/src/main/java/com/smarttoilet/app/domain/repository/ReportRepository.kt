package com.smarttoilet.app.domain.repository

import com.smarttoilet.app.domain.model.Report
import com.smarttoilet.app.domain.model.Result

/**
 * Repository interface for report generation and retrieval.
 * Handles aggregation logic for admin-level analytics.
 */
interface ReportRepository {

    /**
     * Generate a report for the given parameters.
     * Aggregates data from toilets, cleaning logs, and alerts collections.
     */
    suspend fun generateReport(
        type: String,
        zone: String?,
        periodStart: Long,
        periodEnd: Long,
        generatedBy: String
    ): Result<Report>

    /**
     * Get previously generated reports.
     */
    suspend fun getReports(limit: Int = 20): Result<List<Report>>

    /**
     * Get a specific report by ID.
     */
    suspend fun getReportById(reportId: String): Result<Report>
}
