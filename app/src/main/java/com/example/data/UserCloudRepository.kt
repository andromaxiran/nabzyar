package com.example.data

import android.content.Context
import com.example.R
import com.example.model.AiTriageResult
import com.example.model.BookmarkItem
import com.example.model.BookmarkType
import com.example.model.MedicationReminder
import com.example.model.SymptomLog
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.FirebaseFirestoreException
import com.google.firebase.firestore.snapshots
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await

class UserCloudRepository(
    private val db: FirebaseFirestore,
    private val auth: FirebaseAuth = Firebase.auth
) {
    constructor(context: Context) : this(
        FirebaseFirestore.getInstance(
            context.applicationContext.getString(R.string.firestore_database_id)
        )
    )

    private fun requireVerifiedUid(expectedUid: String): String {
        val currentUid = auth.currentUser?.uid
            ?: throw IllegalStateException("لطفاً ابتدا با حساب گوگل وارد شوید.")
        check(currentUid == expectedUid) { "حساب کاربری تغییر کرده است." }
        return currentUid
    }

    fun observeBookmarks(userId: String): Flow<List<BookmarkItem>> = flow {
        val uid = requireVerifiedUid(userId)
        val path = "users/$uid/bookmarks"
        emitAll(
            db.collection("users").document(uid).collection("bookmarks")
                .snapshots()
                .map { snapshot ->
                    snapshot.toObjects(
                        BookmarkItem::class.java,
                        DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                    ).sortedByDescending { it.createdAt?.seconds ?: 0L }
                }
                .catch { error ->
                    val firestoreError = generateSequence(error) { it.cause }
                        .filterIsInstance<FirebaseFirestoreException>()
                        .firstOrNull()
                    if (firestoreError == null && error is CancellationException) throw error
                    val toLog = firestoreError ?: (error as? Exception)
                    if (toLog != null && auth.currentUser?.uid == uid) {
                        handleFirestoreError(toLog, OperationType.LIST, path)
                    }
                    throw error
                }
        )
    }

    fun observeReminders(userId: String): Flow<List<MedicationReminder>> = flow {
        val uid = requireVerifiedUid(userId)
        val path = "users/$uid/reminders"
        emitAll(
            db.collection("users").document(uid).collection("reminders")
                .snapshots()
                .map { snapshot ->
                    snapshot.toObjects(
                        MedicationReminder::class.java,
                        DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                    ).sortedWith(compareBy<MedicationReminder> { it.hour }.thenBy { it.minute })
                }
                .catch { error ->
                    val firestoreError = generateSequence(error) { it.cause }
                        .filterIsInstance<FirebaseFirestoreException>()
                        .firstOrNull()
                    if (firestoreError == null && error is CancellationException) throw error
                    val toLog = firestoreError ?: (error as? Exception)
                    if (toLog != null && auth.currentUser?.uid == uid) {
                        handleFirestoreError(toLog, OperationType.LIST, path)
                    }
                    throw error
                }
        )
    }

    fun observeSymptomLogs(userId: String): Flow<List<SymptomLog>> = flow {
        val uid = requireVerifiedUid(userId)
        val path = "users/$uid/symptomLogs"
        emitAll(
            db.collection("users").document(uid).collection("symptomLogs")
                .snapshots()
                .map { snapshot ->
                    snapshot.toObjects(
                        SymptomLog::class.java,
                        DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                    ).sortedByDescending { it.createdAt?.seconds ?: 0L }
                }
                .catch { error ->
                    val firestoreError = generateSequence(error) { it.cause }
                        .filterIsInstance<FirebaseFirestoreException>()
                        .firstOrNull()
                    if (firestoreError == null && error is CancellationException) throw error
                    val toLog = firestoreError ?: (error as? Exception)
                    if (toLog != null && auth.currentUser?.uid == uid) {
                        handleFirestoreError(toLog, OperationType.LIST, path)
                    }
                    throw error
                }
        )
    }

    suspend fun toggleBookmark(
        userId: String,
        targetId: String,
        type: BookmarkType,
        titleFa: String,
        subtitleLatin: String,
        categoryFa: String,
        currentlyBookmarked: Boolean
    ): Result<Unit> {
        val docId = "${type.name.lowercase()}_$targetId"
            .replace(Regex("[^a-zA-Z0-9_\\-]"), "_")
            .take(128)
        var docPath = "users/$userId/bookmarks/$docId"
        return try {
            val uid = requireVerifiedUid(userId)
            val docRef = db.collection("users").document(uid)
                .collection("bookmarks").document(docId)
            docPath = docRef.path
            if (currentlyBookmarked) {
                docRef.delete().await()
            } else {
                val payload = mapOf(
                    "userId" to uid,
                    "targetId" to targetId.take(100),
                    "itemType" to type.name,
                    "titleFa" to titleFa.trim().take(120).ifBlank { "مورد نشان‌شده" },
                    "subtitleLatin" to subtitleLatin.trim().take(120),
                    "categoryFa" to categoryFa.trim().take(60).ifBlank { "عمومی" },
                    "createdAt" to FieldValue.serverTimestamp()
                )
                docRef.set(payload).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(
                e,
                if (currentlyBookmarked) OperationType.DELETE else OperationType.CREATE,
                docPath
            )
            Result.failure(e)
        }
    }

    suspend fun addReminder(
        userId: String,
        drugNameFa: String,
        latinName: String,
        dosageNote: String,
        hour: Int,
        minute: Int,
        frequencyLabel: String
    ): Result<MedicationReminder> {
        var docPath = "users/$userId/reminders"
        return try {
            val uid = requireVerifiedUid(userId)
            val cleanName = drugNameFa.trim().take(100)
            val cleanDosage = dosageNote.trim().take(120)
            val cleanFreq = frequencyLabel.trim().take(60)
            require(cleanName.isNotEmpty()) { "نام دارو الزامی است." }
            require(cleanDosage.isNotEmpty()) { "مقدار یا دستور مصرف الزامی است." }
            require(cleanFreq.isNotEmpty()) { "تکرار مصرف الزامی است." }
            require(hour in 0..23 && minute in 0..59) { "زمان انتخابی معتبر نیست." }

            val docRef = db.collection("users").document(uid)
                .collection("reminders").document()
            docPath = docRef.path
            val payload = mapOf(
                "userId" to uid,
                "drugNameFa" to cleanName,
                "latinName" to latinName.trim().take(100),
                "dosageNote" to cleanDosage,
                "hour" to hour.toLong(),
                "minute" to minute.toLong(),
                "frequencyLabel" to cleanFreq,
                "enabled" to true,
                "createdAt" to FieldValue.serverTimestamp(),
                "updatedAt" to FieldValue.serverTimestamp()
            )
            docRef.set(payload).await()
            Result.success(
                MedicationReminder(
                    id = docRef.id,
                    userId = uid,
                    drugNameFa = cleanName,
                    latinName = latinName.trim().take(100),
                    dosageNote = cleanDosage,
                    hour = hour.toLong(),
                    minute = minute.toLong(),
                    frequencyLabel = cleanFreq,
                    enabled = true
                )
            )
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun toggleReminderEnabled(
        userId: String,
        reminderId: String,
        enabled: Boolean
    ): Result<Unit> {
        var docPath = "users/$userId/reminders/$reminderId"
        return try {
            val uid = requireVerifiedUid(userId)
            require(reminderId.isNotBlank()) { "شناسه یادآور نامعتبر است." }
            val docRef = db.collection("users").document(uid)
                .collection("reminders").document(reminderId)
            docPath = docRef.path
            docRef.update(
                mapOf(
                    "enabled" to enabled,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun deleteReminder(userId: String, reminderId: String): Result<Unit> {
        var docPath = "users/$userId/reminders/$reminderId"
        return try {
            val uid = requireVerifiedUid(userId)
            require(reminderId.isNotBlank()) { "شناسه یادآور نامعتبر است." }
            val docRef = db.collection("users").document(uid)
                .collection("reminders").document(reminderId)
            docPath = docRef.path
            docRef.delete().await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, docPath)
            Result.failure(e)
        }
    }

    suspend fun saveSymptomLog(
        userId: String,
        symptomsSummary: String,
        result: AiTriageResult
    ): Result<Unit> {
        var docPath = "users/$userId/symptomLogs"
        return try {
            val uid = requireVerifiedUid(userId)
            val cleanSummary = symptomsSummary.trim().take(600)
            require(cleanSummary.isNotEmpty()) { "خلاصه علایم نباید خالی باشد." }
            val docRef = db.collection("users").document(uid)
                .collection("symptomLogs").document()
            docPath = docRef.path
            val payload = mapOf(
                "userId" to uid,
                "symptomsSummary" to cleanSummary,
                "urgencyLevel" to result.urgencyLevel.name,
                "urgencyLabelFa" to result.urgencyLabelFa.trim().take(80).ifBlank { result.urgencyLevel.labelFa },
                "possibleCauses" to result.possibleCauses.map { it.trim() }.filter { it.isNotEmpty() }.take(10),
                "redFlags" to result.redFlags.map { it.trim() }.filter { it.isNotEmpty() }.take(10),
                "recommendedSpecialist" to result.recommendedSpecialist.trim().take(100).ifBlank { "پزشک عمومی یا داخلی" },
                "selfCareAdvice" to result.selfCareAdvice.trim().take(800),
                "createdAt" to FieldValue.serverTimestamp()
            )
            docRef.set(payload).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun deleteSymptomLog(userId: String, logId: String): Result<Unit> {
        var docPath = "users/$userId/symptomLogs/$logId"
        return try {
            val uid = requireVerifiedUid(userId)
            require(logId.isNotBlank()) { "شناسه سابقه نامعتبر است." }
            val docRef = db.collection("users").document(uid)
                .collection("symptomLogs").document(logId)
            docPath = docRef.path
            docRef.delete().await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, docPath)
            Result.failure(e)
        }
    }
}
