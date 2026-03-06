package com.smarttoilet.app.data.remote.firebase

import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.media.RingtoneManager
import androidx.core.app.NotificationCompat
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage
import com.smarttoilet.app.R
import com.smarttoilet.app.SmartToiletApp
import com.smarttoilet.app.domain.repository.AuthRepository
import com.smarttoilet.app.presentation.MainActivity
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * FCM messaging service that handles incoming push notifications.
 * Registered in AndroidManifest.xml.
 */
@AndroidEntryPoint
class SmartToiletMessagingService : FirebaseMessagingService() {

    @Inject
    lateinit var authRepository: AuthRepository

    private val serviceScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    override fun onNewToken(token: String) {
        super.onNewToken(token)
        // Update token in Firestore for the current user
        serviceScope.launch {
            try {
                authRepository.updateFcmToken(token)
            } catch (e: Exception) {
                // Token will be updated on next login
            }
        }
    }

    override fun onMessageReceived(message: RemoteMessage) {
        super.onMessageReceived(message)

        val title = message.notification?.title
            ?: message.data["title"]
            ?: "Smart Toilet Alert"
        val body = message.notification?.body
            ?: message.data["body"]
            ?: "A toilet requires attention."
        val toiletId = message.data["toiletId"]
        val alertType = message.data["alertType"]
        val severity = message.data["severity"]

        // Determine notification channel based on severity
        val channelId = when (severity) {
            "CRITICAL", "HIGH" -> SmartToiletApp.CHANNEL_ALERTS
            else -> SmartToiletApp.CHANNEL_GENERAL
        }

        sendNotification(title, body, channelId, toiletId)
    }

    private fun sendNotification(
        title: String,
        body: String,
        channelId: String,
        toiletId: String?
    ) {
        val intent = Intent(this, MainActivity::class.java).apply {
            addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
            toiletId?.let { putExtra("toiletId", it) }
        }

        val pendingIntent = PendingIntent.getActivity(
            this,
            System.currentTimeMillis().toInt(),
            intent,
            PendingIntent.FLAG_ONE_SHOT or PendingIntent.FLAG_IMMUTABLE
        )

        val defaultSoundUri = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION)

        val notificationBuilder = NotificationCompat.Builder(this, channelId)
            .setSmallIcon(R.drawable.ic_launcher_foreground)
            .setContentTitle(title)
            .setContentText(body)
            .setAutoCancel(true)
            .setSound(defaultSoundUri)
            .setContentIntent(pendingIntent)
            .setPriority(
                if (channelId == SmartToiletApp.CHANNEL_ALERTS)
                    NotificationCompat.PRIORITY_HIGH
                else NotificationCompat.PRIORITY_DEFAULT
            )
            .setStyle(NotificationCompat.BigTextStyle().bigText(body))

        val notificationManager =
            getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        notificationManager.notify(
            System.currentTimeMillis().toInt(),
            notificationBuilder.build()
        )
    }
}
