package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Bookmarks
import androidx.compose.material.icons.filled.MedicalServices
import androidx.compose.material.icons.filled.Medication
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.Bookmarks
import androidx.compose.material.icons.outlined.Logout
import androidx.compose.material.icons.outlined.MedicalServices
import androidx.compose.material.icons.outlined.Medication
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.credentials.CredentialManager
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.data.AiMedicalRepository
import com.example.data.MedicalCatalogRepository
import com.example.data.UserCloudRepository
import com.example.firebase.authStateFlow
import com.example.firebase.configureAppCheck
import com.example.firebase.createCredentialManagerSafely
import com.example.firebase.signOutFromGoogle
import com.example.model.BookmarkType
import com.example.model.DiseaseCondition
import com.example.model.DrugInfo
import com.example.reminders.ReminderScheduler
import com.example.ui.screens.AssistantScreen
import com.example.ui.screens.AuthScreen
import com.example.ui.screens.ConditionDetailScreen
import com.example.ui.screens.DrugDetailScreen
import com.example.ui.screens.DrugsExplorerScreen
import com.example.ui.screens.InteractionCheckerScreen
import com.example.ui.screens.SavedAndRemindersScreen
import com.example.ui.screens.SymptomsExplorerScreen
import com.example.ui.theme.NabzYarTheme
import com.example.viewmodel.CloudListState
import com.example.viewmodel.NabzYarViewModel
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.auth
import com.google.firebase.firestore.FirebaseFirestore

private enum class MainTab(
    val titleRes: Int,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String
) {
    SYMPTOMS(R.string.nav_symptoms, Icons.Filled.MedicalServices, Icons.Outlined.MedicalServices, "nav_tab_symptoms"),
    DRUGS(R.string.nav_drugs, Icons.Filled.Medication, Icons.Outlined.Medication, "nav_tab_drugs"),
    ASSISTANT(R.string.nav_assistant, Icons.Filled.AutoAwesome, Icons.Outlined.AutoAwesome, "nav_tab_assistant"),
    SAVED(R.string.nav_saved, Icons.Filled.Bookmarks, Icons.Outlined.Bookmarks, "nav_tab_saved")
}

private sealed interface DetailOverlay {
    data class Condition(val conditionId: String) : DetailOverlay
    data class Drug(val drugId: String) : DetailOverlay
    data object InteractionChecker : DetailOverlay
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Configure Firebase App Check before Compose UI or ViewModels initialize.
        configureAppCheck(this, intent)
        runCatching { enableEdgeToEdge() }
        setContent {
            NabzYarTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppContent()
                }
            }
        }
    }
}

