package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.Healing
import androidx.compose.material.icons.outlined.LocalHospital
import androidx.compose.material.icons.outlined.MedicalInformation
import androidx.compose.material.icons.outlined.Medication
import androidx.compose.material.icons.outlined.SearchOff
import androidx.compose.material.icons.outlined.WarningAmber
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.BodySystem
import com.example.model.DiseaseCondition
import com.example.model.DrugInfo
import com.example.ui.components.EmptyStatePanel
import com.example.ui.components.LatinScientificBadge
import com.example.ui.components.MedicalDisclaimerBanner
import com.example.ui.components.NabzYarSearchBar
import com.example.ui.components.SectionDetailCard

@Composable
fun SymptomsExplorerScreen(
    query: String,
    selectedSystem: BodySystem,
    conditions: List<DiseaseCondition>,
    bookmarkedIds: Set<String>,
    onQueryChange: (String) -> Unit,
    onSelectSystem: (BodySystem) -> Unit,
    onConditionClick: (DiseaseCondition) -> Unit,
    onToggleBookmark: (DiseaseCondition, Boolean) -> Unit,
    onOpenAiTriage: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        Spacer(modifier = Modifier.height(8.dp))
        NabzYarSearchBar(
            query = query,
            onQueryChange = onQueryChange,
            placeholder = stringResource(R.string.search_symptoms_hint),
            testTag = "symptoms_search_input"
        )
        Spacer(modifier = Modifier.height(10.dp))
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = PaddingValues(vertical = 2.dp)
        ) {
            items(BodySystem.entries) { system ->
                val selected = system == selectedSystem
                FilterChip(
                    selected = selected,
                    onClick = { onSelectSystem(system) },
                    label = { Text(system.labelFa) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                        selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                )
            }
        }
        Spacer(modifier = Modifier.height(10.dp))
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(bottom = 24.dp)
        ) {
            item {
                AiTriageBannerCard(onClick = onOpenAiTriage)
            }
            item {
                MedicalDisclaimerBanner()
            }
            if (conditions.isNotEmpty()) {
                item {
                    Text(
                        text = "نمایش ${conditions.size} بیماری در راهنمای آفلاین",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier
                            .padding(horizontal = 4.dp)
                            .testTag("conditions_count_label")
                    )
                }
            }
            if (conditions.isEmpty()) {
                item {
                    EmptyStatePanel(
                        icon = Icons.Outlined.SearchOff,
                        title = "موردی یافت نشد",
                        subtitle = "عبارت دیگری جستجو کنید یا از دستیار هوشمند بررسی علایم کمک بگیرید."
                    )
                }
            } else {
                items(conditions, key = { it.id }) { condition ->
                    val isBookmarked = condition.id in bookmarkedIds
                    ConditionCard(
                        condition = condition,
                        isBookmarked = isBookmarked,
                        onClick = { onConditionClick(condition) },
                        onToggleBookmark = { onToggleBookmark(condition, isBookmarked) }
                    )
                }
            }
        }
    }
}

