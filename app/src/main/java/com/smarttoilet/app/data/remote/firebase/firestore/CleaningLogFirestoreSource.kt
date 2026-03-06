package com.smarttoilet.app.data.remote.firebase.firestore

import com.google.firebase.Timestamp
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import com.smarttoilet.app.data.remote.dto.CleaningLogDto
import com.smarttoilet.app.util.Constants
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Firestore data source for cleaning log operations.
 */
@Singleton
class CleaningLogFirestoreSource @Inject constructor(
    private val firestore: FirebaseFirestore
) {
    private val collection get() = firestore.collection(Constants.COLLECTION_CLEANING_LOGS)

    /**
     * Observe recent cleaning logs for a toilet in real-time.
     */
    fun observeCleaningLogs(toiletId: String, limit: Int): Flow<List<CleaningLogDto>> = callbackFlow {
        val listener = collection
            .whereEqualTo(Constants.FIELD_TOILET_ID, toiletId)
            .orderBy(Constants.FIELD_CREATED_AT, Query.Direction.DESCENDING)
            .limit(limit.toLong())
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                val logs = snapshot?.documents?.mapNotNull {
                    it.toObject(CleaningLogDto::class.java)
                } ?: emptyList()
                trySend(logs)
            }
        awaitClose { listener.remove() }
    }

    /**
     * Get cleaning logs within a date range (one-shot, for reporting).
     */
    suspend fun getCleaningLogs(startDate: Long?, endDate: Long?, zone: String?): List<CleaningLogDto> {
        var query: Query = collection.orderBy(Constants.FIELD_CREATED_AT, Query.Direction.DESCENDING)

        zone?.let {
            query = query.whereEqualTo(Constants.FIELD_ZONE, it)
        }
        startDate?.let {
            query = query.whereGreaterThanOrEqualTo(Constants.FIELD_CREATED_AT, Timestamp(java.util.Date(it)))
        }
        endDate?.let {
            query = query.whereLessThanOrEqualTo(Constants.FIELD_CREATED_AT, Timestamp(java.util.Date(it)))
        }

        return query.get().await().documents.mapNotNull { it.toObject(CleaningLogDto::class.java) }
    }

    /**
     * Get cleaning logs by staff member (one-shot).
     */
    suspend fun getCleaningLogsByStaff(staffId: String): List<CleaningLogDto> {
        return collection
            .whereEqualTo(Constants.FIELD_STAFF_ID, staffId)
            .orderBy(Constants.FIELD_CREATED_AT, Query.Direction.DESCENDING)
            .get()
            .await()
            .documents
            .mapNotNull { it.toObject(CleaningLogDto::class.java) }
    }

    /**
     * Create a new cleaning log document.
     */
    suspend fun logCleaning(dto: CleaningLogDto): String {
        val docRef = collection.add(dto).await()
        return docRef.id
    }

    /**
     * Get count of cleaning logs in a date range.
     */
    suspend fun getCleaningCount(startDate: Long, endDate: Long): Int {
        return collection
            .whereGreaterThanOrEqualTo(Constants.FIELD_CREATED_AT, Timestamp(java.util.Date(startDate)))
            .whereLessThanOrEqualTo(Constants.FIELD_CREATED_AT, Timestamp(java.util.Date(endDate)))
            .get()
            .await()
            .size()
    }
}
