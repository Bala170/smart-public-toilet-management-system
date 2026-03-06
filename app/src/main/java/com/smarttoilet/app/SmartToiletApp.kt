package com.smarttoilet.app

import android.app.Application
import android.app.NotificationChannel
import android.app.NotificationManager
import android.os.Build
import dagger.hilt.android.HiltAndroidApp

/**
 * Application class for Smart Toilet Management System.
 * Annotated with @HiltAndroidApp to enable Hilt dependency injection.
 * Creates notification channels on app startup.
 */
@HiltAndroidApp
class SmartToiletApp : Application() {

    override fun onCreate() {
        super.onCreate()
        createNotificationChannels()
    }

    /**
     * Creates notification channels required for alert notifications.
     * Android 8.0+ (API 26+) requires notification channels.
     */
    private fun createNotificationChannels() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val alertChannel = NotificationChannel(
                CHANNEL_ALERTS,
                "Toilet Alerts",
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = "Alerts for toilet cleaning requirements and escalations"
                enableVibration(true)
            }

            val generalChannel = NotificationChannel(
                CHANNEL_GENERAL,
                "General Notifications",
                NotificationManager.IMPORTANCE_DEFAULT
            ).apply {
                description = "General system notifications"
            }

            val notificationManager = getSystemService(NotificationManager::class.java)
            notificationManager.createNotificationChannel(alertChannel)
            notificationManager.createNotificationChannel(generalChannel)
        }
    }

    companion object {
        const val CHANNEL_ALERTS = "smart_toilet_alerts"
        const val CHANNEL_GENERAL = "smart_toilet_general"
    }
}
