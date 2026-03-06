package com.smarttoilet.app.domain.usecase.report

import android.content.Context
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.pdf.PdfDocument
import android.os.Environment
import com.smarttoilet.app.domain.model.Report
import dagger.hilt.android.qualifiers.ApplicationContext
import java.io.File
import java.io.FileOutputStream
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import javax.inject.Inject

/**
 * Use case for exporting reports to PDF format.
 * Uses Android's built-in PdfDocument API (no external library needed).
 * Generates a formatted report with headers, metrics summary, and per-toilet breakdown.
 */
class ExportPdfUseCase @Inject constructor(
    @ApplicationContext private val context: Context
) {
    companion object {
        private const val PAGE_WIDTH = 595  // A4 width in points
        private const val PAGE_HEIGHT = 842 // A4 height in points
        private const val MARGIN = 40f
        private const val HEADER_SIZE = 20f
        private const val SUBHEADER_SIZE = 14f
        private const val BODY_SIZE = 11f
        private const val LINE_HEIGHT = 18f
    }

    /**
     * Export report to PDF file and return the file path.
     */
    operator fun invoke(report: Report): com.smarttoilet.app.domain.model.Result<String> {
        return try {
            val pdfDocument = PdfDocument()
            val dateFormat = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())

            // -- Page 1: Summary --
            val pageInfo = PdfDocument.PageInfo.Builder(PAGE_WIDTH, PAGE_HEIGHT, 1).create()
            val page = pdfDocument.startPage(pageInfo)
            val canvas = page.canvas

            var yPos = MARGIN + HEADER_SIZE
            val headerPaint = createPaint(HEADER_SIZE, Paint.Style.FILL, true)
            val subPaint = createPaint(SUBHEADER_SIZE, Paint.Style.FILL, true)
            val bodyPaint = createPaint(BODY_SIZE, Paint.Style.FILL, false)

            // Title
            canvas.drawText("Smart Toilet Management Report", MARGIN, yPos, headerPaint)
            yPos += LINE_HEIGHT * 1.5f

            // Report metadata
            canvas.drawText("Type: ${report.type.name}", MARGIN, yPos, bodyPaint)
            yPos += LINE_HEIGHT
            canvas.drawText("Period: ${dateFormat.format(Date(report.periodStart))} - ${dateFormat.format(Date(report.periodEnd))}", MARGIN, yPos, bodyPaint)
            yPos += LINE_HEIGHT
            canvas.drawText("Zone: ${report.zone ?: "All Zones"}", MARGIN, yPos, bodyPaint)
            yPos += LINE_HEIGHT * 2

            // Summary Metrics
            canvas.drawText("Summary Metrics", MARGIN, yPos, subPaint)
            yPos += LINE_HEIGHT * 1.5f

            val metrics = report.metrics
            val metricLines = listOf(
                "Total Cleanings: ${metrics.totalCleanings}",
                "Average Hygiene Score: ${"%.1f".format(metrics.avgHygieneScore)}",
                "Alerts Raised: ${metrics.alertsRaised}",
                "Alerts Resolved: ${metrics.alertsResolved}",
                "Avg Response Time: ${"%.1f".format(metrics.avgResponseTimeMinutes)} minutes",
                "Compliance Rate: ${"%.1f".format(metrics.complianceRate)}%"
            )

            metricLines.forEach { line ->
                canvas.drawText(line, MARGIN + 20f, yPos, bodyPaint)
                yPos += LINE_HEIGHT
            }

            yPos += LINE_HEIGHT

            // Toilet Breakdown Header
            if (report.toiletBreakdown.isNotEmpty()) {
                canvas.drawText("Per-Toilet Breakdown", MARGIN, yPos, subPaint)
                yPos += LINE_HEIGHT * 1.5f

                // Table header
                drawTableRow(canvas, yPos, bodyPaint, true,
                    "Toilet", "Cleanings", "Avg Score", "Alerts", "Usage")
                yPos += LINE_HEIGHT

                // Table rows
                report.toiletBreakdown.forEach { tm ->
                    if (yPos > PAGE_HEIGHT - MARGIN * 2) return@forEach // avoid overflow
                    drawTableRow(canvas, yPos, bodyPaint, false,
                        tm.toiletName, tm.cleaningCount.toString(),
                        "%.1f".format(tm.avgHygieneScore),
                        tm.alertCount.toString(), tm.totalUsage.toString())
                    yPos += LINE_HEIGHT
                }
            }

            pdfDocument.finishPage(page)

            // Save to Downloads directory
            val fileName = "SmartToilet_Report_${System.currentTimeMillis()}.pdf"
            val downloadsDir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
            if (!downloadsDir.exists()) downloadsDir.mkdirs()
            val file = File(downloadsDir, fileName)

            FileOutputStream(file).use { fos ->
                pdfDocument.writeTo(fos)
            }
            pdfDocument.close()

            com.smarttoilet.app.domain.model.Result.Success(file.absolutePath)
        } catch (e: Exception) {
            com.smarttoilet.app.domain.model.Result.Error("Failed to export PDF: ${e.message}", e)
        }
    }

    private fun createPaint(textSize: Float, style: Paint.Style, bold: Boolean): Paint {
        return Paint().apply {
            this.textSize = textSize
            this.style = style
            this.isAntiAlias = true
            if (bold) this.isFakeBoldText = true
            this.color = android.graphics.Color.BLACK
        }
    }

    private fun drawTableRow(
        canvas: Canvas, y: Float, paint: Paint, isHeader: Boolean,
        col1: String, col2: String, col3: String, col4: String, col5: String
    ) {
        val cols = floatArrayOf(MARGIN, MARGIN + 160f, MARGIN + 260f, MARGIN + 360f, MARGIN + 440f)
        val p = if (isHeader) Paint(paint).apply { isFakeBoldText = true } else paint
        canvas.drawText(col1, cols[0], y, p)
        canvas.drawText(col2, cols[1], y, p)
        canvas.drawText(col3, cols[2], y, p)
        canvas.drawText(col4, cols[3], y, p)
        canvas.drawText(col5, cols[4], y, p)
    }
}
