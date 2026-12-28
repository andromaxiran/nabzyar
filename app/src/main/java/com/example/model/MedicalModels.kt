package com.example.model

enum class BodySystem(val labelFa: String) {
    ALL("همه"),
    RESPIRATORY("تنفسی و ENT"),
    DIGESTIVE("گوارشی"),
    CARDIOVASCULAR("قلبی و فشار"),
    ENDOCRINE("غدد و متابولیسم"),
    NEUROLOGICAL("عصبی و روان"),
    MUSCULOSKELETAL("مفاصل و استخوان"),
    DERMATOLOGY("پوست و آلرژی"),
    URO_GYN("کلیه، ادرار و زنان"),
    EYE_ORAL("چشم و دهان"),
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
    ANALGESIC("مسکن و ضدالتهاب"),
    ANTIBIOTIC("آنتی‌بیوتیک و ضدمیکروب"),
    GASTRO("گوارش"),
    CARDIO("قلبی و فشار"),
    METABOLIC("دیابت و غدد"),
    ALLERGY_RESP("آلرژی و تنفسی"),
    NEURO_PSYCH("اعصاب و روان"),
    VITAMIN_SUPP("ویتامین و مکمل"),
    DERM_EYE("پوست، چشم و گوش"),
    URO_GYN("اورولوژی و زنان")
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
    val keyInteractionsFa: List<String>,
    val isHighRisk: Boolean = false,
    val highRiskReasonFa: String? = null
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
