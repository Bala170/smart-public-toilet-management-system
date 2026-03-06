package com.smarttoilet.app.data.remote.firebase.firestore

import com.google.firebase.Timestamp
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import com.smarttoilet.app.data.remote.dto.AlertDto
import com.smarttoilet.app.util.Constants
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Firestore data source for alert CRUD and real-time observation.
 */
@Singleton
class AlertFirestoreSource @Inject constructor(
    private val firestore: FirebaseFirestore
) {
    private val collection get() = firestore.collection(Constants.COLLECTION_ALERTS)

    /**
     * Observe all non-resolved alerts in real-time.
     */
    fun observeActiveAlerts(): Flow<List<AlertDto>> = callbackFlow {
        val listener = collection
            .whereNotEqualTo(Constants.FIELD_STATUS, Constants.STATUS_RESOLVED)
            .orderBy(Constants.FIELD_STATUS)
            .orderBy(Constants.FIELD_CREATED_AT, Query.Direction.DESCENDING)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                val alerts = snapshot?.documents?.mapNotNull {
                    it.toObject(AlertDto::class.java)
                } ?: emptyList()
                trySend(alerts)
            }
        awaitClose { listener.remove() }
    }

    /**
     * Observe alerts for a specific toilet.
     */
    fun observeAlertsByToilet(toiletId: String): Flow<List<AlertDto>> = callbackFlow {
        val listener = collection
            .whereEqualTo(Constants.FIELD_TOILET_ID, toiletId)
            .whereNotEqualTo(Constants.FIELD_STATUS, Constants.STATUS_RESOLVED)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                val alerts = snapshot?.documents?.mapNotNull {
                    it.toObject(AlertDto::class.java)
                } ?: emptyList()
                trySend(alerts)
            }
        awaitClose { listener.remove() }
    }

    /**
     * Observe alerts for a specific zone.
     */
    fun observeAlertsByZone(zone: String): Flow<List<AlertDto>> = callbackFlow {
        val listener = collection
            .whereEqualTo(Constants.FIELD_ZONE, zone)
            .whereNotEqualTo(Constants.FIELD_STATUS, Constants.STATUS_RESOLVED)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                val alerts = snapshot?.documents?.mapNotNull {
                    it.toObject(AlertDto::class.java)
                } ?: emptyList()
                trySend(alerts)
            }
        awaitClose { listener.remove() }
    }

    /**
     * Get all alerts within a date range (one-shot).
     */
    suspend fun getAllAlerts(startDate: Long?, endDate: Long?): List<AlertDto> {
        var query: Query = collection.orderBy(Constants.FIELD_CREATED_AT, Query.Direction.DESCENDING)
        startDate?.let {
            query = query.whereGreaterThanOrEqualTo(Constants.FIELD_CREATED_AT, Timestamp(java.util.Date(it)))
        }
        endDate?.let {
            query = query.whereLessThanOrEqualTo(Constants.FIELD_CREATED_AT, Timestamp(java.util.Date(it)))
        }
        return query.get().await().documents.mapNotNull { it.toObject(AlertDto::class.java) }
    }

    /**
     * Create a new alert document.
     */
    suspend fun createAlert(alertDto: AlertDto): String {
        val docRef = collection.add(alertDto).await()
        return docRef.id
    }

    /**
     * Resolve an alert.
     */
    suspend fun resolveAlert(alertId: String, resolvedBy: String) {
        collection.document(alertId).update(
            mapOf(
                Constants.FIELD_STATUS to Constants.STATUS_RESOLVED,
                Constants.FIELD_RESOLVED_AT to Timestamp.now(),
                Constants.FIELD_RESOLVED_BY to resolvedBy,
                Constants.FIELD_UPDATED_AT to Timestamp.now()
            )
        ).await()
    }

    /**
     * Acknowledge an alert.
     */
    suspend fun acknowledgeAlert(alertId: String) {
        collection.document(alertId).update(
            mapOf(
                Constants.FIELD_STATUS to Constants.STATUS_ACKNOWLEDGED,
                Constants.FIELD_UPDATED_AT to Timestamp.now()
            )
        ).await()
    }

    /**
     * Resolve all open alerts for a specific toilet.
     */
    suspend fun resolveAlertsForToilet(toiletId: String, resolvedBy: String) {
        val openAlerts = collection
            .whereEqualTo(Constants.FIELD_TOILET_ID, toiletId)
            .whereNotEqualTo(Constants.FIELD_STATUS, Constants.STATUS_RESOLVED)
            .get()
            .await()

        val batch = firestore.batch()
        openAlerts.documents.forEach { doc ->
            batch.update(doc.reference, mapOf(
                Constants.FIELD_STATUS to Constants.STATUS_RESOLVED,
                Constants.FIELD_RESOLVED_AT to Timestamp.now(),
                Constants.FIELD_RESOLVED_BY to resolvedBy,
                Constants.FIELD_UPDATED_AT to Timestamp.now()
            ))
        }
        batch.commit().await()
    }

    /**
     * Update alert status.
     */
    suspend fun updateAlertStatus(alertId: String, status: String) {
        collection.document(alertId).update(
            mapOf(
                Constants.FIELD_STATUS to status,
                Constants.FIELD_UPDATED_AT to Timestamp.now()
            )
        ).await()
    }
}
