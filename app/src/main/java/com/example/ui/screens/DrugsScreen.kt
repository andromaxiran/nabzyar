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
import androidx.compose.material.icons.outlined.AlarmAdd
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.CompareArrows
import androidx.compose.material.icons.outlined.ErrorOutline
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Medication
import androidx.compose.material.icons.outlined.PregnantWoman
import androidx.compose.material.icons.outlined.ReportProblem
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material.icons.outlined.SearchOff
import androidx.compose.material.icons.outlined.WarningAmber
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.DrugCategory
import com.example.model.DrugInfo
import com.example.model.InteractionSeverity
import com.example.model.ResolvedInteraction
import com.example.ui.components.EmptyStatePanel
import com.example.ui.components.LatinScientificBadge
import com.example.ui.components.MedicalDisclaimerBanner
import com.example.ui.components.NabzYarSearchBar
import com.example.ui.components.SectionDetailCard
import com.example.ui.theme.AmberCaution
import com.example.ui.theme.AmberCautionContainer
import com.example.ui.theme.AmberOnCautionContainer
import com.example.viewmodel.AiInteractionUiState

@Composable
fun DrugsExplorerScreen(
    query: String,
    selectedCategory: DrugCategory,
    onlyHighRisk: Boolean,
    highRiskCount: Int,
    drugs: List<DrugInfo>,
    bookmarkedIds: Set<String>,
    onQueryChange: (String) -> Unit,
    onSelectCategory: (DrugCategory) -> Unit,
    onToggleHighRisk: () -> Unit,
    onDrugClick: (DrugInfo) -> Unit,
    onToggleBookmark: (DrugInfo, Boolean) -> Unit,
    onOpenInteractionChecker: () -> Unit,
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
            placeholder = stringResource(R.string.search_drugs_hint),
            testTag = "drugs_search_input"
        )
        Spacer(modifier = Modifier.height(10.dp))
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = PaddingValues(vertical = 2.dp)
        ) {
            item {
                FilterChip(
                    selected = onlyHighRisk,
                    onClick = onToggleHighRisk,
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Outlined.WarningAmber,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                    },
                    label = { Text("حساس و پرخطر ($highRiskCount)") },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = MaterialTheme.colorScheme.tertiaryContainer,
                        selectedLabelColor = MaterialTheme.colorScheme.onTertiaryContainer,
                        selectedLeadingIconColor = MaterialTheme.colorScheme.tertiary
                    ),
                    modifier = Modifier.testTag("high_risk_filter_chip")
                )
            }
            items(DrugCategory.entries) { category ->
                FilterChip(
                    selected = category == selectedCategory,
                    onClick = { onSelectCategory(category) },
                    label = { Text(category.labelFa) },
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
                InteractionCheckerLaunchCard(onClick = onOpenInteractionChecker)
            }
            item {
                MedicalDisclaimerBanner()
            }
            if (drugs.isNotEmpty()) {
                item {
                    Text(
                        text = "نمایش ${drugs.size} دارو در بانک آفلاین",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier
                            .padding(horizontal = 4.dp)
                            .testTag("drugs_count_label")
                    )
                }
            }
            if (drugs.isEmpty()) {
                item {
                    EmptyStatePanel(
                        icon = Icons.Outlined.SearchOff,
                        title = "دارویی یافت نشد",
                        subtitle = "نام فارسی یا نام علمی لاتین دارو را با املای دیگر جستجو کنید."
                    )
                }
            } else {
                items(drugs, key = { it.id }) { drug ->
                    val isBookmarked = drug.id in bookmarkedIds
                    DrugListCard(
                        drug = drug,
                        isBookmarked = isBookmarked,
                        onClick = { onDrugClick(drug) },
                        onToggleBookmark = { onToggleBookmark(drug, isBookmarked) }
                    )
                }
            }
        }
    }
}

