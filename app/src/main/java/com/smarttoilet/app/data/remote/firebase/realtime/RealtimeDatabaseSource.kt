package com.smarttoilet.app.data.remote.firebase.realtime

import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.smarttoilet.app.data.remote.dto.ToiletRealtimeDto
import com.smarttoilet.app.domain.model.Result
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Data source for Firebase Realtime Database.
 * Handles IoT sensor data and custom user authentication node.
 */
@Singleton
class RealtimeDatabaseSource @Inject constructor(
    private val database: FirebaseDatabase
) {
    private val rootRef = database.reference
    private val usersRef = rootRef.child("users")
    private val toilet01Ref = rootRef.child("toilet_01")

    /**
     * Real-time listener for toilet_01 sensor data.
     */
    fun observeToilet01(): Flow<Result<ToiletRealtimeDto>> = callbackFlow {
        val listener = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val data = snapshot.getValue(ToiletRealtimeDto::class.java)
                if (data != null) {
                    trySend(Result.Success(data))
                } else {
                    trySend(Result.Error("No data found for toilet_01"))
                }
            }

            override fun onCancelled(error: DatabaseError) {
                close(error.toException())
            }
        }
        toilet01Ref.addValueEventListener(listener)
        awaitClose { toilet01Ref.removeEventListener(listener) }
    }

    /**
     * Verify credentials from the 'users' node.
     * JSON structure expected: users -> {username} -> { "password": "...", "role": "..." }
     */
    suspend fun verifyUser(username: String, password: String): Result<Map<String, Any>> {
        return try {
            val snapshot = usersRef.child(username).get().await()
            if (snapshot.exists()) {
                val userData = snapshot.value as? Map<*, *>
                val dbPassword = userData?.get("password") as? String
                if (dbPassword == password) {
                    @Suppress("UNCHECKED_CAST")
                    Result.Success(userData as Map<String, Any>)
                } else {
                    Result.Error("Invalid password")
                }
            } else {
                Result.Error("User not found")
            }
        } catch (e: Exception) {
            Result.Error("Database error: ${e.message}", e)
        }
    }

    /**
     * Update cleaning status from the app.
     */
    suspend fun updateCleaningStatus(status: String): Result<Unit> {
        return try {
            toilet01Ref.child("cleaningStatus").setValue(status).await()
            Result.Success(Unit)
        } catch (e: Exception) {
            Result.Error("Failed to update status: ${e.message}", e)
        }
    }
}
