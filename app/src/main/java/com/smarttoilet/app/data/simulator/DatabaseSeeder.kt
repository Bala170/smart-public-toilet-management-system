package com.smarttoilet.app.data.simulator

import android.util.Log
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseAuthUserCollisionException
import com.google.firebase.firestore.FirebaseFirestore
import com.smarttoilet.app.util.Constants
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Seeds the database with demo data for testing.
 * Creates sample users (in Firebase Auth + Firestore), toilets, and initial data.
 */
@Singleton
class DatabaseSeeder @Inject constructor(
    private val firestore: FirebaseFirestore,
    private val auth: FirebaseAuth
) {
    companion object {
        private const val TAG = "DatabaseSeeder"
    }

    /**
     * Data class for demo user configuration.
     */
    private data class DemoUser(
        val email: String,
        val password: String,
        val displayName: String,
        val role: String,
        val assignedToilets: List<String>,
        val assignedZone: String
    )

    private val demoUsers = listOf(
        DemoUser(
            email = "staff@smarttoilet.com",
            password = "staff123",
            displayName = "John Staff",
            role = "STAFF",
            assignedToilets = listOf("toilet_001", "toilet_002", "toilet_003"),
            assignedZone = "Zone A"
        ),
        DemoUser(
            email = "supervisor@smarttoilet.com",
            password = "super123",
            displayName = "Mike Supervisor",
            role = "SUPERVISOR",
            assignedToilets = emptyList(),
            assignedZone = ""
        ),
        DemoUser(
            email = "admin@smarttoilet.com",
            password = "admin123",
            displayName = "Sarah Admin",
            role = "ADMIN",
            assignedToilets = emptyList(),
            assignedZone = ""
        )
    )

    // Map of email -> UID, populated during user seeding
    private val seededUserUids = mutableMapOf<String, String>()

    suspend fun seedDemoData() {
        try {
            seededUserUids.clear()
            seedUsers()
            seedToilets()
        } finally {
            // Always sign out after seeding — the seeder signs into multiple accounts
            // during creation, so we always need to clear auth state afterwards.
            // The user will log in manually with their own credentials.
            auth.signOut()
        }
    }

    private suspend fun seedUsers() {
        for (user in demoUsers) {
            try {
                val uid = createOrGetAuthUser(user.email, user.password)
                if (uid != null) {
                    seededUserUids[user.email] = uid
                    val userData = mapOf(
                        "email" to user.email,
                        "displayName" to user.displayName,
                        "role" to user.role,
                        "assignedToilets" to user.assignedToilets,
                        "assignedZone" to user.assignedZone,
                        "fcmToken" to "",
                        "phone" to "",
                        "isActive" to true
                    )
                    firestore.collection(Constants.COLLECTION_USERS)
                        .document(uid)
                        .set(userData)
                        .await()
                    Log.d(TAG, "Seeded user: ${user.email} with UID: $uid")
                }
            } catch (e: Exception) {
                Log.e(TAG, "Failed to seed user ${user.email}: ${e.message}")
            }
            // Don't sign out after each user creation during demo setup
            // Only sign out if we were signed in before seeding
        }
    }

    /**
     * Create a Firebase Auth account, or sign in if it already exists,
     * and return the UID.
     */
    private suspend fun createOrGetAuthUser(email: String, password: String): String? {
        return try {
            // Try to create the user
            val authResult = auth.createUserWithEmailAndPassword(email, password).await()
            authResult.user?.uid
        } catch (e: FirebaseAuthUserCollisionException) {
            // User already exists — sign in to get the UID
            try {
                val authResult = auth.signInWithEmailAndPassword(email, password).await()
                authResult.user?.uid
            } catch (e2: Exception) {
                Log.e(TAG, "Failed to sign in existing user $email: ${e2.message}")
                null
            }
        } catch (e: Exception) {
            Log.e(TAG, "Failed to create user $email: ${e.message}")
            null
        }
    }

    private suspend fun seedToilets() {
        // Use the actual Firebase Auth UID for staff assignment (critical for queries)
        val staffUid = seededUserUids["staff@smarttoilet.com"] ?: "staff_unknown"

        val toilets = listOf(
            mapOf(
                "toiletId" to "toilet_001",
                "name" to "Main Entrance Toilet A",
                "zone" to "Zone A",
                "status" to "GREEN",
                "currentHygieneScore" to 92,
                "usageCountToday" to 15,
                "odorPpm" to 18.5,
                "humidity" to 55.0,
                "temperature" to 24.5,
                "lastCleanedAt" to com.google.firebase.Timestamp.now(),
                "lastCleanedBy" to "John Staff",
                "assignedStaff" to listOf(staffUid),
                "supervisorId" to (seededUserUids["supervisor@smarttoilet.com"] ?: ""),
                "isActive" to true,
                "createdAt" to com.google.firebase.Timestamp.now(),
                "updatedAt" to com.google.firebase.Timestamp.now()
            ),
            mapOf(
                "toiletId" to "toilet_002",
                "name" to "Food Court Toilet B",
                "zone" to "Zone A",
                "status" to "YELLOW",
                "currentHygieneScore" to 68,
                "usageCountToday" to 32,
                "odorPpm" to 45.0,
                "humidity" to 72.0,
                "temperature" to 26.0,
                "lastCleanedAt" to com.google.firebase.Timestamp(
                    com.google.firebase.Timestamp.now().seconds - 7200, 0
                ),
                "lastCleanedBy" to "John Staff",
                "assignedStaff" to listOf(staffUid),
                "supervisorId" to (seededUserUids["supervisor@smarttoilet.com"] ?: ""),
                "isActive" to true,
                "createdAt" to com.google.firebase.Timestamp.now(),
                "updatedAt" to com.google.firebase.Timestamp.now()
            ),
            mapOf(
                "toiletId" to "toilet_003",
                "name" to "Parking Lot Toilet C",
                "zone" to "Zone A",
                "status" to "RED",
                "currentHygieneScore" to 35,
                "usageCountToday" to 48,
                "odorPpm" to 78.0,
                "humidity" to 85.0,
                "temperature" to 28.5,
                "lastCleanedAt" to com.google.firebase.Timestamp(
                    com.google.firebase.Timestamp.now().seconds - 14400, 0
                ),
                "lastCleanedBy" to "John Staff",
                "assignedStaff" to listOf(staffUid),
                "supervisorId" to (seededUserUids["supervisor@smarttoilet.com"] ?: ""),
                "isActive" to true,
                "createdAt" to com.google.firebase.Timestamp.now(),
                "updatedAt" to com.google.firebase.Timestamp.now()
            ),
            mapOf(
                "toiletId" to "toilet_004",
                "name" to "Market Area Toilet D",
                "zone" to "Zone B",
                "status" to "GREEN",
                "currentHygieneScore" to 88,
                "usageCountToday" to 12,
                "odorPpm" to 22.0,
                "humidity" to 58.0,
                "temperature" to 24.0,
                "lastCleanedAt" to com.google.firebase.Timestamp.now(),
                "lastCleanedBy" to "John Staff",
                "assignedStaff" to listOf(staffUid),
                "supervisorId" to (seededUserUids["supervisor@smarttoilet.com"] ?: ""),
                "isActive" to true,
                "createdAt" to com.google.firebase.Timestamp.now(),
                "updatedAt" to com.google.firebase.Timestamp.now()
            ),
            mapOf(
                "toiletId" to "toilet_005",
                "name" to "Garden Area Toilet E",
                "zone" to "Zone B",
                "status" to "YELLOW",
                "currentHygieneScore" to 72,
                "usageCountToday" to 25,
                "odorPpm" to 38.0,
                "humidity" to 68.0,
                "temperature" to 25.5,
                "lastCleanedAt" to com.google.firebase.Timestamp(
                    com.google.firebase.Timestamp.now().seconds - 3600, 0
                ),
                "lastCleanedBy" to "John Staff",
                "assignedStaff" to listOf(staffUid),
                "supervisorId" to (seededUserUids["supervisor@smarttoilet.com"] ?: ""),
                "isActive" to true,
                "createdAt" to com.google.firebase.Timestamp.now(),
                "updatedAt" to com.google.firebase.Timestamp.now()
            )
        )

        for (toilet in toilets) {
            val docRef = firestore.collection(Constants.COLLECTION_TOILETS)
                .document(toilet["toiletId"] as String)
            docRef.set(toilet).await()
        }
        Log.d(TAG, "Seeded ${toilets.size} toilets with staff UID: $staffUid")
    }
}
