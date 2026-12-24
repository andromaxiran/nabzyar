package com.example.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.Alarm
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material.icons.outlined.ErrorOutline
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.NotificationsActive
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TimePicker
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.example.R
import com.example.model.BookmarkItem
import com.example.model.BookmarkType
import com.example.model.DrugInfo
import com.example.model.MedicationReminder
import com.example.model.SymptomLog
import com.example.model.UrgencyLevel
import com.example.reminders.ReminderScheduler
import com.example.ui.components.EmptyStatePanel
import com.example.ui.components.LatinScientificBadge
import com.example.viewmodel.CloudListState
import java.util.Locale

@Composable
fun SavedAndRemindersScreen(
    bookmarksState: CloudListState<List<BookmarkItem>>,
    remindersState: CloudListState<List<MedicationReminder>>,
    symptomLogsState: CloudListState<List<SymptomLog>>,
    allDrugs: List<DrugInfo>,
    prefillDrugForReminder: DrugInfo?,
    onClearPrefillDrug: () -> Unit,
    onOpenBookmark: (BookmarkItem) -> Unit,
    onRemoveBookmark: (BookmarkItem) -> Unit,
    onAddReminder: (String, String, String, Int, Int, String, (MedicationReminder) -> Unit) -> Unit,
    onToggleReminder: (MedicationReminder, Boolean) -> Unit,
    onDeleteReminder: (MedicationReminder) -> Unit,
    onDeleteSymptomLog: (SymptomLog) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var selectedTab by rememberSaveable { mutableIntStateOf(0) } // 0 = Reminders, 1 = Bookmarks, 2 = History
    var showAddReminderDialog by rememberSaveable { mutableStateOf(false) }

    androidx.compose.runtime.LaunchedEffect(prefillDrugForReminder) {
        if (prefillDrugForReminder != null) {
            selectedTab = 0
            showAddReminderDialog = true
        }
    }

    var hasNotificationPermission by remember {
        mutableStateOf(
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                ContextCompat.checkSelfPermission(
                    context,
                    Manifest.permission.POST_NOTIFICATIONS
                ) == PackageManager.PERMISSION_GRANTED
            } else true
        )
    }

    val notificationPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        hasNotificationPermission = granted
    }

    Box(modifier = modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp)
        ) {
            Spacer(modifier = Modifier.height(8.dp))
            SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                SegmentedButton(
                    selected = selectedTab == 0,
                    onClick = { selectedTab = 0 },
                    shape = SegmentedButtonDefaults.itemShape(index = 0, count = 3),
                    modifier = Modifier.testTag("saved_tab_reminders")
                ) {
                    Text(stringResource(R.string.saved_tab_reminders), maxLines = 1)
                }
                SegmentedButton(
                    selected = selectedTab == 1,
                    onClick = { selectedTab = 1 },
                    shape = SegmentedButtonDefaults.itemShape(index = 1, count = 3),
                    modifier = Modifier.testTag("saved_tab_bookmarks")
                ) {
                    Text(stringResource(R.string.saved_tab_bookmarks), maxLines = 1)
                }
                SegmentedButton(
                    selected = selectedTab == 2,
                    onClick = { selectedTab = 2 },
                    shape = SegmentedButtonDefaults.itemShape(index = 2, count = 3),
                    modifier = Modifier.testTag("saved_tab_history")
                ) {
                    Text(stringResource(R.string.saved_tab_history), maxLines = 1)
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            when (selectedTab) {
                0 -> RemindersListTab(
                    remindersState = remindersState,
                    hasNotificationPermission = hasNotificationPermission,
                    onRequestNotificationPermission = {
                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                            notificationPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                        }
                    },
                    onToggleReminder = onToggleReminder,
                    onTestNotification = { reminder ->
                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU && !hasNotificationPermission) {
                            notificationPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                        } else {
                            ReminderScheduler.sendPreviewNotification(context, reminder)
                        }
                    },
                    onDeleteReminder = onDeleteReminder
                )
                1 -> BookmarksListTab(
                    bookmarksState = bookmarksState,
                    onOpenBookmark = onOpenBookmark,
                    onRemoveBookmark = onRemoveBookmark
                )
                2 -> SymptomHistoryTab(
                    logsState = symptomLogsState,
                    onDeleteLog = onDeleteSymptomLog
                )
            }
        }

        if (selectedTab == 0) {
            FloatingActionButton(
                onClick = {
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU && !hasNotificationPermission) {
                        notificationPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                    }
                    showAddReminderDialog = true
                },
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary,
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(16.dp)
                    .testTag("add_reminder_fab")
            ) {
                Icon(Icons.Outlined.Add, contentDescription = stringResource(R.string.add_reminder))
            }
        }
    }

    if (showAddReminderDialog) {
        AddReminderDialog(
            allDrugs = allDrugs,
            prefillDrug = prefillDrugForReminder,
            onDismiss = {
                showAddReminderDialog = false
                onClearPrefillDrug()
            },
            onConfirm = { drugFa, latin, dosage, hour, minute, freq ->
                showAddReminderDialog = false
                onClearPrefillDrug()
                onAddReminder(drugFa, latin, dosage, hour, minute, freq) { created ->
                    ReminderScheduler.scheduleDailyReminder(context, created)
                }
            }
        )
    }
}