@Composable
fun AppContent(auth: FirebaseAuth? = remember { runCatching { Firebase.auth }.getOrNull() }) {
    if (auth == null) {
        AuthScreen(onAuthSuccess = {})
        return
    }
    val currentUser by auth.authStateFlow().collectAsStateWithLifecycle(initialValue = auth.currentUser)
    val user = currentUser
    if (user == null) {
        AuthScreen(onAuthSuccess = {})
    } else {
        key(user.uid) {
            AuthenticatedNabzYarApp(user = user)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun AuthenticatedNabzYarApp(user: FirebaseUser) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val credentialManager = remember(context) { createCredentialManagerSafely(context) }

    val viewModel: NabzYarViewModel = viewModel(
        key = user.uid,
        factory = viewModelFactory {
            initializer {
                val app = checkNotNull(this[APPLICATION_KEY]) {
                    "APPLICATION_KEY missing from CreationExtras"
                }
                val databaseId = app.getString(R.string.firestore_database_id)
                val db = FirebaseFirestore.getInstance(databaseId)
                NabzYarViewModel(
                    cloudRepository = UserCloudRepository(db = db),
                    catalogRepository = MedicalCatalogRepository(),
                    aiRepository = AiMedicalRepository(),
                    currentUserId = user.uid
                )
            }
        }
    )

    var activeTab by rememberSaveable { mutableStateOf(MainTab.SYMPTOMS) }
    var activeOverlay by remember { mutableStateOf<DetailOverlay?>(null) }
    var prefillDrugForReminder by remember { mutableStateOf<DrugInfo?>(null) }
    var showAccountDialog by remember { mutableStateOf(false) }

    val snackbarHostState = remember { SnackbarHostState() }

    val symptomQuery by viewModel.symptomQuery.collectAsStateWithLifecycle()
    val selectedBodySystem by viewModel.selectedBodySystem.collectAsStateWithLifecycle()
    val filteredConditions by viewModel.filteredConditions.collectAsStateWithLifecycle()

    val drugQuery by viewModel.drugQuery.collectAsStateWithLifecycle()
    val selectedDrugCategory by viewModel.selectedDrugCategory.collectAsStateWithLifecycle()
    val filteredDrugs by viewModel.filteredDrugs.collectAsStateWithLifecycle()

    val selectedInteractionDrugIds by viewModel.selectedInteractionDrugIds.collectAsStateWithLifecycle()
    val resolvedInteractions by viewModel.resolvedInteractions.collectAsStateWithLifecycle()
    val aiInteractionState by viewModel.aiInteractionState.collectAsStateWithLifecycle()

    val aiTriageState by viewModel.aiTriageState.collectAsStateWithLifecycle()
    val chatMessages by viewModel.chatMessages.collectAsStateWithLifecycle()
    val streamingChatReply by viewModel.streamingChatReply.collectAsStateWithLifecycle()
    val isChatSending by viewModel.isChatSending.collectAsStateWithLifecycle()
    val chatError by viewModel.chatError.collectAsStateWithLifecycle()

    val bookmarksState by viewModel.bookmarksState.collectAsStateWithLifecycle()
    val remindersState by viewModel.remindersState.collectAsStateWithLifecycle()
    val symptomLogsState by viewModel.symptomLogsState.collectAsStateWithLifecycle()

    val bookmarkedConditionIds = remember(bookmarksState) {
        (bookmarksState as? CloudListState.Success)?.data
            ?.filter { BookmarkType.fromRaw(it.itemType) == BookmarkType.CONDITION }
            ?.map { it.targetId }
            ?.toSet()
            ?: emptySet()
    }
    val bookmarkedDrugIds = remember(bookmarksState) {
        (bookmarksState as? CloudListState.Success)?.data
            ?.filter { BookmarkType.fromRaw(it.itemType) == BookmarkType.DRUG }
            ?.map { it.targetId }
            ?.toSet()
            ?: emptySet()
    }

    LaunchedEffect(viewModel) {
        viewModel.toastMessage.collect { msg ->
            snackbarHostState.showSnackbar(msg)
        }
    }

    LaunchedEffect(remindersState) {
        val list = (remindersState as? CloudListState.Success)?.data
        if (list != null) {
            ReminderScheduler.syncReminders(context, list)
        }
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useNavRail = maxWidth >= 600.dp

        Scaffold(
            contentWindowInsets = WindowInsets.safeDrawing,
            snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
            topBar = {
                if (activeOverlay == null) {
                    TopAppBar(
                        title = {
                            Column {
                                Text(
                                    text = stringResource(R.string.app_name),
                                    style = MaterialTheme.typography.titleLarge,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Text(
                                    text = stringResource(activeTab.titleRes),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        },
                        actions = {
                            IconButton(
                                onClick = { showAccountDialog = true },
                                modifier = Modifier.testTag("account_menu_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.Logout,
                                    contentDescription = stringResource(R.string.auth_sign_out),
                                    tint = MaterialTheme.colorScheme.primary
                                )
                            }
                        },
                        colors = TopAppBarDefaults.topAppBarColors(
                            containerColor = MaterialTheme.colorScheme.background
                        )
                    )
                }
            },
            bottomBar = {
                if (!useNavRail && activeOverlay == null) {
                    NavigationBar(
                        containerColor = MaterialTheme.colorScheme.surface
                    ) {
                        MainTab.entries.forEach { tab ->
                            val selected = activeTab == tab
                            NavigationBarItem(
                                selected = selected,
                                onClick = { activeTab = tab },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                        contentDescription = stringResource(tab.titleRes)
                                    )
                                },
                                label = { Text(stringResource(tab.titleRes), maxLines = 1) },
                                modifier = Modifier.testTag(tab.testTag)
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (useNavRail && activeOverlay == null) {
                    NavigationRail(
                        modifier = Modifier.fillMaxHeight(),
                        containerColor = MaterialTheme.colorScheme.surface
                    ) {
                        MainTab.entries.forEach { tab ->
                            val selected = activeTab == tab
                            NavigationRailItem(
                                selected = selected,
                                onClick = { activeTab = tab },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                        contentDescription = stringResource(tab.titleRes)
                                    )
                                },
                                label = { Text(stringResource(tab.titleRes)) },
                                modifier = Modifier.testTag(tab.testTag)
                            )
                        }
                    }
                }

                Box(modifier = Modifier.weight(1f).fillMaxSize()) {
                    when (val overlay = activeOverlay) {
                        is DetailOverlay.Condition -> {
                            val condition = viewModel.getConditionById(overlay.conditionId)
                            if (condition != null) {
                                val related = condition.relatedDrugIds.mapNotNull { viewModel.getDrugById(it) }
                                val isBookmarked = condition.id in bookmarkedConditionIds
                                ConditionDetailScreen(
                                    condition = condition,
                                    relatedDrugs = related,
                                    isBookmarked = isBookmarked,
                                    onToggleBookmark = { viewModel.toggleConditionBookmark(condition, isBookmarked) },
                                    onOpenDrug = { drug -> activeOverlay = DetailOverlay.Drug(drug.id) },
                                    onBack = { activeOverlay = null }
                                )
                            } else {
                                LaunchedEffect(overlay.conditionId) { activeOverlay = null }
                            }
                        }
                        is DetailOverlay.Drug -> {
                            val drug = viewModel.getDrugById(overlay.drugId)
                            if (drug != null) {
                                val isBookmarked = drug.id in bookmarkedDrugIds
                                DrugDetailScreen(
                                    drug = drug,
                                    isBookmarked = isBookmarked,
                                    onToggleBookmark = { viewModel.toggleDrugBookmark(drug, isBookmarked) },
                                    onCreateReminderForDrug = { selectedDrug ->
                                        prefillDrugForReminder = selectedDrug
                                        activeOverlay = null
                                        activeTab = MainTab.SAVED
                                    },
                                    onOpenInteractionChecker = {
                                        if (drug.id !in selectedInteractionDrugIds) {
                                            viewModel.toggleInteractionDrug(drug.id)
                                        }
                                        activeOverlay = DetailOverlay.InteractionChecker
                                    },
                                    onBack = { activeOverlay = null }
                                )
                            } else {
                                LaunchedEffect(overlay.drugId) { activeOverlay = null }
                            }
                        }
                        is DetailOverlay.InteractionChecker -> {
                            InteractionCheckerScreen(
                                allDrugs = viewModel.allDrugs,
                                selectedDrugIds = selectedInteractionDrugIds,
                                resolvedInteractions = resolvedInteractions,
                                aiState = aiInteractionState,
                                onToggleDrug = viewModel::toggleInteractionDrug,
                                onClearSelection = viewModel::clearInteractionSelection,
                                onAnalyzeWithAi = viewModel::analyzeSelectedInteractionsWithAi,
                                onBack = { activeOverlay = null }
                            )
                        }
                        null -> {
                            when (activeTab) {
                                MainTab.SYMPTOMS -> SymptomsExplorerScreen(
                                    query = symptomQuery,
                                    selectedSystem = selectedBodySystem,
                                    conditions = filteredConditions,
                                    bookmarkedIds = bookmarkedConditionIds,
                                    onQueryChange = viewModel::updateSymptomQuery,
                                    onSelectSystem = viewModel::selectBodySystem,
                                    onConditionClick = { cond: DiseaseCondition ->
                                        activeOverlay = DetailOverlay.Condition(cond.id)
                                    },
                                    onToggleBookmark = viewModel::toggleConditionBookmark,
                                    onOpenAiTriage = { activeTab = MainTab.ASSISTANT }
                                )
                                MainTab.DRUGS -> DrugsExplorerScreen(
                                    query = drugQuery,
                                    selectedCategory = selectedDrugCategory,
                                    drugs = filteredDrugs,
                                    bookmarkedIds = bookmarkedDrugIds,
                                    onQueryChange = viewModel::updateDrugQuery,
                                    onSelectCategory = viewModel::selectDrugCategory,
                                    onDrugClick = { drug: DrugInfo ->
                                        activeOverlay = DetailOverlay.Drug(drug.id)
                                    },
                                    onToggleBookmark = viewModel::toggleDrugBookmark,
                                    onOpenInteractionChecker = {
                                        activeOverlay = DetailOverlay.InteractionChecker
                                    }
                                )
                                MainTab.ASSISTANT -> AssistantScreen(
                                    triageState = aiTriageState,
                                    chatMessages = chatMessages,
                                    streamingChatReply = streamingChatReply,
                                    isChatSending = isChatSending,
                                    chatError = chatError,
                                    onAnalyzeSymptoms = viewModel::analyzeSymptomsWithAi,
                                    onSaveTriageLog = viewModel::saveCurrentTriageToCloud,
                                    onSendChatMessage = viewModel::sendChatMessage,
                                    onClearChat = viewModel::clearChatHistory
                                )
                                MainTab.SAVED -> SavedAndRemindersScreen(
                                    bookmarksState = bookmarksState,
                                    remindersState = remindersState,
                                    symptomLogsState = symptomLogsState,
                                    allDrugs = viewModel.allDrugs,
                                    prefillDrugForReminder = prefillDrugForReminder,
                                    onClearPrefillDrug = { prefillDrugForReminder = null },
                                    onOpenBookmark = { item ->
                                        activeOverlay = when (BookmarkType.fromRaw(item.itemType)) {
                                            BookmarkType.DRUG -> DetailOverlay.Drug(item.targetId)
                                            BookmarkType.CONDITION -> DetailOverlay.Condition(item.targetId)
                                        }
                                    },
                                    onRemoveBookmark = viewModel::removeBookmark,
                                    onAddReminder = viewModel::addReminder,
                                    onToggleReminder = { reminder, enabled ->
                                        viewModel.toggleReminder(reminder, enabled) { updated ->
                                            ReminderScheduler.scheduleDailyReminder(context, updated)
                                        }
                                    },
                                    onDeleteReminder = { reminder ->
                                        viewModel.deleteReminder(reminder.id) {
                                            ReminderScheduler.cancelReminder(context, reminder.id)
                                        }
                                    },
                                    onDeleteSymptomLog = { log -> viewModel.deleteSymptomLog(log.id) }
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    if (showAccountDialog) {
        AlertDialog(
            onDismissRequest = { showAccountDialog = false },
            title = { Text("حساب کاربری گوگل") },
            text = {
                Column {
                    Text(
                        text = user.displayName ?: "کاربر نبض‌یار",
                        style = MaterialTheme.typography.titleMedium
                    )
                    if (!user.email.isNullOrBlank()) {
                        Text(
                            text = user.email.orEmpty(),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Spacer(modifier = Modifier.padding(top = 8.dp))
                    Text(
                        text = "تمام نشان‌شده‌ها، یادآورهای دارو و سوابق تحلیل علایم به‌صورت امن در حساب شما همگام‌سازی می‌شوند.",
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        showAccountDialog = false
                        signOutFromGoogle(credentialManager = credentialManager, scope = scope)
                    },
                    modifier = Modifier.testTag("confirm_sign_out_button")
                ) {
                    Text(stringResource(R.string.auth_sign_out))
                }
            },
            dismissButton = {
                TextButton(onClick = { showAccountDialog = false }) {
                    Text("بستن")
                }
            }
        )
    }
}
