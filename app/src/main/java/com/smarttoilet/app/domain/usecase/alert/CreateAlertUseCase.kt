package com.smarttoilet.app.domain.usecase.alert

import com.smarttoilet.app.domain.model.*
import com.smarttoilet.app.domain.repository.AlertRepository
import com.smarttoilet.app.domain.usecase.hygiene.CalculateHygieneScoreUseCase
import javax.inject.Inject

/**
 * Use case for creating an alert when sensor thresholds are exceeded.
 * Determines alert type, severity, and description based on sensor readings.
 */
class CreateAlertUseCase @Inject constructor(
    private val alertRepository: AlertRepository,
    private val hygieneScoreUseCase: CalculateHygieneScoreUseCase
) {
    suspend operator fun invoke(toilet: Toilet): Result<String> {
        // Verify that an alert should actually be triggered
        if (!hygieneScoreUseCase.shouldTriggerAlert(
                toilet.usageCountToday,
                toilet.odorPpm,
                toilet.humidity,
                toilet.currentHygieneScore
            )
        ) {
            return Result.Error("No alert threshold exceeded")
        }

        // Determine the most critical alert type
        val alertType = determineAlertType(toilet)
        val severity = determineSeverity(toilet.currentHygieneScore)
        val description = hygieneScoreUseCase.getAlertReason(
            toilet.usageCountToday,
            toilet.odorPpm,
            toilet.humidity,
            toilet.currentHygieneScore
        )

        val alert = Alert(
            toiletId = toilet.toiletId,
            toiletName = toilet.name,
            type = alertType,
            severity = severity,
            description = description,
            reportedBy = "system",
            status = AlertStatus.OPEN,
            assignedTo = toilet.assignedStaff.firstOrNull() ?: "",
            zone = toilet.zone,
            createdAt = System.currentTimeMillis(),
            updatedAt = System.currentTimeMillis()
        )

        return alertRepository.createAlert(alert)
    }

    /**
     * Determine alert type based on which threshold was exceeded most critically.
     */
    private fun determineAlertType(toilet: Toilet): AlertType {
        return when {
            toilet.odorPpm > CalculateHygieneScoreUseCase.ALERT_ODOR_THRESHOLD -> AlertType.ODOR_HIGH
            toilet.usageCountToday > CalculateHygieneScoreUseCase.ALERT_USAGE_THRESHOLD -> AlertType.USAGE_HIGH
            toilet.humidity > CalculateHygieneScoreUseCase.ALERT_HUMIDITY_THRESHOLD -> AlertType.HUMIDITY_HIGH
            toilet.currentHygieneScore < CalculateHygieneScoreUseCase.ALERT_HYGIENE_THRESHOLD -> AlertType.HYGIENE_LOW
            else -> AlertType.MAINTENANCE
        }
    }

    /**
     * Determine severity based on how low the hygiene score is.
     */
    private fun determineSeverity(hygieneScore: Int): AlertSeverity {
        return when {
            hygieneScore < 20 -> AlertSeverity.CRITICAL
            hygieneScore < 40 -> AlertSeverity.HIGH
            hygieneScore < 60 -> AlertSeverity.MEDIUM
            else -> AlertSeverity.LOW
        }
    }
}
