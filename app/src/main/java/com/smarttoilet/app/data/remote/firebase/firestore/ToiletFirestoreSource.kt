package com.smarttoilet.app.data.remote.firebase.firestore

import com.google.firebase.Timestamp
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import com.smarttoilet.app.data.remote.dto.ToiletDto
import com.smarttoilet.app.util.Constants
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Firestore data source for toilet CRUD and real-time snapshot operations.
 * All real-time methods return Flows that emit updates whenever Firestore data changes.
 */
@Singleton
class ToiletFirestoreSource @Inject constructor(
    private val firestore: FirebaseFirestore
) {
    private val collection get() = firestore.collection(Constants.COLLECTION_TOILETS)

    /**
     * Observe all active toilets in real-time via Firestore snapshot listener.
     * Emits a new list whenever any toilet document is created/updated/deleted.
     */
    fun observeAllToilets(): Flow<List<ToiletDto>> = callbackFlow {
        val listener = collection
            .whereEqualTo(Constants.FIELD_IS_ACTIVE, true)
            .orderBy(Constants.FIELD_ZONE)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                val toilets = snapshot?.documents?.mapNotNull {
                    it.toObject(ToiletDto::class.java)
                } ?: emptyList()
                trySend(toilets)
            }
        awaitClose { listener.remove() }
    }

    /**
     * Observe toilets assigned to a specific staff member.
     * Uses array-contains query on the assignedStaff field.
     */
    fun observeAssignedToilets(userId: String): Flow<List<ToiletDto>> = callbackFlow {
        val listener = collection
            .whereArrayContains(Constants.FIELD_ASSIGNED_STAFF, userId)
            .whereEqualTo(Constants.FIELD_IS_ACTIVE, true)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                val toilets = snapshot?.documents?.mapNotNull {
                    it.toObject(ToiletDto::class.java)
                } ?: emptyList()
                trySend(toilets)
            }
        awaitClose { listener.remove() }
    }

    /**
     * Observe a single toilet in real-time.
     */
    fun observeToilet(toiletId: String): Flow<ToiletDto?> = callbackFlow {
        val listener = collection.document(toiletId)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                trySend(snapshot?.toObject(ToiletDto::class.java))
            }
        awaitClose { listener.remove() }
    }

    /**
     * One-shot fetch of a toilet by ID.
     */
    suspend fun getToiletById(toiletId: String): ToiletDto? {
        return collection.document(toiletId).get().await()
            .toObject(ToiletDto::class.java)
    }

    /**
     * Mark a toilet as cleaned - resets score, updates timestamps.
     */
    suspend fun markAsCleaned(toiletId: String, staffId: String) {
        collection.document(toiletId).update(
            mapOf(
                Constants.FIELD_HYGIENE_SCORE to 100,
                Constants.FIELD_STATUS to Constants.STATUS_GREEN,
                Constants.FIELD_LAST_CLEANED_AT to Timestamp.now(),
                Constants.FIELD_LAST_CLEANED_BY to staffId,
                Constants.FIELD_USAGE_COUNT to 0,
                Constants.FIELD_ODOR_PPM to 0.0,
                Constants.FIELD_UPDATED_AT to Timestamp.now()
            )
        ).await()
    }

    /**
     * Update sensor data fields on a toilet document (used by simulator).
     */
    suspend fun updateSensorData(
        toiletId: String,
        usageCount: Int,
        odorPpm: Double,
        humidity: Double,
        temperature: Double,
        hygieneScore: Int,
        status: String
    ) {
        collection.document(toiletId).update(
            mapOf(
                Constants.FIELD_USAGE_COUNT to usageCount,
                Constants.FIELD_ODOR_PPM to odorPpm,
                Constants.FIELD_HUMIDITY to humidity,
                Constants.FIELD_TEMPERATURE to temperature,
                Constants.FIELD_HYGIENE_SCORE to hygieneScore,
                Constants.FIELD_STATUS to status,
                Constants.FIELD_UPDATED_AT to Timestamp.now()
            )
        ).await()
    }
}
