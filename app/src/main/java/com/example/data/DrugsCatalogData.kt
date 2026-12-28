package com.example.data

import com.example.data.drugs.allergyAndRespDrugs
import com.example.data.drugs.analgesicDrugs
import com.example.data.drugs.antibioticDrugs
import com.example.data.drugs.cardioDrugs
import com.example.data.drugs.drugInteractionsList
import com.example.data.drugs.gastroDrugs
import com.example.data.drugs.highRiskDrugReasonsFa
import com.example.data.drugs.metabolicDrugs
import com.example.data.drugs.neuroPsychDrugs
import com.example.data.drugs.supplementsAndOtherDrugs
import com.example.model.DrugInfo
import com.example.model.DrugInteractionRecord

internal object DrugsCatalogData {
    val drugs: List<DrugInfo> = buildList {
        addAll(analgesicDrugs)
        addAll(antibioticDrugs)
        addAll(cardioDrugs)
        addAll(metabolicDrugs)
        addAll(gastroDrugs)
        addAll(allergyAndRespDrugs)
        addAll(neuroPsychDrugs)
        addAll(supplementsAndOtherDrugs)
    }.map { drug ->
        val reason = highRiskDrugReasonsFa[drug.id]
        if (reason != null) {
            drug.copy(isHighRisk = true, highRiskReasonFa = reason)
        } else {
            drug
        }
    }

    val interactions: List<DrugInteractionRecord> = drugInteractionsList
}