@Composable
private fun RemindersListTab(
    remindersState: CloudListState<List<MedicationReminder>>,
    hasNotificationPermission: Boolean,
    onRequestNotificationPermission: () -> Unit,
    onToggleReminder: (MedicationReminder, Boolean) -> Unit,
    onTestNotification: (MedicationReminder) -> Unit,
    onDeleteReminder: (MedicationReminder) -> Unit
) {
    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(12.dp),
        contentPadding = PaddingValues(bottom = 84.dp)
    ) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU && !hasNotificationPermission) {
            item {
                Surface(
                    color = MaterialTheme.colorScheme.secondaryContainer,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(
                            text = stringResource(R.string.notification_permission_rationale),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        OutlinedButton(
                            onClick = onRequestNotificationPermission,
                            modifier = Modifier.height(48.dp)
                        ) {
                            Icon(Icons.Outlined.NotificationsActive, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(stringResource(R.string.grant_permission))
                        }
                    }
                }
            }
        }

        when (remindersState) {
            is CloudListState.Loading -> {
                item {
                    Box(modifier = Modifier.fillMaxWidth().padding(32.dp), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator()
                    }
                }
            }
            is CloudListState.Error -> {
                item {
                    CloudErrorCard(message = remindersState.message)
                }
            }
            is CloudListState.Success -> {
                if (remindersState.data.isEmpty()) {
                    item {
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            color = MaterialTheme.colorScheme.surface,
                            shape = RoundedCornerShape(22.dp),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                        ) {
                            Column(
                                modifier = Modifier.padding(24.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Image(
                                    painter = painterResource(id = R.drawable.img_empty_reminders),
                                    contentDescription = null,
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .size(150.dp)
                                        .clip(RoundedCornerShape(20.dp))
                                )
                                Spacer(modifier = Modifier.height(14.dp))
                                Text(
                                    text = "هنوز یادآوری ثبت نشده است",
                                    style = MaterialTheme.typography.titleMedium
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = "با زدن دکمه + می‌توانید زمان مصرف داروهای خود را ثبت و با حساب گوگل همگام‌سازی کنید.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                } else {
                    items(remindersState.data, key = { it.id }) { reminder ->
                        ReminderCard(
                            reminder = reminder,
                            onToggle = { enabled -> onToggleReminder(reminder, enabled) },
                            onTestNotification = { onTestNotification(reminder) },
                            onDelete = { onDeleteReminder(reminder) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ReminderCard(
    reminder: MedicationReminder,
    onToggle: (Boolean) -> Unit,
    onTestNotification: () -> Unit,
    onDelete: () -> Unit
) {
    val timeText = String.format(Locale.US, "%02d:%02d", reminder.hour, reminder.minute)
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = MaterialTheme.colorScheme.surface,
        shape = RoundedCornerShape(18.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        tonalElevation = 1.dp
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = reminder.drugNameFa,
                        style = MaterialTheme.typography.titleMedium
                    )
                    if (reminder.latinName.isNotBlank()) {
                        Spacer(modifier = Modifier.height(4.dp))
                        LatinScientificBadge(latinText = reminder.latinName)
                    }
                }
                Switch(
                    checked = reminder.enabled,
                    onCheckedChange = onToggle,
                    modifier = Modifier.testTag("reminder_switch_${reminder.id}")
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    imageVector = Icons.Outlined.Alarm,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(18.dp)
                )
                Text(
                    text = "ساعت $timeText • ${reminder.frequencyLabel}",
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.primary
                )
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = reminder.dosageNote,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End,
                verticalAlignment = Alignment.CenterVertically
            ) {
                TextButton(
                    onClick = onTestNotification,
                    modifier = Modifier.height(48.dp)
                ) {
                    Icon(Icons.Outlined.NotificationsActive, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("تست اعلان")
                }
                IconButton(onClick = onDelete) {
                    Icon(
                        imageVector = Icons.Outlined.DeleteOutline,
                        contentDescription = stringResource(R.string.delete_cd),
                        tint = MaterialTheme.colorScheme.tertiary
                    )
                }
            }
        }
    }
}

@Composable
private fun BookmarksListTab(
    bookmarksState: CloudListState<List<BookmarkItem>>,
    onOpenBookmark: (BookmarkItem) -> Unit,
    onRemoveBookmark: (BookmarkItem) -> Unit
) {
    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(12.dp),
        contentPadding = PaddingValues(bottom = 24.dp)
    ) {
        when (bookmarksState) {
            is CloudListState.Loading -> {
                item {
                    Box(modifier = Modifier.fillMaxWidth().padding(32.dp), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator()
                    }
                }
            }
            is CloudListState.Error -> {
                item { CloudErrorCard(message = bookmarksState.message) }
            }
            is CloudListState.Success -> {
                if (bookmarksState.data.isEmpty()) {
                    item {
                        EmptyStatePanel(
                            icon = Icons.Outlined.BookmarkBorder,
                            title = "مورد نشان‌شده‌ای ندارید",
                            subtitle = "بیماری‌ها یا داروهای مهم را نشان کنید تا همیشه در دسترس باشند."
                        )
                    }
                } else {
                    items(bookmarksState.data, key = { it.id }) { item ->
                        val type = BookmarkType.fromRaw(item.itemType)
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { onOpenBookmark(item) },
                            color = MaterialTheme.colorScheme.surface,
                            shape = RoundedCornerShape(18.dp),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                        ) {
                            Row(
                                modifier = Modifier.padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = if (type == BookmarkType.DRUG) "دارو • ${item.categoryFa}" else "بیماری • ${item.categoryFa}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                    Spacer(modifier = Modifier.height(2.dp))
                                    Text(
                                        text = item.titleFa,
                                        style = MaterialTheme.typography.titleMedium
                                    )
                                    if (item.subtitleLatin.isNotBlank()) {
                                        Spacer(modifier = Modifier.height(4.dp))
                                        LatinScientificBadge(latinText = item.subtitleLatin)
                                    }
                                }
                                IconButton(onClick = { onRemoveBookmark(item) }) {
                                    Icon(
                                        imageVector = Icons.Outlined.DeleteOutline,
                                        contentDescription = stringResource(R.string.remove_bookmark_cd),
                                        tint = MaterialTheme.colorScheme.tertiary
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SymptomHistoryTab(
    logsState: CloudListState<List<SymptomLog>>,
    onDeleteLog: (SymptomLog) -> Unit
) {
    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(12.dp),
        contentPadding = PaddingValues(bottom = 24.dp)
    ) {
        when (logsState) {
            is CloudListState.Loading -> {
                item {
                    Box(modifier = Modifier.fillMaxWidth().padding(32.dp), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator()
                    }
                }
            }
            is CloudListState.Error -> {
                item { CloudErrorCard(message = logsState.message) }
            }
            is CloudListState.Success -> {
                if (logsState.data.isEmpty()) {
                    item {
                        EmptyStatePanel(
                            icon = Icons.Outlined.History,
                            title = "سابقه‌ای ذخیره نشده است",
                            subtitle = "پس از بررسی علایم در بخش دستیار هوشمند، می‌توانید نتیجه را در حساب گوگل ذخیره کنید."
                        )
                    }
                } else {
                    items(logsState.data, key = { it.id }) { log ->
                        val urgency = UrgencyLevel.fromRaw(log.urgencyLevel)
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            color = MaterialTheme.colorScheme.surface,
                            shape = RoundedCornerShape(18.dp),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Surface(
                                        color = if (urgency == UrgencyLevel.URGENT) {
                                            MaterialTheme.colorScheme.tertiaryContainer
                                        } else {
                                            MaterialTheme.colorScheme.primaryContainer
                                        },
                                        shape = RoundedCornerShape(8.dp)
                                    ) {
                                        Text(
                                            text = log.urgencyLabelFa.ifBlank { urgency.labelFa },
                                            style = MaterialTheme.typography.labelSmall,
                                            color = if (urgency == UrgencyLevel.URGENT) {
                                                MaterialTheme.colorScheme.onTertiaryContainer
                                            } else {
                                                MaterialTheme.colorScheme.onPrimaryContainer
                                            },
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                        )
                                    }
                                    IconButton(onClick = { onDeleteLog(log) }) {
                                        Icon(
                                            imageVector = Icons.Outlined.DeleteOutline,
                                            contentDescription = stringResource(R.string.delete_cd),
                                            tint = MaterialTheme.colorScheme.tertiary
                                        )
                                    }
                                }
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(text = log.symptomsSummary, style = MaterialTheme.typography.titleSmall)
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = "تخصص پیشنهادی: ${log.recommendedSpecialist}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                if (log.possibleCauses.isNotEmpty()) {
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Text(
                                        text = "علل احتمالی: ${log.possibleCauses.joinToString("، ")}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
private fun AddReminderDialog(
    allDrugs: List<DrugInfo>,
    prefillDrug: DrugInfo?,
    onDismiss: () -> Unit,
    onConfirm: (String, String, String, Int, Int, String) -> Unit
) {
    var drugNameFa by rememberSaveable(prefillDrug?.id) { mutableStateOf(prefillDrug?.nameFa.orEmpty()) }
    var latinName by rememberSaveable(prefillDrug?.id) { mutableStateOf(prefillDrug?.latinName.orEmpty()) }
    var dosageNote by rememberSaveable { mutableStateOf("۱ عدد همراه با یک لیوان آب") }
    var frequencyLabel by rememberSaveable { mutableStateOf("روزی یک بار") }
    val timeState = rememberTimePickerState(initialHour = 9, initialMinute = 0, is24Hour = true)
    val frequencies = listOf("روزی یک بار", "هر ۱۲ ساعت", "هر ۸ ساعت", "شب‌ها پیش از خواب")

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(stringResource(R.string.add_reminder)) },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text("انتخاب سریع از بانک دارویی:", style = MaterialTheme.typography.labelLarge)
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    allDrugs.take(6).forEach { drug ->
                        FilterChip(
                            selected = drugNameFa == drug.nameFa,
                            onClick = {
                                drugNameFa = drug.nameFa
                                latinName = drug.latinName
                            },
                            label = { Text(drug.nameFa, style = MaterialTheme.typography.bodySmall) }
                        )
                    }
                }
                OutlinedTextField(
                    value = drugNameFa,
                    onValueChange = { drugNameFa = it },
                    label = { Text("نام دارو (فارسی)") },
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("reminder_drug_name_input")
                )
                OutlinedTextField(
                    value = latinName,
                    onValueChange = { latinName = it },
                    label = { Text("نام علمی لاتین (اختیاری)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = dosageNote,
                    onValueChange = { dosageNote = it },
                    label = { Text("دوز و دستور مصرف") },
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("reminder_dosage_input")
                )
                Text("تکرار مصرف:", style = MaterialTheme.typography.labelLarge)
                FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    frequencies.forEach { freq ->
                        FilterChip(
                            selected = frequencyLabel == freq,
                            onClick = { frequencyLabel = freq },
                            label = { Text(freq, style = MaterialTheme.typography.bodySmall) }
                        )
                    }
                }
                Text("ساعت یادآوری:", style = MaterialTheme.typography.labelLarge)
                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                    TimePicker(state = timeState)
                }
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    if (drugNameFa.isNotBlank() && dosageNote.isNotBlank()) {
                        onConfirm(
                            drugNameFa,
                            latinName,
                            dosageNote,
                            timeState.hour,
                            timeState.minute,
                            frequencyLabel
                        )
                    }
                },
                enabled = drugNameFa.isNotBlank() && dosageNote.isNotBlank(),
                modifier = Modifier.testTag("confirm_add_reminder_button")
            ) {
                Text("ثبت یادآور")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("انصراف")
            }
        }
    )
}

@Composable
private fun CloudErrorCard(message: String) {
    Surface(
        color = MaterialTheme.colorScheme.errorContainer,
        shape = RoundedCornerShape(14.dp),
        modifier = Modifier.fillMaxWidth()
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
                text = message,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onErrorContainer
            )
        }
    }
}
