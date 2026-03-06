package com.smarttoilet.app.domain.usecase.report

import android.content.Context
import android.os.Environment
import com.smarttoilet.app.domain.model.Report
import com.smarttoilet.app.domain.model.Result
import dagger.hilt.android.qualifiers.ApplicationContext
import java.io.File
import java.io.FileWriter
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import javax.inject.Inject

/**
 * Use case for exporting reports to CSV format.
 * Uses manual StringBuilder for simple CSV generation (no external library needed).
 */
class ExportCsvUseCase @Inject constructor(
    @ApplicationContext private val context: Context
) {
    /**
     * Export report to CSV file and return the file path.
     */
    operator fun invoke(report: Report): Result<String> {
        return try {
            val dateFormat = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
            val sb = StringBuilder()

            // Header information
            sb.appendLine("Smart Toilet Management Report")
            sb.appendLine("Type,${report.type.name}")
            sb.appendLine("Period Start,${dateFormat.format(Date(report.periodStart))}")
            sb.appendLine("Period End,${dateFormat.format(Date(report.periodEnd))}")
            sb.appendLine("Zone,${report.zone ?: "All Zones"}")
            sb.appendLine()

            // Summary metrics
            sb.appendLine("Summary Metrics")
            sb.appendLine("Metric,Value")
            sb.appendLine("Total Cleanings,${report.metrics.totalCleanings}")
            sb.appendLine("Average Hygiene Score,${"%.1f".format(report.metrics.avgHygieneScore)}")
            sb.appendLine("Alerts Raised,${report.metrics.alertsRaised}")
            sb.appendLine("Alerts Resolved,${report.metrics.alertsResolved}")
            sb.appendLine("Avg Response Time (min),${"%.1f".format(report.metrics.avgResponseTimeMinutes)}")
            sb.appendLine("Compliance Rate (%),${"%.1f".format(report.metrics.complianceRate)}")
            sb.appendLine()

            // Per-toilet breakdown
            if (report.toiletBreakdown.isNotEmpty()) {
                sb.appendLine("Per-Toilet Breakdown")
                sb.appendLine("Toilet ID,Toilet Name,Cleanings,Avg Score,Alerts,Avg Response Time,Total Usage")
                report.toiletBreakdown.forEach { tm ->
                    sb.appendLine("${tm.toiletId},${escapeCsv(tm.toiletName)},${tm.cleaningCount},${"%.1f".format(tm.avgHygieneScore)},${tm.alertCount},${"%.1f".format(tm.avgResponseTimeMinutes)},${tm.totalUsage}")
                }
            }

            // Save to Downloads directory
            val fileName = "SmartToilet_Report_${System.currentTimeMillis()}.csv"
            val downloadsDir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
            if (!downloadsDir.exists()) downloadsDir.mkdirs()
            val file = File(downloadsDir, fileName)

            FileWriter(file).use { writer ->
                writer.write(sb.toString())
            }

            Result.Success(file.absolutePath)
        } catch (e: Exception) {
            Result.Error("Failed to export CSV: ${e.message}", e)
        }
    }

    /**
     * Escape CSV values that contain commas, quotes, or newlines.
     */
    private fun escapeCsv(value: String): String {
        return if (value.contains(",") || value.contains("\"") || value.contains("\n")) {
            "\"${value.replace("\"", "\"\"")}\""
        } else {
            value
        }
    }
}