@Composable
private fun InteractionCheckerLaunchCard(onClick: () -> Unit) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("open_interaction_checker_card")
            .clickable(onClick = onClick),
        color = MaterialTheme.colorScheme.secondaryContainer,
        shape = RoundedCornerShape(20.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.2f))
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
                        imageVector = Icons.Outlined.CompareArrows,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onPrimary,
                        modifier = Modifier.size(24.dp)
                    )
                }
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = stringResource(R.string.interaction_checker_title),
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSecondaryContainer
                )
                Text(
                    text = "بررسی آفلاین تداخلات دارویی + تحلیل هوشمند",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.85f)
                )
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun DrugListCard(
    drug: DrugInfo,
    isBookmarked: Boolean,
    onClick: () -> Unit,
    onToggleBookmark: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("drug_card_${drug.id}")
            .clickable(onClick = onClick),
        color = MaterialTheme.colorScheme.surface,
        shape = RoundedCornerShape(18.dp),
        border = BorderStroke(
            width = 1.dp,
            color = if (drug.isHighRisk) {
                MaterialTheme.colorScheme.tertiary.copy(alpha = 0.45f)
            } else {
                MaterialTheme.colorScheme.outlineVariant
            }
        ),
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
                        text = drug.nameFa,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        LatinScientificBadge(latinText = drug.latinName)
                        Surface(
                            color = MaterialTheme.colorScheme.surfaceVariant,
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text(
                                text = drug.category.labelFa,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                        if (drug.isHighRisk) {
                            Surface(
                                color = MaterialTheme.colorScheme.tertiaryContainer,
                                shape = RoundedCornerShape(8.dp),
                                modifier = Modifier.testTag("high_risk_badge_${drug.id}")
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Outlined.WarningAmber,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.tertiary,
                                        modifier = Modifier.size(13.dp)
                                    )
                                    Text(
                                        text = "زیر نظر پزشک",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onTertiaryContainer
                                    )
                                }
                            }
                        }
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
                text = drug.indicationsFa,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = "نام‌های تجاری رایج: ${drug.brandExamplesFa}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@Composable
fun DrugDetailScreen(
    drug: DrugInfo,
    isBookmarked: Boolean,
    onToggleBookmark: () -> Unit,
    onCreateReminderForDrug: (DrugInfo) -> Unit,
    onOpenInteractionChecker: () -> Unit,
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
                    modifier = Modifier.testTag("drug_detail_back_button")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Outlined.ArrowBack,
                        contentDescription = stringResource(R.string.back_cd)
                    )
                }
                Column {
                    Text(
                        text = drug.nameFa,
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        LatinScientificBadge(latinText = drug.latinName)
                        Text(
                            text = drug.category.labelFa,
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
            IconButton(
                onClick = onToggleBookmark,
                modifier = Modifier.testTag("drug_detail_bookmark_button")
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

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Button(
                onClick = { onCreateReminderForDrug(drug) },
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp)
                    .testTag("drug_detail_add_reminder_button"),
                shape = RoundedCornerShape(14.dp)
            ) {
                Icon(
                    imageVector = Icons.Outlined.AlarmAdd,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text("ثبت یادآور مصرف")
            }
            OutlinedButton(
                onClick = onOpenInteractionChecker,
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp)
                    .testTag("drug_detail_check_interactions_button"),
                shape = RoundedCornerShape(14.dp)
            ) {
                Icon(
                    imageVector = Icons.Outlined.CompareArrows,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text("بررسی تداخل")
            }
        }

        if (drug.isHighRisk) {
            SectionDetailCard(
                title = "داروی حساس و پرخطر — مصرف فقط زیر نظر پزشک",
                icon = Icons.Outlined.WarningAmber,
                containerColor = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.78f),
                accentColor = MaterialTheme.colorScheme.onTertiaryContainer,
                borderColor = MaterialTheme.colorScheme.tertiary.copy(alpha = 0.5f)
            ) {
                Text(
                    text = drug.highRiskReasonFa
                        ?: "این دارو حساس است و باید تنها با تجویز و پایش مستقیم پزشک مصرف شود.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onTertiaryContainer,
                    modifier = Modifier.testTag("drug_detail_high_risk_banner")
                )
            }
        }

        SectionDetailCard(
            title = stringResource(R.string.section_indications),
            icon = Icons.Outlined.Medication
        ) {
            Text(text = drug.indicationsFa, style = MaterialTheme.typography.bodyMedium)
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = "نام‌های تجاری: ${drug.brandExamplesFa}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.primary
            )
        }

        SectionDetailCard(
            title = stringResource(R.string.section_dosage),
            icon = Icons.Outlined.Schedule,
            containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f),
            accentColor = MaterialTheme.colorScheme.onPrimaryContainer
        ) {
            Text(
                text = drug.dosageFa,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
        }

        SectionDetailCard(
            title = stringResource(R.string.section_side_effects),
            icon = Icons.Outlined.Info
        ) {
            Text(
                text = "عوارض شایع:",
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(4.dp))
            drug.commonSideEffects.forEach { effect ->
                Text(text = "• $effect", style = MaterialTheme.typography.bodyMedium)
            }
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = "عوارض جدی (نیازمند پیگیری فوری پزشکی):",
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.tertiary
            )
            Spacer(modifier = Modifier.height(4.dp))
            drug.seriousSideEffects.forEach { serious ->
                Text(
                    text = "• $serious",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.tertiary
                )
            }
        }

        SectionDetailCard(
            title = stringResource(R.string.section_contraindications),
            icon = Icons.Outlined.ReportProblem,
            containerColor = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.5f),
            accentColor = MaterialTheme.colorScheme.onTertiaryContainer,
            borderColor = MaterialTheme.colorScheme.tertiary.copy(alpha = 0.3f)
        ) {
            Text(
                text = drug.contraindicationsFa,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onTertiaryContainer
            )
            Spacer(modifier = Modifier.height(8.dp))
            Row(verticalAlignment = Alignment.Top) {
                Icon(
                    imageVector = Icons.Outlined.PregnantWoman,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onTertiaryContainer,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "بارداری و شیردهی: ${drug.pregnancyCategoryFa}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onTertiaryContainer
                )
            }
        }

        SectionDetailCard(
            title = stringResource(R.string.section_interactions),
            icon = Icons.Outlined.CompareArrows
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                drug.keyInteractionsFa.forEach { interaction ->
                    Text(text = "• $interaction", style = MaterialTheme.typography.bodyMedium)
                }
            }
        }

        MedicalDisclaimerBanner(isEmergencyEmphasis = false)
        Spacer(modifier = Modifier.height(16.dp))
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun InteractionCheckerScreen(
    allDrugs: List<DrugInfo>,
    selectedDrugIds: Set<String>,
    resolvedInteractions: List<ResolvedInteraction>,
    aiState: AiInteractionUiState,
    onToggleDrug: (String) -> Unit,
    onClearSelection: () -> Unit,
    onAnalyzeWithAi: () -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler(onBack = onBack)

    var pickerQuery by rememberSaveable { mutableStateOf("") }
    val selectedDrugs = remember(allDrugs, selectedDrugIds) {
        allDrugs.filter { it.id in selectedDrugIds }
    }
    val matchingUnselected = remember(allDrugs, selectedDrugIds, pickerQuery) {
        val q = pickerQuery.trim().lowercase()
        val candidates = allDrugs.filter { it.id !in selectedDrugIds }
        if (q.isEmpty()) {
            candidates.take(24)
        } else {
            candidates.filter {
                it.nameFa.lowercase().contains(q) ||
                    it.latinName.lowercase().contains(q) ||
                    it.brandExamplesFa.lowercase().contains(q) ||
                    it.category.labelFa.lowercase().contains(q)
            }.take(40)
        }
    }
    val totalMatchingCount = remember(allDrugs, selectedDrugIds, pickerQuery) {
        val q = pickerQuery.trim().lowercase()
        val candidates = allDrugs.filter { it.id !in selectedDrugIds }
        if (q.isEmpty()) {
            candidates.size
        } else {
            candidates.count {
                it.nameFa.lowercase().contains(q) ||
                    it.latinName.lowercase().contains(q) ||
                    it.brandExamplesFa.lowercase().contains(q) ||
                    it.category.labelFa.lowercase().contains(q)
            }
        }
    }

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
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier.testTag("interaction_back_button")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Outlined.ArrowBack,
                        contentDescription = stringResource(R.string.back_cd)
                    )
                }
                Column {
                    Text(
                        text = stringResource(R.string.interaction_checker_title),
                        style = MaterialTheme.typography.headlineSmall
                    )
                    Text(
                        text = stringResource(R.string.interaction_checker_subtitle),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            if (selectedDrugIds.isNotEmpty()) {
                TextButton(onClick = onClearSelection) {
                    Text("پاک‌کردن (${selectedDrugIds.size})")
                }
            }
        }

        Surface(
            color = MaterialTheme.colorScheme.surface,
            shape = RoundedCornerShape(18.dp),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Text(
                    text = "انتخاب داروها (${selectedDrugIds.size} مورد انتخاب‌شده از ${allDrugs.size} دارو)",
                    style = MaterialTheme.typography.titleSmall
                )
                Spacer(modifier = Modifier.height(10.dp))
                NabzYarSearchBar(
                    query = pickerQuery,
                    onQueryChange = { pickerQuery = it },
                    placeholder = "جستجوی نام فارسی یا لاتین دارو برای افزودن...",
                    testTag = "interaction_search_input"
                )
                if (selectedDrugs.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = "داروهای انتخاب‌شده:",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        selectedDrugs.forEach { drug ->
                            FilterChip(
                                selected = true,
                                onClick = { onToggleDrug(drug.id) },
                                label = {
                                    Text(
                                        text = "${drug.nameFa} (${drug.latinName.substringBefore(" ")})",
                                        style = MaterialTheme.typography.bodySmall
                                    )
                                },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                    selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                                ),
                                modifier = Modifier.testTag("interaction_chip_${drug.id}")
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.height(10.dp))
                if (matchingUnselected.isEmpty() && pickerQuery.isNotBlank()) {
                    Text(
                        text = "دارویی با این عبارت یافت نشد.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                } else {
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        matchingUnselected.forEach { drug ->
                            FilterChip(
                                selected = false,
                                onClick = { onToggleDrug(drug.id) },
                                label = {
                                    Text(
                                        text = "${drug.nameFa} (${drug.latinName.substringBefore(" ")})",
                                        style = MaterialTheme.typography.bodySmall
                                    )
                                },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                    selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                                ),
                                modifier = Modifier.testTag("interaction_chip_${drug.id}")
                            )
                        }
                    }
                    if (totalMatchingCount > matchingUnselected.size) {
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "برای مشاهده ${totalMatchingCount - matchingUnselected.size} داروی دیگر، نام دارو را در کادر جستجو تایپ کنید.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }

        if (selectedDrugIds.size >= 2) {
            if (resolvedInteractions.isEmpty()) {
                Surface(
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.CheckCircle,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = stringResource(R.string.interaction_none_found),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                }
            } else {
                Text(
                    text = "تداخلات شناسایی‌شده (${resolvedInteractions.size} مورد)",
                    style = MaterialTheme.typography.titleMedium
                )
                resolvedInteractions.forEach { item ->
                    InteractionResultCard(item)
                }
            }

            Button(
                onClick = onAnalyzeWithAi,
                enabled = aiState !is AiInteractionUiState.Loading,
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
                    .testTag("interaction_ai_analyze_button")
            ) {
                if (aiState is AiInteractionUiState.Loading) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(20.dp),
                        color = MaterialTheme.colorScheme.onPrimary,
                        strokeWidth = 2.dp
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("در حال تحلیل علمی...")
                } else {
                    Icon(
                        imageVector = Icons.Outlined.AutoAwesome,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(stringResource(R.string.interaction_check_ai_btn))
                }
            }

            when (aiState) {
                is AiInteractionUiState.Streaming -> {
                    SectionDetailCard(
                        title = "تحلیل هوشمند در حال دریافت...",
                        icon = Icons.Outlined.AutoAwesome,
                        containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.35f)
                    ) {
                        Text(text = aiState.text, style = MaterialTheme.typography.bodyMedium)
                    }
                }
                is AiInteractionUiState.Success -> {
                    SectionDetailCard(
                        title = "تحلیل هوشمند تداخل دارویی",
                        icon = Icons.Outlined.AutoAwesome,
                        containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.4f)
                    ) {
                        Text(text = aiState.text, style = MaterialTheme.typography.bodyMedium)
                    }
                }
                is AiInteractionUiState.Error -> {
                    Surface(
                        color = MaterialTheme.colorScheme.errorContainer,
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.ErrorOutline,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onErrorContainer
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = aiState.message,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onErrorContainer
                            )
                        }
                    }
                }
                else -> Unit
            }
        }

        MedicalDisclaimerBanner()
        Spacer(modifier = Modifier.height(16.dp))
    }
}

