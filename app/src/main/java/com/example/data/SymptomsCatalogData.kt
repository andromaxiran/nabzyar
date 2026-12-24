package com.example.data

import com.example.data.conditions.cardioConditions
import com.example.data.conditions.dermatologyConditions
import com.example.data.conditions.digestiveConditions
import com.example.data.conditions.endocrineConditions
import com.example.data.conditions.eyeAndOralConditions
import com.example.data.conditions.generalInfectiousConditions
import com.example.data.conditions.musculoskeletalConditions
import com.example.data.conditions.neuroPsychConditions
import com.example.data.conditions.respiratoryConditions
import com.example.data.conditions.uroGynConditions
import com.example.model.DiseaseCondition

internal object SymptomsCatalogData {
    val conditions: List<DiseaseCondition> = buildList {
        addAll(respiratoryConditions)
        addAll(digestiveConditions)
        addAll(cardioConditions)
        addAll(endocrineConditions)
        addAll(neuroPsychConditions)
        addAll(musculoskeletalConditions)
        addAll(dermatologyConditions)
        addAll(uroGynConditions)
        addAll(eyeAndOralConditions)
        addAll(generalInfectiousConditions)
    }
}
