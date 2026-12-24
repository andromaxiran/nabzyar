package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.Send
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.BookmarkAdded
import androidx.compose.material.icons.outlined.BookmarkAdd
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material.icons.outlined.ErrorOutline
import androidx.compose.material.icons.outlined.Healing
import androidx.compose.material.icons.outlined.HelpOutline
import androidx.compose.material.icons.outlined.LocalHospital
import androidx.compose.material.icons.outlined.WarningAmber
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.ChatTurn
import com.example.model.UrgencyLevel
import com.example.ui.components.MedicalDisclaimerBanner
import com.example.ui.components.SectionDetailCard
import com.example.ui.theme.AmberCaution
import com.example.ui.theme.AmberCautionContainer
import com.example.ui.theme.AmberOnCautionContainer
import com.example.viewmodel.AiTriageUiState

@Composable
fun AssistantScreen(
    triageState: AiTriageUiState,
    chatMessages: List<ChatTurn>,
    streamingChatReply: String?,
    isChatSending: Boolean,
    chatError: String?,
    onAnalyzeSymptoms: (String, String, String) -> Unit,
    onSaveTriageLog: () -> Unit,
    onSendChatMessage: (String) -> Unit,
    onClearChat: () -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedMode by rememberSaveable { mutableIntStateOf(0) } // 0 = Triage, 1 = Chat

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        Spacer(modifier = Modifier.height(8.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(92.dp)
                .clip(RoundedCornerShape(18.dp))
        ) {
            Image(
                painter = painterResource(id = R.drawable.img_ai_assistant_banner),
                contentDescription = stringResource(R.string.nav_assistant),
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            Surface(
                color = MaterialTheme.colorScheme.surface.copy(alpha = 0.84f),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .align(Alignment.CenterStart)
                    .padding(horizontal = 12.dp)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Outlined.AutoAwesome,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "دستیار هوشمند سلامت نبض‌یار",
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
            SegmentedButton(
                selected = selectedMode == 0,
                onClick = { selectedMode = 0 },
                shape = SegmentedButtonDefaults.itemShape(index = 0, count = 2),
                modifier = Modifier.testTag("ai_mode_triage_tab")
            ) {
                Text(stringResource(R.string.ai_tab_triage))
            }
            SegmentedButton(
                selected = selectedMode == 1,
                onClick = { selectedMode = 1 },
                shape = SegmentedButtonDefaults.itemShape(index = 1, count = 2),
                modifier = Modifier.testTag("ai_mode_chat_tab")
            ) {
                Text(stringResource(R.string.ai_tab_chat))
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        if (selectedMode == 0) {
            SymptomTriageContent(
                triageState = triageState,
                onAnalyzeSymptoms = onAnalyzeSymptoms,
                onSaveTriageLog = onSaveTriageLog,
                modifier = Modifier.weight(1f)
            )
        } else {
            MedicalChatContent(
                chatMessages = chatMessages,
                streamingReply = streamingChatReply,
                isSending = isChatSending,
                chatError = chatError,
                onSendMessage = onSendChatMessage,
                onClearChat = onClearChat,
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun SymptomTriageContent(
    triageState: AiTriageUiState,
    onAnalyzeSymptoms: (String, String, String) -> Unit,
    onSaveTriageLog: () -> Unit,
    modifier: Modifier = Modifier
) {
    var symptomsText by rememberSaveable { mutableStateOf("") }
    var selectedDuration by rememberSaveable { mutableStateOf("۱ تا ۳ روز") }
    var selectedSeverity by rememberSaveable { mutableStateOf("متوسط") }

    val quickSymptoms = listOf("تب و لرز", "سردرد ضربان‌دار", "سرفه خشک", "سوزش معده", "سرگیجه", "تنگی نفس")
    val durations = listOf("امروز شروع شده", "۱ تا ۳ روز", "بیش از یک هفته")
    val severities = listOf("خفیف", "متوسط", "شدید")

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        MedicalDisclaimerBanner()

        OutlinedTextField(
            value = symptomsText,
            onValueChange = { symptomsText = it },
            label = { Text("شرح علایم شما") },
            placeholder = { Text(stringResource(R.string.ai_triage_hint)) },
            minLines = 3,
            maxLines = 5,
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("ai_triage_symptoms_input"),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = MaterialTheme.colorScheme.surface,
                unfocusedContainerColor = MaterialTheme.colorScheme.surface
            )
        )

        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            quickSymptoms.forEach { chip ->
                AssistChip(
                    onClick = {
                        symptomsText = if (symptomsText.isBlank()) chip else "$symptomsText، $chip"
                    },
                    label = { Text("+ $chip", style = MaterialTheme.typography.bodySmall) }
                )
            }
        }

        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text("مدت زمان:", style = MaterialTheme.typography.titleSmall)
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                durations.forEach { duration ->
                    FilterChip(
                        selected = duration == selectedDuration,
                        onClick = { selectedDuration = duration },
                        label = { Text(duration) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.primaryContainer
                        )
                    )
                }
            }
            Text("شدت علامت:", style = MaterialTheme.typography.titleSmall)
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                severities.forEach { severity ->
                    FilterChip(
                        selected = severity == selectedSeverity,
                        onClick = { selectedSeverity = severity },
                        label = { Text(severity) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.primaryContainer
                        )
                    )
                }
            }
        }

        Button(
            onClick = { onAnalyzeSymptoms(symptomsText, selectedDuration, selectedSeverity) },
            enabled = triageState !is AiTriageUiState.Loading && symptomsText.isNotBlank(),
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
                .testTag("ai_triage_analyze_button")
        ) {
            if (triageState is AiTriageUiState.Loading) {
                CircularProgressIndicator(
                    modifier = Modifier.size(20.dp),
                    color = MaterialTheme.colorScheme.onPrimary,
                    strokeWidth = 2.dp
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(stringResource(R.string.ai_loading))
            } else {
                Icon(Icons.Outlined.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text(stringResource(R.string.ai_triage_analyze_btn))
            }
        }

        when (triageState) {
            is AiTriageUiState.Success -> {
                val res = triageState.result
                val (urgencyBg, urgencyFg) = when (res.urgencyLevel) {
                    UrgencyLevel.URGENT -> MaterialTheme.colorScheme.tertiaryContainer to MaterialTheme.colorScheme.onTertiaryContainer
                    UrgencyLevel.SOON -> AmberCautionContainer to AmberOnCautionContainer
                    UrgencyLevel.ROUTINE -> MaterialTheme.colorScheme.primaryContainer to MaterialTheme.colorScheme.onPrimaryContainer
                }
                val urgencyAccent = when (res.urgencyLevel) {
                    UrgencyLevel.URGENT -> MaterialTheme.colorScheme.tertiary
                    UrgencyLevel.SOON -> AmberCaution
                    UrgencyLevel.ROUTINE -> MaterialTheme.colorScheme.primary
                }

                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    color = urgencyBg,
                    shape = RoundedCornerShape(18.dp),
                    border = BorderStroke(1.dp, urgencyAccent.copy(alpha = 0.4f))
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Outlined.LocalHospital,
                                contentDescription = null,
                                tint = urgencyAccent
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "سطح فوریت: ${res.urgencyLabelFa}",
                                style = MaterialTheme.typography.titleMedium,
                                color = urgencyFg
                            )
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "تخصص پیشنهادی: ${res.recommendedSpecialist}",
                            style = MaterialTheme.typography.bodyMedium,
                            color = urgencyFg
                        )
                    }
                }

                if (res.redFlags.isNotEmpty()) {
                    SectionDetailCard(
                        title = "علایم هشدار مراجعه فوری",
                        icon = Icons.Outlined.WarningAmber,
                        containerColor = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.65f),
                        accentColor = MaterialTheme.colorScheme.onTertiaryContainer
                    ) {
                        res.redFlags.forEach { flag ->
                            Text(
                                text = "• $flag",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onTertiaryContainer
                            )
                        }
                    }
                }

                if (res.possibleCauses.isNotEmpty()) {
                    SectionDetailCard(
                        title = "علل احتمالی آموزشی",
                        icon = Icons.Outlined.Healing
                    ) {
                        res.possibleCauses.forEach { cause ->
                            Text(text = "• $cause", style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }

                if (res.selfCareAdvice.isNotBlank()) {
                    SectionDetailCard(
                        title = "توصیه مراقبت عمومی",
                        icon = Icons.Outlined.Healing
                    ) {
                        Text(text = res.selfCareAdvice, style = MaterialTheme.typography.bodyMedium)
                    }
                }

                if (res.doctorQuestions.isNotEmpty()) {
                    SectionDetailCard(
                        title = "سوالات مفید برای پرسیدن از پزشک",
                        icon = Icons.Outlined.HelpOutline
                    ) {
                        res.doctorQuestions.forEach { q ->
                            Text(text = "• $q", style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }

                OutlinedButton(
                    onClick = onSaveTriageLog,
                    enabled = !triageState.saved,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("save_triage_log_button")
                ) {
                    Icon(
                        imageVector = if (triageState.saved) Icons.Outlined.BookmarkAdded else Icons.Outlined.BookmarkAdd,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(if (triageState.saved) "در سوابق دستگاه ذخیره شد" else stringResource(R.string.ai_triage_save_btn))
                }
            }
            is AiTriageUiState.Error -> {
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
                            text = triageState.message,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onErrorContainer
                        )
                    }
                }
            }
            else -> Unit
        }
        Spacer(modifier = Modifier.height(16.dp))
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun MedicalChatContent(
    chatMessages: List<ChatTurn>,
    streamingReply: String?,
    isSending: Boolean,
    chatError: String?,
    onSendMessage: (String) -> Unit,
    onClearChat: () -> Unit,
    modifier: Modifier = Modifier
) {
    var inputText by rememberSaveable { mutableStateOf("") }
    val listState = rememberLazyListState()

    LaunchedEffect(chatMessages.size, streamingReply) {
        val total = chatMessages.size + if (streamingReply != null) 1 else 0
        if (total > 0) {
            listState.animateScrollToItem(total - 1)
        }
    }

    val starterPrompts = listOf(
        "تفاوت استامینوفن و ایبوپروفن چیست؟",
        "بهترین زمان مصرف لووتیروکسین چه موقع است؟",
        "عوارض شایع متفورمین کدام‌اند؟"
    )

    Column(modifier = modifier.fillMaxSize()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            MedicalDisclaimerBanner(modifier = Modifier.weight(1f))
            if (chatMessages.isNotEmpty()) {
                IconButton(onClick = onClearChat) {
                    Icon(
                        imageVector = Icons.Outlined.DeleteOutline,
                        contentDescription = "پاک کردن گفتگو"
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        LazyColumn(
            state = listState,
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            contentPadding = PaddingValues(vertical = 8.dp)
        ) {
            if (chatMessages.isEmpty() && streamingReply == null) {
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                            text = "سوالات پیشنهادی برای شروع:",
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            starterPrompts.forEach { prompt ->
                                AssistChip(
                                    onClick = { onSendMessage(prompt) },
                                    label = { Text(prompt, style = MaterialTheme.typography.bodySmall) }
                                )
                            }
                        }
                    }
                }
            }

            items(chatMessages, key = { it.id }) { turn ->
                ChatBubble(isUser = turn.isUser, text = turn.text)
            }

            if (streamingReply != null) {
                item(key = "streaming_reply") {
                    ChatBubble(
                        isUser = false,
                        text = streamingReply.ifBlank { "در حال نگارش پاسخ علمی..." }
                    )
                }
            }

            if (chatError != null) {
                item(key = "chat_error") {
                    Surface(
                        color = MaterialTheme.colorScheme.errorContainer,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = chatError,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onErrorContainer,
                            modifier = Modifier.padding(12.dp)
                        )
                    }
                }
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedTextField(
                value = inputText,
                onValueChange = { inputText = it },
                placeholder = { Text(stringResource(R.string.ai_chat_hint)) },
                maxLines = 3,
                shape = RoundedCornerShape(18.dp),
                modifier = Modifier
                    .weight(1f)
                    .testTag("ai_chat_input"),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = MaterialTheme.colorScheme.surface,
                    unfocusedContainerColor = MaterialTheme.colorScheme.surface
                )
            )
            Surface(
                color = if (inputText.isNotBlank() && !isSending) {
                    MaterialTheme.colorScheme.primary
                } else {
                    MaterialTheme.colorScheme.surfaceVariant
                },
                shape = RoundedCornerShape(16.dp)
            ) {
                IconButton(
                    onClick = {
                        val toSend = inputText
                        inputText = ""
                        onSendMessage(toSend)
                    },
                    enabled = inputText.isNotBlank() && !isSending,
                    modifier = Modifier.testTag("ai_chat_send_button")
                ) {
                    if (isSending) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(20.dp),
                            strokeWidth = 2.dp
                        )
                    } else {
                        Icon(
                            imageVector = Icons.AutoMirrored.Outlined.Send,
                            contentDescription = stringResource(R.string.ai_send),
                            tint = if (inputText.isNotBlank()) {
                                MaterialTheme.colorScheme.onPrimary
                            } else {
                                MaterialTheme.colorScheme.onSurfaceVariant
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ChatBubble(isUser: Boolean, text: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (isUser) Arrangement.End else Arrangement.Start
    ) {
        Surface(
            color = if (isUser) {
                MaterialTheme.colorScheme.primary
            } else {
                MaterialTheme.colorScheme.surface
            },
            shape = RoundedCornerShape(
                topStart = 18.dp,
                topEnd = 18.dp,
                bottomStart = if (isUser) 18.dp else 4.dp,
                bottomEnd = if (isUser) 4.dp else 18.dp
            ),
            border = if (isUser) null else BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
            modifier = Modifier.fillMaxWidth(0.88f)
        ) {
            Text(
                text = text,
                style = MaterialTheme.typography.bodyMedium,
                color = if (isUser) {
                    MaterialTheme.colorScheme.onPrimary
                } else {
                    MaterialTheme.colorScheme.onSurface
                },
                modifier = Modifier.padding(14.dp)
            )
        }
    }
}
