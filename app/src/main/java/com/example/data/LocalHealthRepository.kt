package com.example.data

import android.content.Context
import com.example.data.local.BookmarkEntity
import com.example.data.local.NabzYarDao
import com.example.data.local.NabzYarDatabase
import com.example.data.local.ReminderEntity
import com.example.data.local.SymptomLogEntity
import com.example.model.AiTriageResult
import com.example.model.BookmarkItem
import com.example.model.BookmarkType
import com.example.model.MedicationReminder
import com.example.model.SymptomLog
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.json.JSONArray
import java.util.UUID

class LocalHealthRepository(
    private val dao: NabzYarDao
) {
    constructor(context: Context) : this(
        NabzYarDatabase.getInstance(context).nabzYarDao()
    )

    fun observeBookmarks(): Flow<List<BookmarkItem>> =
        dao.observeBookmarks().map { entities ->
            entities.map { entity ->
                BookmarkItem(
                    id = entity.id,
                    targetId = entity.targetId,
                    itemType = entity.itemType,
                    titleFa = entity.titleFa,
                    subtitleLatin = entity.subtitleLatin,
                    categoryFa = entity.categoryFa,
                    createdAtMillis = entity.createdAtMillis
                )
            }
        }

    fun observeReminders(): Flow<List<MedicationReminder>> =
        dao.observeReminders().map { entities ->
            entities.map { entity ->
                MedicationReminder(
                    id = entity.id,
                    drugNameFa = entity.drugNameFa,
                    latinName = entity.latinName,
                    dosageNote = entity.dosageNote,
                    hour = entity.hour,
                    minute = entity.minute,
                    frequencyLabel = entity.frequencyLabel,
                    enabled = entity.enabled,
                    createdAtMillis = entity.createdAtMillis,
                    updatedAtMillis = entity.updatedAtMillis
                )
            }
        }

    fun observeSymptomLogs(): Flow<List<SymptomLog>> =
        dao.observeSymptomLogs().map { entities ->
            entities.map { entity ->
                SymptomLog(
                    id = entity.id,
                    symptomsSummary = entity.symptomsSummary,
                    urgencyLevel = entity.urgencyLevel,
                    urgencyLabelFa = entity.urgencyLabelFa,
                    possibleCauses = decodeStringList(entity.possibleCausesJson),
                    redFlags = decodeStringList(entity.redFlagsJson),
                    recommendedSpecialist = entity.recommendedSpecialist,
                    selfCareAdvice = entity.selfCareAdvice,
                    createdAtMillis = entity.createdAtMillis
                )
            }
        }

    suspend fun toggleBookmark(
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
        return try {
            if (currentlyBookmarked) {
                dao.deleteBookmarkById(docId)
            } else {
                dao.insertBookmark(
                    BookmarkEntity(
                        id = docId,
                        targetId = targetId.take(100),
                        itemType = type.name,
                        titleFa = titleFa.trim().take(120).ifBlank { "مورد نشان‌شده" },
                        subtitleLatin = subtitleLatin.trim().take(120),
                        categoryFa = categoryFa.trim().take(60).ifBlank { "عمومی" },
                        createdAtMillis = System.currentTimeMillis()
                    )
                )
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun addReminder(
        drugNameFa: String,
        latinName: String,
        dosageNote: String,
        hour: Int,
        minute: Int,
        frequencyLabel: String
    ): Result<MedicationReminder> {
        return try {
            val cleanName = drugNameFa.trim().take(100)
            val cleanDosage = dosageNote.trim().take(120)
            val cleanFreq = frequencyLabel.trim().take(60)
            require(cleanName.isNotEmpty()) { "نام دارو الزامی است." }
            require(cleanDosage.isNotEmpty()) { "مقدار یا دستور مصرف الزامی است." }
            require(cleanFreq.isNotEmpty()) { "تکرار مصرف الزامی است." }
            require(hour in 0..23 && minute in 0..59) { "زمان انتخابی معتبر نیست." }

            val now = System.currentTimeMillis()
            val id = UUID.randomUUID().toString()
            val cleanLatin = latinName.trim().take(100)
            val entity = ReminderEntity(
                id = id,
                drugNameFa = cleanName,
                latinName = cleanLatin,
                dosageNote = cleanDosage,
                hour = hour.toLong(),
                minute = minute.toLong(),
                frequencyLabel = cleanFreq,
                enabled = true,
                createdAtMillis = now,
                updatedAtMillis = now
            )
            dao.insertReminder(entity)
            Result.success(
                MedicationReminder(
                    id = id,
                    drugNameFa = cleanName,
                    latinName = cleanLatin,
                    dosageNote = cleanDosage,
                    hour = hour.toLong(),
                    minute = minute.toLong(),
                    frequencyLabel = cleanFreq,
                    enabled = true,
                    createdAtMillis = now,
                    updatedAtMillis = now
                )
            )
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun toggleReminderEnabled(reminderId: String, enabled: Boolean): Result<Unit> {
        return try {
            require(reminderId.isNotBlank()) { "شناسه یادآور نامعتبر است." }
            dao.updateReminderEnabled(
                id = reminderId,
                enabled = enabled,
                updatedAtMillis = System.currentTimeMillis()
            )
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun deleteReminder(reminderId: String): Result<Unit> {
        return try {
            require(reminderId.isNotBlank()) { "شناسه یادآور نامعتبر است." }
            dao.deleteReminderById(reminderId)
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun saveSymptomLog(
        symptomsSummary: String,
        result: AiTriageResult
    ): Result<Unit> {
        return try {
            val cleanSummary = symptomsSummary.trim().take(600)
            require(cleanSummary.isNotEmpty()) { "خلاصه علایم نباید خالی باشد." }
            val causes = result.possibleCauses.map { it.trim() }.filter { it.isNotEmpty() }.take(10)
            val flags = result.redFlags.map { it.trim() }.filter { it.isNotEmpty() }.take(10)
            dao.insertSymptomLog(
                SymptomLogEntity(
                    id = UUID.randomUUID().toString(),
                    symptomsSummary = cleanSummary,
                    urgencyLevel = result.urgencyLevel.name,
                    urgencyLabelFa = result.urgencyLabelFa.trim().take(80).ifBlank { result.urgencyLevel.labelFa },
                    possibleCausesJson = encodeStringList(causes),
                    redFlagsJson = encodeStringList(flags),
                    recommendedSpecialist = result.recommendedSpecialist.trim().take(100).ifBlank { "پزشک عمومی یا داخلی" },
                    selfCareAdvice = result.selfCareAdvice.trim().take(800),
                    createdAtMillis = System.currentTimeMillis()
                )
            )
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun deleteSymptomLog(logId: String): Result<Unit> {
        return try {
            require(logId.isNotBlank()) { "شناسه سابقه نامعتبر است." }
            dao.deleteSymptomLogById(logId)
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    private fun encodeStringList(items: List<String>): String {
        val array = JSONArray()
        items.forEach { array.put(it) }
        return array.toString()
    }

    private fun decodeStringList(rawJson: String): List<String> = try {
        val array = JSONArray(rawJson)
        (0 until array.length()).mapNotNull { idx ->
            array.optString(idx).takeIf { it.isNotBlank() }
        }
    } catch (_: Exception) {
        emptyList()
    }
}
