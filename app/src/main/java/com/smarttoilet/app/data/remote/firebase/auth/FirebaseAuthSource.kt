package com.smarttoilet.app.data.remote.firebase.auth

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.smarttoilet.app.data.mapper.UserMapper
import com.smarttoilet.app.data.remote.dto.UserDto
import com.smarttoilet.app.domain.model.Result
import com.smarttoilet.app.domain.model.User
import com.smarttoilet.app.util.Constants
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Firebase Auth data source handling authentication and user profile operations.
 * Wraps Firebase Auth SDK and Firestore user document reads.
 */
@Singleton
class FirebaseAuthSource @Inject constructor(
    private val firebaseAuth: FirebaseAuth,
    private val firestore: FirebaseFirestore
) {
    /**
     * Sign in with email/password and fetch user profile from Firestore.
     * Tries UID-based doc lookup first; falls back to email query if not found
     * (handles legacy seeded data where doc ID = email instead of UID).
     */
    suspend fun signIn(email: String, password: String): Result<User> {
        return try {
            val authResult = firebaseAuth.signInWithEmailAndPassword(email, password).await()
            val uid = authResult.user?.uid
                ?: return Result.Error("Authentication failed: no user ID returned")

            // 1) Try fetching user profile by UID (correct approach)
            var userDoc = firestore.collection(Constants.COLLECTION_USERS)
                .document(uid)
                .get()
                .await()

            // 2) Fallback: query by email if UID-based doc doesn't exist
            if (!userDoc.exists()) {
                val querySnapshot = firestore.collection(Constants.COLLECTION_USERS)
                    .whereEqualTo("email", email)
                    .limit(1)
                    .get()
                    .await()

                if (querySnapshot.documents.isNotEmpty()) {
                    val existingDoc = querySnapshot.documents[0]
                    val data = existingDoc.data
                    if (data != null) {
                        // Migrate: copy the doc to UID-based ID for future lookups
                        firestore.collection(Constants.COLLECTION_USERS)
                            .document(uid)
                            .set(data)
                            .await()
                        // Delete old email-keyed document
                        try { existingDoc.reference.delete().await() } catch (_: Exception) {}
                        // Re-fetch the migrated doc
                        userDoc = firestore.collection(Constants.COLLECTION_USERS)
                            .document(uid)
                            .get()
                            .await()
                    }
                }
            }

            if (!userDoc.exists()) {
                return Result.Error("User profile not found. Please contact admin.")
            }

            val userDto = userDoc.toObject(UserDto::class.java)
                ?: return Result.Error("Failed to parse user profile")

            Result.Success(UserMapper.toDomain(userDto))
        } catch (e: Exception) {
            Result.Error("Login failed: ${e.localizedMessage}", e)
        }
    }

    /**
     * Sign out the current user.
     */
    fun signOut() {
        firebaseAuth.signOut()
    }

    /**
     * Get the currently authenticated user's profile from Firestore.
     * Falls back to email query if UID-based doc not found.
     */
    suspend fun getCurrentUser(): User? {
        val firebaseUser = firebaseAuth.currentUser ?: return null
        val uid = firebaseUser.uid
        val email = firebaseUser.email

        return try {
            // 1) Try by UID
            var userDoc = firestore.collection(Constants.COLLECTION_USERS)
                .document(uid)
                .get()
                .await()

            // 2) Fallback: query by email
            if (!userDoc.exists() && !email.isNullOrBlank()) {
                val querySnapshot = firestore.collection(Constants.COLLECTION_USERS)
                    .whereEqualTo("email", email)
                    .limit(1)
                    .get()
                    .await()

                if (querySnapshot.documents.isNotEmpty()) {
                    val existingDoc = querySnapshot.documents[0]
                    val data = existingDoc.data
                    if (data != null) {
                        firestore.collection(Constants.COLLECTION_USERS)
                            .document(uid)
                            .set(data)
                            .await()
                        try { existingDoc.reference.delete().await() } catch (_: Exception) {}
                        userDoc = firestore.collection(Constants.COLLECTION_USERS)
                            .document(uid)
                            .get()
                            .await()
                    }
                }
            }

            userDoc.toObject(UserDto::class.java)?.let { UserMapper.toDomain(it) }
        } catch (e: Exception) {
            // Log the exception for debugging but don't crash the app
            android.util.Log.e("FirebaseAuthSource", "Error fetching user profile: ${e.message}", e)
            // Return null only if it's a specific error (like document not found)
            // For network errors, we might want to keep the user logged in
            if (e.message?.contains("NOT_FOUND") == true || 
                (e.message?.contains("document") == true && e.message?.contains("found") == true)) {
                null // User document doesn't exist, so return null
            } else {
                // For network errors or other issues, try to return cached user info if available
                // But since we can't access the cache here, we'll return null
                // This prevents the user from being logged out due to temporary network issues
                null
            }
        }
    }

    /**
     * Check if user is currently authenticated.
     */
    fun isAuthenticated(): Boolean {
        return firebaseAuth.currentUser != null
    }

    /**
     * Get the current user's Firebase Auth UID.
     */
    fun getCurrentUserId(): String? {
        return firebaseAuth.currentUser?.uid
    }

    /**
     * Update the FCM token for the current user in Firestore.
     */
    suspend fun updateFcmToken(token: String): Result<Unit> {
        val uid = firebaseAuth.currentUser?.uid
            ?: return Result.Error("Not authenticated")

        return try {
            firestore.collection(Constants.COLLECTION_USERS)
                .document(uid)
                .update(Constants.FIELD_FCM_TOKEN, token)
                .await()
            Result.Success(Unit)
        } catch (e: Exception) {
            Result.Error("Failed to update FCM token: ${e.message}", e)
        }
    }
}
