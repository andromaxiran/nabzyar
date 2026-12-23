package com.example.model

import androidx.annotation.Keep
import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.IgnoreExtraProperties
import com.google.firebase.firestore.ServerTimestamp

enum class BookmarkType {
    DRUG,
    CONDITION;

    companion object {
        fun fromRaw(raw: String?): BookmarkType =
            entries.firstOrNull { it.name == raw } ?: DRUG
    }
}

enum class UrgencyLevel(val labelFa: String) {
    ROUTINE("مراقبت خانگی و پایش"),
    SOON("ویزیت پزشک در ۲۴ تا ۴۸ ساعت"),
    URGENT("مراجعه فوری به اورژانس");

    companion object {
        fun fromRaw(raw: String?): UrgencyLevel =
            entries.firstOrNull { it.name == raw } ?: SOON
    }
}

@Keep
@IgnoreExtraProperties
data class BookmarkItem(
    @DocumentId val id: String = "",
    val userId: String = "",
    val targetId: String = "",
    val itemType: String = BookmarkType.DRUG.name,
    val titleFa: String = "",
    val subtitleLatin: String = "",
    val categoryFa: String = "",
    @ServerTimestamp val createdAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class MedicationReminder(
    @DocumentId val id: String = "",
    val userId: String = "",
    val drugNameFa: String = "",
    val latinName: String = "",
    val dosageNote: String = "",
    val hour: Long = 8L,
    val minute: Long = 0L,
    val frequencyLabel: String = "",
    val enabled: Boolean = true,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class SymptomLog(
    @DocumentId val id: String = "",
    val userId: String = "",
    val symptomsSummary: String = "",
    val urgencyLevel: String = UrgencyLevel.SOON.name,
    val urgencyLabelFa: String = "",
    val possibleCauses: List<String> = emptyList(),
    val redFlags: List<String> = emptyList(),
    val recommendedSpecialist: String = "",
    val selfCareAdvice: String = "",
    @ServerTimestamp val createdAt: Timestamp? = null
)

data class AiTriageResult(
    val urgencyLevel: UrgencyLevel,
    val urgencyLabelFa: String,
    val possibleCauses: List<String>,
    val redFlags: List<String>,
    val doctorQuestions: List<String>,
    val recommendedSpecialist: String,
    val selfCareAdvice: String
)

data class ChatTurn(
    val id: String,
    val isUser: Boolean,
    val text: String
)
