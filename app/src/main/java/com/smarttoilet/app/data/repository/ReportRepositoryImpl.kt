package com.smarttoilet.app.data.repository

import com.google.firebase.Timestamp
import com.google.firebase.firestore.FirebaseFirestore
import com.smarttoilet.app.domain.model.*
import com.smarttoilet.app.domain.repository.AlertRepository
import com.smarttoilet.app.domain.repository.CleaningLogRepository
import com.smarttoilet.app.domain.repository.ReportRepository
import com.smarttoilet.app.util.Constants
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Implementation of ReportRepository.
 * Aggregates data from cleaning logs, alerts, and toilets to generate reports.
 */
@Singleton
class ReportRepositoryImpl @Inject constructor(
    private val firestore: FirebaseFirestore,
    private val cleaningLogRepository: CleaningLogRepository,
    private val alertRepository: AlertRepository
) : ReportRepository {

    override suspend fun generateReport(
        type: String,
        zone: String?,
        periodStart: Long,
        periodEnd: Long,
        generatedBy: String
    ): Result<Report> {
        return try {
            // Fetch cleaning logs for the period
            val logsResult = cleaningLogRepository.getCleaningLogs(periodStart, periodEnd, zone)
            val logs = (logsResult as? Result.Success)?.data ?: emptyList()

            // Fetch alerts for the period
            val alertsResult = alertRepository.getAllAlerts(periodStart, periodEnd)
            val alerts = (alertsResult as? Result.Success)?.data ?: emptyList()

            // Calculate aggregate metrics
            val totalCleanings = logs.size
            val avgHygieneScore = if (logs.isNotEmpty()) {
                logs.map { it.hygieneScoreAfter }.average()
            } else 0.0

            val alertsRaised = alerts.size
            val alertsResolved = alerts.count { it.status == AlertStatus.RESOLVED }

            // Calculate average response time for resolved alerts
            val avgResponseTime = alerts
                .filter { it.resolvedAt > 0 && it.createdAt > 0 }
                .map { (it.resolvedAt - it.createdAt) / 60000.0 } // convert to minutes
                .let { times ->
                    if (times.isNotEmpty()) times.average() else 0.0
                }

            val complianceRate = if (alertsRaised > 0) {
                (alertsResolved.toDouble() / alertsRaised) * 100
            } else 100.0

            // Per-toilet breakdown
            val toiletGroups = logs.groupBy { it.toiletId }
            val toiletBreakdown = toiletGroups.map { (toiletId, toiletLogs) ->
                val toiletAlerts = alerts.filter { it.toiletId == toiletId }
                ToiletMetrics(
                    toiletId = toiletId,
                    toiletName = toiletLogs.firstOrNull()?.toiletName ?: toiletId,
                    cleaningCount = toiletLogs.size,
                    avgHygieneScore = toiletLogs.map { it.hygieneScoreAfter }.average(),
                    alertCount = toiletAlerts.size,
                    avgResponseTimeMinutes = toiletAlerts
                        .filter { it.resolvedAt > 0 }
                        .map { (it.resolvedAt - it.createdAt) / 60000.0 }
                        .let { if (it.isNotEmpty()) it.average() else 0.0 },
                    totalUsage = 0 // Would need sensor data aggregation
                )
            }

            val report = Report(
                type = try { ReportType.valueOf(type) } catch (e: Exception) { ReportType.CUSTOM },
                zone = zone,
                generatedBy = generatedBy,
                periodStart = periodStart,
                periodEnd = periodEnd,
                metrics = ReportMetrics(
                    totalCleanings = totalCleanings,
                    avgHygieneScore = avgHygieneScore,
                    alertsRaised = alertsRaised,
                    alertsResolved = alertsResolved,
                    avgResponseTimeMinutes = avgResponseTime,
                    complianceRate = complianceRate
                ),
                toiletBreakdown = toiletBreakdown,
                createdAt = System.currentTimeMillis(),
                status = ReportStatus.READY
            )

            // Save report to Firestore
            val docRef = firestore.collection(Constants.COLLECTION_REPORTS)
                .add(mapOf(
                    "type" to report.type.name,
                    "zone" to report.zone,
                    "generatedBy" to report.generatedBy,
                    "periodStart" to Timestamp(java.util.Date(report.periodStart)),
                    "periodEnd" to Timestamp(java.util.Date(report.periodEnd)),
                    "totalCleanings" to report.metrics.totalCleanings,
                    "avgHygieneScore" to report.metrics.avgHygieneScore,
                    "alertsRaised" to report.metrics.alertsRaised,
                    "alertsResolved" to report.metrics.alertsResolved,
                    "avgResponseTime" to report.metrics.avgResponseTimeMinutes,
                    "complianceRate" to report.metrics.complianceRate,
                    "createdAt" to Timestamp.now(),
                    "status" to "READY"
                )).await()

            Result.Success(report.copy(reportId = docRef.id))
        } catch (e: Exception) {
            Result.Error("Failed to generate report: ${e.message}", e)
        }
    }

    override suspend fun getReports(limit: Int): Result<List<Report>> {
        return try {
            val docs = firestore.collection(Constants.COLLECTION_REPORTS)
                .orderBy(Constants.FIELD_CREATED_AT, com.google.firebase.firestore.Query.Direction.DESCENDING)
                .limit(limit.toLong())
                .get()
                .await()

            val reports = docs.documents.map { doc ->
                Report(
                    reportId = doc.id,
                    type = try { ReportType.valueOf(doc.getString("type") ?: "CUSTOM") } catch (e: Exception) { ReportType.CUSTOM },
                    zone = doc.getString("zone"),
                    generatedBy = doc.getString("generatedBy") ?: "",
                    periodStart = doc.getTimestamp("periodStart")?.toDate()?.time ?: 0L,
                    periodEnd = doc.getTimestamp("periodEnd")?.toDate()?.time ?: 0L,
                    metrics = ReportMetrics(
                        totalCleanings = doc.getLong("totalCleanings")?.toInt() ?: 0,
                        avgHygieneScore = doc.getDouble("avgHygieneScore") ?: 0.0,
                        alertsRaised = doc.getLong("alertsRaised")?.toInt() ?: 0,
                        alertsResolved = doc.getLong("alertsResolved")?.toInt() ?: 0,
                        avgResponseTimeMinutes = doc.getDouble("avgResponseTime") ?: 0.0,
                        complianceRate = doc.getDouble("complianceRate") ?: 0.0
                    ),
                    createdAt = doc.getTimestamp("createdAt")?.toDate()?.time ?: 0L,
                    status = try { ReportStatus.valueOf(doc.getString("status") ?: "READY") } catch (e: Exception) { ReportStatus.READY }
                )
            }

            Result.Success(reports)
        } catch (e: Exception) {
            Result.Error("Failed to get reports: ${e.message}", e)
        }
    }

    override suspend fun getReportById(reportId: String): Result<Report> {
        return try {
            val doc = firestore.collection(Constants.COLLECTION_REPORTS)
                .document(reportId)
                .get()
                .await()

            if (!doc.exists()) return Result.Error("Report not found")

            val report = Report(
                reportId = doc.id,
                type = try { ReportType.valueOf(doc.getString("type") ?: "CUSTOM") } catch (e: Exception) { ReportType.CUSTOM },
                zone = doc.getString("zone"),
                generatedBy = doc.getString("generatedBy") ?: "",
                periodStart = doc.getTimestamp("periodStart")?.toDate()?.time ?: 0L,
                periodEnd = doc.getTimestamp("periodEnd")?.toDate()?.time ?: 0L,
                metrics = ReportMetrics(
                    totalCleanings = doc.getLong("totalCleanings")?.toInt() ?: 0,
                    avgHygieneScore = doc.getDouble("avgHygieneScore") ?: 0.0,
                    alertsRaised = doc.getLong("alertsRaised")?.toInt() ?: 0,
                    alertsResolved = doc.getLong("alertsResolved")?.toInt() ?: 0,
                    avgResponseTimeMinutes = doc.getDouble("avgResponseTime") ?: 0.0,
                    complianceRate = doc.getDouble("complianceRate") ?: 0.0
                ),
                createdAt = doc.getTimestamp("createdAt")?.toDate()?.time ?: 0L,
                status = try { ReportStatus.valueOf(doc.getString("status") ?: "READY") } catch (e: Exception) { ReportStatus.READY }
            )

            Result.Success(report)
        } catch (e: Exception) {
            Result.Error("Failed to get report: ${e.message}", e)
        }
    }
}
