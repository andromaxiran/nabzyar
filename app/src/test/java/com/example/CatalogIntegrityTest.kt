package com.example

import com.example.data.DrugsCatalogData
import com.example.data.MedicalCatalogRepository
import com.example.data.SymptomsCatalogData
import com.example.model.BodySystem
import com.example.model.DrugCategory
import com.example.model.InteractionSeverity
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class CatalogIntegrityTest {

    @Test
    fun `drug catalog contains at least 130 unique valid drugs across all categories`() {
        val drugs = DrugsCatalogData.drugs
        assertTrue("Expected at least 130 drugs, got ${drugs.size}", drugs.size >= 130)

        val ids = drugs.map { it.id }
        val duplicates = ids.groupingBy { it }.eachCount().filterValues { it > 1 }.keys
        assertTrue("Duplicate drug IDs found: $duplicates", duplicates.isEmpty())

        drugs.forEach { drug ->
            assertTrue("Blank id", drug.id.isNotBlank())
            assertTrue("Blank nameFa for ${drug.id}", drug.nameFa.isNotBlank())
            assertTrue("Blank latinName for ${drug.id}", drug.latinName.isNotBlank())
            assertTrue("Blank indicationsFa for ${drug.id}", drug.indicationsFa.isNotBlank())
            assertTrue("Blank dosageFa for ${drug.id}", drug.dosageFa.isNotBlank())
            assertTrue("Blank contraindicationsFa for ${drug.id}", drug.contraindicationsFa.isNotBlank())
            assertTrue("Blank pregnancyCategoryFa for ${drug.id}", drug.pregnancyCategoryFa.isNotBlank())
            assertFalse("Drug ${drug.id} uses ALL category", drug.category == DrugCategory.ALL)
            assertTrue("Empty commonSideEffects for ${drug.id}", drug.commonSideEffects.isNotEmpty())
            assertTrue("Empty seriousSideEffects for ${drug.id}", drug.seriousSideEffects.isNotEmpty())
            assertTrue("Empty keyInteractionsFa for ${drug.id}", drug.keyInteractionsFa.isNotEmpty())
        }

        val usedCategories = drugs.map { it.category }.toSet()
        val expectedCategories = DrugCategory.entries.filter { it != DrugCategory.ALL }.toSet()
        assertEquals(
            "All non-ALL drug categories should have entries",
            expectedCategories,
            usedCategories
        )
    }

    @Test
    fun `all drug interactions reference existing drugs without duplicates`() {
        val drugIds = DrugsCatalogData.drugs.map { it.id }.toSet()
        val interactions = DrugsCatalogData.interactions
        assertTrue("Expected at least 60 interactions, got ${interactions.size}", interactions.size >= 60)

        val seenPairs = mutableSetOf<Set<String>>()
        interactions.forEach { record ->
            assertTrue("Unknown drugIdA: ${record.drugIdA}", record.drugIdA in drugIds)
            assertTrue("Unknown drugIdB: ${record.drugIdB}", record.drugIdB in drugIds)
            assertFalse("Self interaction on ${record.drugIdA}", record.drugIdA == record.drugIdB)
            assertTrue("Blank summaryFa for ${record.drugIdA}-${record.drugIdB}", record.summaryFa.isNotBlank())
            assertTrue("Blank recommendationFa for ${record.drugIdA}-${record.drugIdB}", record.recommendationFa.isNotBlank())

            val pair = setOf(record.drugIdA, record.drugIdB)
            assertTrue("Duplicate interaction pair: $pair", seenPairs.add(pair))
        }
    }

    @Test
    fun `disease catalog contains at least 80 unique valid conditions across all systems`() {
        val conditions = SymptomsCatalogData.conditions
        assertTrue("Expected at least 80 conditions, got ${conditions.size}", conditions.size >= 80)

        val ids = conditions.map { it.id }
        val duplicates = ids.groupingBy { it }.eachCount().filterValues { it > 1 }.keys
        assertTrue("Duplicate condition IDs found: $duplicates", duplicates.isEmpty())

        val usedSystems = conditions.map { it.system }.toSet()
        val expectedSystems = BodySystem.entries.filter { it != BodySystem.ALL }.toSet()
        assertEquals(
            "All non-ALL body systems should have entries",
            expectedSystems,
            usedSystems
        )

        val drugIds = DrugsCatalogData.drugs.map { it.id }.toSet()
        conditions.forEach { condition ->
            assertTrue("Blank id", condition.id.isNotBlank())
            assertTrue("Blank nameFa for ${condition.id}", condition.nameFa.isNotBlank())
            assertTrue("Blank latinName for ${condition.id}", condition.latinName.isNotBlank())
            assertTrue("Blank summary for ${condition.id}", condition.shortSummaryFa.isNotBlank())
            assertTrue("Blank specialist for ${condition.id}", condition.recommendedSpecialistFa.isNotBlank())
            assertTrue("Empty symptoms for ${condition.id}", condition.commonSymptoms.isNotEmpty())
            assertTrue("Empty causes for ${condition.id}", condition.possibleCauses.isNotEmpty())
            assertTrue("Empty selfCareTips for ${condition.id}", condition.selfCareTips.isNotEmpty())
            assertTrue("Empty redFlags for ${condition.id}", condition.redFlags.isNotEmpty())
            assertFalse("Condition ${condition.id} uses ALL system", condition.system == BodySystem.ALL)

            val related = condition.relatedDrugIds
            if (condition.id != "appendicitis") {
                assertTrue(
                    "Condition ${condition.id} should reference at least one drug",
                    related.isNotEmpty()
                )
            }
            assertEquals(
                "Duplicate relatedDrugIds in ${condition.id}",
                related.size,
                related.toSet().size
            )
            related.forEach { drugId ->
                assertTrue(
                    "Condition ${condition.id} references unknown drug '$drugId'",
                    drugId in drugIds
                )
            }
        }
    }

    @Test
    fun `repository finds major clinical interactions accurately`() {
        val repo = MedicalCatalogRepository()

        val nitratePde5 = repo.findInteractions(setOf("sildenafil", "nitroglycerin"))
        assertEquals(1, nitratePde5.size)
        assertEquals(InteractionSeverity.SEVERE, nitratePde5.first().severity)

        val ppiClopidogrel = repo.findInteractions(setOf("omeprazole", "clopidogrel"))
        assertEquals(1, ppiClopidogrel.size)
        assertEquals(InteractionSeverity.MODERATE, ppiClopidogrel.first().severity)

        val thyroidIron = repo.findInteractions(setOf("levothyroxine", "ferrous_sulfate"))
        assertEquals(1, thyroidIron.size)

        val multi = repo.findInteractions(setOf("warfarin", "ibuprofen", "aspirin", "ciprofloxacin"))
        assertTrue(multi.size >= 3)
        assertEquals(InteractionSeverity.SEVERE, multi.first().severity)

        val byBrand = repo.filterDrugs("آملو", DrugCategory.CARDIO)
        assertTrue(byBrand.any { it.id == "amlodipine" })
    }

    @Test
    fun `high risk drug classification and filter are valid and complete`() {
        val repo = MedicalCatalogRepository()
        val highRisk = repo.filterDrugs("", DrugCategory.ALL, onlyHighRisk = true)
        assertEquals(42, highRisk.size)
        assertTrue(highRisk.all { it.isHighRisk && !it.highRiskReasonFa.isNullOrBlank() })

        val highRiskIds = highRisk.map { it.id }.toSet()
        listOf("warfarin", "digoxin", "insulin_glargine", "tramadol", "alprazolam", "prednisolone", "colchicine", "sildenafil", "lamotrigine").forEach { id ->
            assertTrue("Expected $id to be flagged as high risk", id in highRiskIds)
        }
        assertFalse("Expected acetaminophen not to be flagged as high risk", "acetaminophen" in highRiskIds)
    }
}
