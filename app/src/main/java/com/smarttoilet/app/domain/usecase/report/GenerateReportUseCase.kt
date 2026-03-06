package com.smarttoilet.app.domain.usecase.report

import com.smarttoilet.app.domain.model.*
import com.smarttoilet.app.domain.repository.AlertRepository
import com.smarttoilet.app.domain.repository.CleaningLogRepository
import com.smarttoilet.app.domain.repository.ReportRepository
import com.smarttoilet.app.domain.repository.ToiletRepository
import javax.inject.Inject

/**
 * Use case for generating analytical reports.
 * Aggregates data from toilets, cleaning logs, and alerts
 * to produce comprehensive metrics for admin dashboard.
 */
class GenerateReportUseCase @Inject constructor(
    private val reportRepository: ReportRepository,
    private val cleaningLogRepository: CleaningLogRepository,
    private val alertRepository: AlertRepository
) {
    /**
     * Generate a report for the given period and optional zone filter.
     */
    suspend operator fun invoke(
        type: ReportType,
        zone: String?,
        periodStart: Long,
        periodEnd: Long,
        generatedBy: String
    ): Result<Report> {
        return reportRepository.generateReport(
            type = type.name,
            zone = zone,
            periodStart = periodStart,
            periodEnd = periodEnd,
            generatedBy = generatedBy
        )
    }
}
