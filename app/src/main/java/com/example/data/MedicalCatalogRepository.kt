package com.example.data

import com.example.model.BodySystem
import com.example.model.DiseaseCondition
import com.example.model.DrugCategory
import com.example.model.DrugInfo
import com.example.model.ResolvedInteraction

class MedicalCatalogRepository {

    fun getAllConditions(): List<DiseaseCondition> = SymptomsCatalogData.conditions

    fun getAllDrugs(): List<DrugInfo> = DrugsCatalogData.drugs

    fun getConditionById(id: String): DiseaseCondition? =
        SymptomsCatalogData.conditions.firstOrNull { it.id == id }

    fun getDrugById(id: String): DrugInfo? =
        DrugsCatalogData.drugs.firstOrNull { it.id == id }

    fun filterConditions(query: String, system: BodySystem): List<DiseaseCondition> {
        val trimmed = query.trim().lowercase()
        return SymptomsCatalogData.conditions.filter { condition ->
            val matchesCategory = system == BodySystem.ALL || condition.system == system
            val matchesQuery = trimmed.isEmpty() ||
                condition.nameFa.lowercase().contains(trimmed) ||
                condition.latinName.lowercase().contains(trimmed) ||
                condition.shortSummaryFa.lowercase().contains(trimmed) ||
                condition.commonSymptoms.any { it.lowercase().contains(trimmed) }
            matchesCategory && matchesQuery
        }
    }

    fun filterDrugs(
        query: String,
        category: DrugCategory,
        onlyHighRisk: Boolean = false
    ): List<DrugInfo> {
        val trimmed = query.trim().lowercase()
        return DrugsCatalogData.drugs.filter { drug ->
            val matchesRisk = !onlyHighRisk || drug.isHighRisk
            val matchesCategory = category == DrugCategory.ALL || drug.category == category
            val matchesQuery = trimmed.isEmpty() ||
                drug.nameFa.lowercase().contains(trimmed) ||
                drug.latinName.lowercase().contains(trimmed) ||
                drug.brandExamplesFa.lowercase().contains(trimmed) ||
                drug.indicationsFa.lowercase().contains(trimmed)
            matchesRisk && matchesCategory && matchesQuery
        }
    }

    fun findInteractions(selectedDrugIds: Set<String>): List<ResolvedInteraction> {
        if (selectedDrugIds.size < 2) return emptyList()
        val drugMap = DrugsCatalogData.drugs.associateBy { it.id }
        return DrugsCatalogData.interactions.mapNotNull { record ->
            if (record.drugIdA in selectedDrugIds && record.drugIdB in selectedDrugIds) {
                val drugA = drugMap[record.drugIdA]
                val drugB = drugMap[record.drugIdB]
                if (drugA != null && drugB != null) {
                    ResolvedInteraction(
                        drugA = drugA,
                        drugB = drugB,
                        severity = record.severity,
                        summaryFa = record.summaryFa,
                        recommendationFa = record.recommendationFa
                    )
                } else null
            } else null
        }.sortedByDescending { it.severity.ordinal }
    }
}
