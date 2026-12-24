package com.example.model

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

data class BookmarkItem(
    val id: String = "",
    val targetId: String = "",
    val itemType: String = BookmarkType.DRUG.name,
    val titleFa: String = "",
    val subtitleLatin: String = "",
    val categoryFa: String = "",
    val createdAtMillis: Long = 0L
)

data class MedicationReminder(
    val id: String = "",
    val drugNameFa: String = "",
    val latinName: String = "",
    val dosageNote: String = "",
    val hour: Long = 8L,
    val minute: Long = 0L,
    val frequencyLabel: String = "",
    val enabled: Boolean = true,
    val createdAtMillis: Long = 0L,
    val updatedAtMillis: Long = 0L
)

data class SymptomLog(
    val id: String = "",
    val symptomsSummary: String = "",
    val urgencyLevel: String = UrgencyLevel.SOON.name,
    val urgencyLabelFa: String = "",
    val possibleCauses: List<String> = emptyList(),
    val redFlags: List<String> = emptyList(),
    val recommendedSpecialist: String = "",
    val selfCareAdvice: String = "",
    val createdAtMillis: Long = 0L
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
