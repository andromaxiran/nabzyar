package com.example.model

enum class BodySystem(val labelFa: String) {
    ALL("همه"),
    RESPIRATORY("تنفسی"),
    DIGESTIVE("گوارشی"),
    CARDIOVASCULAR("قلبی و فشار"),
    NEUROLOGICAL("عصبی و سر"),
    DERMATOLOGY("پوست و آلرژی"),
    GENERAL_INFECTIOUS("عمومی و عفونی")
}

data class DiseaseCondition(
    val id: String,
    val nameFa: String,
    val latinName: String,
    val system: BodySystem,
    val shortSummaryFa: String,
    val commonSymptoms: List<String>,
    val possibleCauses: List<String>,
    val selfCareTips: List<String>,
    val redFlags: List<String>,
    val recommendedSpecialistFa: String,
    val relatedDrugIds: List<String>
)

enum class DrugCategory(val labelFa: String) {
    ALL("همه"),
    ANALGESIC("مسکن و تب‌بر"),
    ANTIBIOTIC("آنتی‌بیوتیک"),
    GASTRO("گوارش"),
    CARDIO("قلبی و فشار"),
    METABOLIC("دیابت و غدد"),
    ALLERGY_RESP("آلرژی و تنفسی"),
    NEURO_PSYCH("اعصاب")
}

data class DrugInfo(
    val id: String,
    val nameFa: String,
    val latinName: String,
    val brandExamplesFa: String,
    val category: DrugCategory,
    val indicationsFa: String,
    val dosageFa: String,
    val commonSideEffects: List<String>,
    val seriousSideEffects: List<String>,
    val contraindicationsFa: String,
    val pregnancyCategoryFa: String,
    val keyInteractionsFa: List<String>
)

enum class InteractionSeverity(val labelFa: String) {
    MILD("خفیف — پایش معمولی"),
    MODERATE("متوسط — احتیاط و تنظیم دوز"),
    SEVERE("شدید — پرهیز یا جایگزینی فوری")
}

data class DrugInteractionRecord(
    val drugIdA: String,
    val drugIdB: String,
    val severity: InteractionSeverity,
    val summaryFa: String,
    val recommendationFa: String
)

data class ResolvedInteraction(
    val drugA: DrugInfo,
    val drugB: DrugInfo,
    val severity: InteractionSeverity,
    val summaryFa: String,
    val recommendationFa: String
)
