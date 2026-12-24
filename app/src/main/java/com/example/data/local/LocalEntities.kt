package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "bookmarks")
data class BookmarkEntity(
    @PrimaryKey val id: String,
    val targetId: String,
    val itemType: String,
    val titleFa: String,
    val subtitleLatin: String,
    val categoryFa: String,
    val createdAtMillis: Long
)

@Entity(tableName = "reminders")
data class ReminderEntity(
    @PrimaryKey val id: String,
    val drugNameFa: String,
    val latinName: String,
    val dosageNote: String,
    val hour: Long,
    val minute: Long,
    val frequencyLabel: String,
    val enabled: Boolean,
    val createdAtMillis: Long,
    val updatedAtMillis: Long
)

@Entity(tableName = "symptom_logs")
data class SymptomLogEntity(
    @PrimaryKey val id: String,
    val symptomsSummary: String,
    val urgencyLevel: String,
    val urgencyLabelFa: String,
    val possibleCausesJson: String,
    val redFlagsJson: String,
    val recommendedSpecialist: String,
    val selfCareAdvice: String,
    val createdAtMillis: Long
)
