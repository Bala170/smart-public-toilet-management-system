package com.smarttoilet.app.util

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.concurrent.TimeUnit

/**
 * Extension functions and utility helpers used across the app.
 */

/**
 * Format epoch millis to relative time string (e.g., "2h 15m ago").
 */
fun Long.toRelativeTimeString(): String {
    if (this == 0L) return "Never"
    val now = System.currentTimeMillis()
    val diff = now - this

    if (diff < 0) return "Just now"

    val minutes = TimeUnit.MILLISECONDS.toMinutes(diff)
    val hours = TimeUnit.MILLISECONDS.toHours(diff)
    val days = TimeUnit.MILLISECONDS.toDays(diff)

    return when {
        minutes < 1 -> "Just now"
        minutes < 60 -> "${minutes}m ago"
        hours < 24 -> "${hours}h ${minutes % 60}m ago"
        days < 7 -> "${days}d ago"
        else -> {
            val sdf = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())
            sdf.format(Date(this))
        }
    }
}

/**
 * Format epoch millis to readable date/time string.
 */
fun Long.toFormattedDateTime(): String {
    if (this == 0L) return "N/A"
    val sdf = SimpleDateFormat("dd MMM yyyy, HH:mm", Locale.getDefault())
    return sdf.format(Date(this))
}

/**
 * Format epoch millis to date only.
 */
fun Long.toFormattedDate(): String {
    if (this == 0L) return "N/A"
    val sdf = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())
    return sdf.format(Date(this))
}

/**
 * Format epoch millis to time only.
 */
fun Long.toFormattedTime(): String {
    if (this == 0L) return "N/A"
    val sdf = SimpleDateFormat("HH:mm", Locale.getDefault())
    return sdf.format(Date(this))
}

/**
 * Calculate minutes elapsed since the given epoch millis timestamp.
 */
fun Long.minutesElapsed(): Long {
    if (this == 0L) return 0
    return TimeUnit.MILLISECONDS.toMinutes(System.currentTimeMillis() - this)
}