@Composable
private fun InteractionResultCard(interaction: ResolvedInteraction) {
    val (bgColor, fgColor) = when (interaction.severity) {
        InteractionSeverity.SEVERE -> MaterialTheme.colorScheme.tertiaryContainer to MaterialTheme.colorScheme.onTertiaryContainer
        InteractionSeverity.MODERATE -> AmberCautionContainer to AmberOnCautionContainer
        InteractionSeverity.MILD -> MaterialTheme.colorScheme.secondaryContainer to MaterialTheme.colorScheme.onSecondaryContainer
    }
    val accent = when (interaction.severity) {
        InteractionSeverity.SEVERE -> MaterialTheme.colorScheme.tertiary
        InteractionSeverity.MODERATE -> AmberCaution
        InteractionSeverity.MILD -> MaterialTheme.colorScheme.primary
    }

    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = bgColor,
        shape = RoundedCornerShape(18.dp),
        border = BorderStroke(1.dp, accent.copy(alpha = 0.4f))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    imageVector = Icons.Outlined.WarningAmber,
                    contentDescription = null,
                    tint = accent,
                    modifier = Modifier.size(20.dp)
                )
                Text(
                    text = "${interaction.drugA.nameFa} + ${interaction.drugB.nameFa}",
                    style = MaterialTheme.typography.titleMedium,
                    color = fgColor
                )
            }
            Spacer(modifier = Modifier.height(6.dp))
            LatinScientificBadge(
                latinText = "${interaction.drugA.latinName.substringBefore(" ")} × ${interaction.drugB.latinName.substringBefore(" ")}",
                containerColor = accent.copy(alpha = 0.16f),
                contentColor = fgColor
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = interaction.severity.labelFa,
                style = MaterialTheme.typography.labelLarge,
                color = accent
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(text = interaction.summaryFa, style = MaterialTheme.typography.bodyMedium, color = fgColor)
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = "توصیه: ${interaction.recommendationFa}",
                style = MaterialTheme.typography.bodySmall,
                color = fgColor
            )
        }
    }
}
