package com.smarttoilet.app.data.simulator

import com.smarttoilet.app.domain.model.Result
import com.smarttoilet.app.domain.model.Toilet
import com.smarttoilet.app.domain.model.ToiletStatus
import com.smarttoilet.app.domain.repository.ToiletRepository
import com.smarttoilet.app.domain.usecase.alert.CreateAlertUseCase
import com.smarttoilet.app.domain.usecase.hygiene.CalculateHygieneScoreUseCase
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.first
import javax.inject.Inject
import javax.inject.Singleton
import kotlin.random.Random

/**
 * Sensor Simulator that generates mock IoT sensor data.
 * Periodically updates Firestore with randomized sensor data
 * to simulate real-world sensor attached to each toilet.
 *
 * This is used for demonstration/testing purposes since actual
 * IoT hardware is not available.
 */
@Singleton
class SensorSimulator @Inject constructor(
    private val toiletRepository: ToiletRepository,
    private val calculateHygieneScoreUseCase: CalculateHygieneScoreUseCase,
    private val createAlertUseCase: CreateAlertUseCase
) {
    private var simulatorJob: Job? = null
    private val simulatorScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    var isRunning: Boolean = false
        private set

    /**
     * Start the sensor simulator.
     * It will update sensor data for all toilets every [intervalMs] milliseconds.
     */
    fun start(intervalMs: Long = 30_000L) {
        if (isRunning) return
        isRunning = true

        simulatorJob = simulatorScope.launch {
            while (isActive) {
                try {
                    simulateSensorUpdate()
                } catch (e: Exception) {
                    // Log error but keep running
                    e.printStackTrace()
                }
                delay(intervalMs)
            }
        }
    }

    /**
     * Stop the sensor simulator.
     */
    fun stop() {
        isRunning = false
        simulatorJob?.cancel()
        simulatorJob = null
    }

    /**
     * Run a single simulation cycle — useful for testing.
     */
    suspend fun simulateOnce() {
        simulateSensorUpdate()
    }

    private suspend fun simulateSensorUpdate() {
        val toiletsResult = toiletRepository.getAllToilets().first()
        val toilets = when (toiletsResult) {
            is Result.Success -> toiletsResult.data
            else -> return
        }

        for (toilet in toilets) {
            // Generate realistic sensor data with some variation
            val baseUsage = toilet.usageCountToday
            val newUsage = baseUsage + Random.nextInt(0, 4) // 0–3 new uses per interval

            // Odor increases with usage, decreases after cleaning
            val timeSinceClean = System.currentTimeMillis() - toilet.lastCleanedAt
            val hoursSinceClean = timeSinceClean / (1000.0 * 60 * 60)
            val baseOdor = (hoursSinceClean * 5 + newUsage * 2).coerceIn(5.0, 120.0)
            val newOdor = baseOdor + Random.nextDouble(-5.0, 10.0)

            // Humidity varies between 40–95%
            val baseHumidity = 55.0 + (hoursSinceClean * 2) + Random.nextDouble(-5.0, 5.0)
            val newHumidity = baseHumidity.coerceIn(40.0, 95.0)

            // Temperature varies between 20–35°C
            val newTemperature = 25.0 + Random.nextDouble(-3.0, 8.0)

            // Update sensor data in Firestore
            val newScore = calculateHygieneScoreUseCase(
                usageCount = newUsage,
                odorPpm = newOdor,
                humidity = newHumidity
            )
            val newStatus = calculateHygieneScoreUseCase.getStatus(newScore)

            toiletRepository.updateSensorData(
                toiletId = toilet.toiletId,
                usageCount = newUsage,
                odorPpm = newOdor,
                humidity = newHumidity,
                temperature = newTemperature,
                hygieneScore = newScore,
                status = newStatus.name
            )

            // Build an updated toilet object for alert checking
            val updatedToilet = toilet.copy(
                usageCountToday = newUsage,
                odorPpm = newOdor,
                humidity = newHumidity,
                temperature = newTemperature,
                currentHygieneScore = newScore,
                status = newStatus
            )

            // Create alerts if thresholds are breached
            if (calculateHygieneScoreUseCase.shouldTriggerAlert(
                    newUsage, newOdor, newHumidity, newScore
                )
            ) {
                createAlertUseCase(updatedToilet)
            }
        }
    }
}