@Composable
private fun AiTriageBannerCard(onClick: () -> Unit) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("quick_ai_triage_card")
            .clickable(onClick = onClick),
        color = MaterialTheme.colorScheme.primaryContainer,
        shape = RoundedCornerShape(20.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.25f))
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                color = MaterialTheme.colorScheme.primary,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.size(46.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Outlined.AutoAwesome,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onPrimary,
                        modifier = Modifier.size(24.dp)
                    )
                }
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "چند علامت هم‌زمان دارید؟",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
                Text(
                    text = "تحلیل هوشمند علایم، سطح فوریت و علایم هشدار مراجعه به پزشک",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.85f)
                )
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ConditionCard(
    condition: DiseaseCondition,
    isBookmarked: Boolean,
    onClick: () -> Unit,
    onToggleBookmark: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("condition_card_${condition.id}")
            .clickable(onClick = onClick),
        color = MaterialTheme.colorScheme.surface,
        shape = RoundedCornerShape(18.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        tonalElevation = 1.dp
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = condition.nameFa,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            color = MaterialTheme.colorScheme.secondaryContainer,
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text(
                                text = condition.system.labelFa,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSecondaryContainer,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                        LatinScientificBadge(latinText = condition.latinName)
                    }
                }
                IconButton(onClick = onToggleBookmark) {
                    Icon(
                        imageVector = if (isBookmarked) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
                        contentDescription = stringResource(
                            if (isBookmarked) R.string.remove_bookmark_cd else R.string.bookmark_cd
                        ),
                        tint = if (isBookmarked) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(22.dp)
                    )
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = condition.shortSummaryFa,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(10.dp))
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                condition.commonSymptoms.take(3).forEach { symptom ->
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(
                            text = symptom,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(10.dp))
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Icon(
                    imageVector = Icons.Outlined.WarningAmber,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.tertiary,
                    modifier = Modifier.size(16.dp)
                )
                Text(
                    text = "${condition.redFlags.size} علامت هشدار مراجعه فوری • ${condition.recommendedSpecialistFa}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.tertiary
                )
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ConditionDetailScreen(
    condition: DiseaseCondition,
    relatedDrugs: List<DrugInfo>,
    isBookmarked: Boolean,
    onToggleBookmark: () -> Unit,
    onOpenDrug: (DrugInfo) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler(onBack = onBack)

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 12.dp)
            .widthIn(max = 680.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1f)
            ) {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier.testTag("condition_detail_back_button")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Outlined.ArrowBack,
                        contentDescription = stringResource(R.string.back_cd)
                    )
                }
                Column {
                    Text(
                        text = condition.nameFa,
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    LatinScientificBadge(latinText = condition.latinName)
                }
            }
            IconButton(
                onClick = onToggleBookmark,
                modifier = Modifier.testTag("condition_detail_bookmark_button")
            ) {
                Icon(
                    imageVector = if (isBookmarked) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
                    contentDescription = stringResource(
                        if (isBookmarked) R.string.remove_bookmark_cd else R.string.bookmark_cd
                    ),
                    tint = if (isBookmarked) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        Text(
            text = condition.shortSummaryFa,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        SectionDetailCard(
            title = stringResource(R.string.section_red_flags),
            icon = Icons.Outlined.WarningAmber,
            containerColor = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.72f),
            accentColor = MaterialTheme.colorScheme.onTertiaryContainer,
            borderColor = MaterialTheme.colorScheme.tertiary.copy(alpha = 0.35f)
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                condition.redFlags.forEach { flag ->
                    Text(
                        text = "• $flag",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onTertiaryContainer
                    )
                }
            }
        }

        SectionDetailCard(
            title = stringResource(R.string.section_specialist),
            icon = Icons.Outlined.LocalHospital,
            containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
            accentColor = MaterialTheme.colorScheme.onPrimaryContainer
        ) {
            Text(
                text = condition.recommendedSpecialistFa,
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
        }

        SectionDetailCard(
            title = stringResource(R.string.section_common_symptoms),
            icon = Icons.Outlined.MedicalInformation
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                condition.commonSymptoms.forEach { symptom ->
                    Text(text = "• $symptom", style = MaterialTheme.typography.bodyMedium)
                }
            }
        }

        SectionDetailCard(
            title = stringResource(R.string.section_possible_causes),
            icon = Icons.Outlined.Healing
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                condition.possibleCauses.forEach { cause ->
                    Text(text = "• $cause", style = MaterialTheme.typography.bodyMedium)
                }
            }
        }

        SectionDetailCard(
            title = stringResource(R.string.section_self_care),
            icon = Icons.Outlined.CheckCircle
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                condition.selfCareTips.forEach { tip ->
                    Text(text = "• $tip", style = MaterialTheme.typography.bodyMedium)
                }
            }
        }

        if (relatedDrugs.isNotEmpty()) {
            SectionDetailCard(
                title = "داروهای مرتبط جهت مطالعه علمی",
                icon = Icons.Outlined.Medication
            ) {
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    relatedDrugs.forEach { drug ->
                        AssistChip(
                            onClick = { onOpenDrug(drug) },
                            label = { Text("${drug.nameFa} (${drug.latinName})") },
                            colors = AssistChipDefaults.assistChipColors(
                                containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f)
                            )
                        )
                    }
                }
            }
        }

        MedicalDisclaimerBanner(isEmergencyEmphasis = true)
        Spacer(modifier = Modifier.height(16.dp))
    }
}
