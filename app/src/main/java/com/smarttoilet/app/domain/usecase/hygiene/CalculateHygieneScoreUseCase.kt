package com.smarttoilet.app.domain.usecase.hygiene

import com.smarttoilet.app.domain.model.Toilet
import com.smarttoilet.app.domain.model.ToiletStatus
import javax.inject.Inject
import kotlin.math.max
import kotlin.math.min
import kotlin.math.roundToInt

/**
 * Use case for calculating the hygiene score of a toilet based on sensor data.
 *
 * Formula:
 *   HygieneScore = 100 - (UsageWeight × UsageFactor) - (OdorWeight × OdorFactor) - (HumidityWeight × HumidityFactor)
 *
 * Where each factor is normalized to 0–100 range:
 *   - UsageFactor = min(usageCount / MAX_USAGE, 1.0) × 100
 *   - OdorFactor  = min(odorPpm / MAX_ODOR_PPM, 1.0) × 100
 *   - HumidityFactor = max(0, (humidity - NORMAL_HUMIDITY) / HUMIDITY_RANGE) × 100
 *
 * Weights: Usage=0.35, Odor=0.40, Humidity=0.25 (sum = 1.0)
 */
class CalculateHygieneScoreUseCase @Inject constructor() {

    companion object {
        // Weight factors (must sum to 1.0)
        private const val USAGE_WEIGHT = 0.35
        private const val ODOR_WEIGHT = 0.40
        private const val HUMIDITY_WEIGHT = 0.25

        // Maximum thresholds for normalization
        private const val MAX_USAGE = 50.0           // Max daily usage before score hits 0
        private const val MAX_ODOR_PPM = 100.0        // Max odor PPM before score hits 0
        private const val NORMAL_HUMIDITY = 60.0       // Humidity above this contributes negatively
        private const val HUMIDITY_RANGE = 40.0        // Range from normal to max (60-100%)

        // Alert thresholds
        const val ALERT_ODOR_THRESHOLD = 50.0          // PPM - trigger alert above this
        const val ALERT_USAGE_THRESHOLD = 30            // Uses - trigger alert above this
        const val ALERT_HYGIENE_THRESHOLD = 60           // Score - trigger alert below this
        const val ALERT_HUMIDITY_THRESHOLD = 80.0        // % - trigger alert above this

        // Status thresholds
        private const val GREEN_THRESHOLD = 80
        private const val YELLOW_THRESHOLD = 60
    }

    /**
     * Calculate hygiene score from raw sensor values.
     * Returns a score clamped between 0 and 100.
     */
    operator fun invoke(usageCount: Int, odorPpm: Double, humidity: Double): Int {
        // Normalize each factor to 0–100 range
        val usageFactor = min(usageCount / MAX_USAGE, 1.0) * 100.0
        val odorFactor = min(odorPpm / MAX_ODOR_PPM, 1.0) * 100.0
        val humidityFactor = max(0.0, (humidity - NORMAL_HUMIDITY) / HUMIDITY_RANGE) * 100.0

        // Calculate weighted score (starts at 100, penalized by factors)
        val score = 100.0 -
                (USAGE_WEIGHT * usageFactor) -
                (ODOR_WEIGHT * odorFactor) -
                (HUMIDITY_WEIGHT * humidityFactor)

        // Clamp between 0 and 100
        return score.roundToInt().coerceIn(0, 100)
    }

    /**
     * Determine the toilet status based on hygiene score.
     */
    fun getStatus(hygieneScore: Int): ToiletStatus {
        return when {
            hygieneScore >= GREEN_THRESHOLD -> ToiletStatus.GREEN
            hygieneScore >= YELLOW_THRESHOLD -> ToiletStatus.YELLOW
            else -> ToiletStatus.RED
        }
    }

    /**
     * Check if any alert thresholds are exceeded.
     * Returns true if an alert should be triggered.
     */
    fun shouldTriggerAlert(
        usageCount: Int,
        odorPpm: Double,
        humidity: Double,
        hygieneScore: Int
    ): Boolean {
        return odorPpm > ALERT_ODOR_THRESHOLD ||
                usageCount > ALERT_USAGE_THRESHOLD ||
                hygieneScore < ALERT_HYGIENE_THRESHOLD ||
                humidity > ALERT_HUMIDITY_THRESHOLD
    }

    /**
     * Get a human-readable description of why the alert was triggered.
     */
    fun getAlertReason(
        usageCount: Int,
        odorPpm: Double,
        humidity: Double,
        hygieneScore: Int
    ): String {
        val reasons = mutableListOf<String>()
        if (odorPpm > ALERT_ODOR_THRESHOLD) reasons.add("High odor level (${odorPpm.roundToInt()} PPM)")
        if (usageCount > ALERT_USAGE_THRESHOLD) reasons.add("High usage count ($usageCount)")
        if (hygieneScore < ALERT_HYGIENE_THRESHOLD) reasons.add("Low hygiene score ($hygieneScore)")
        if (humidity > ALERT_HUMIDITY_THRESHOLD) reasons.add("High humidity (${humidity.roundToInt()}%)")
        return reasons.joinToString("; ")
    }
}
