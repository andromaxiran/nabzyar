package com.example.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.AiMedicalRepository
import com.example.data.LocalHealthRepository
import com.example.data.MedicalCatalogRepository
import com.example.model.AiTriageResult
import com.example.model.BodySystem
import com.example.model.BookmarkItem
import com.example.model.BookmarkType
import com.example.model.ChatTurn
import com.example.model.DiseaseCondition
import com.example.model.DrugCategory
import com.example.model.DrugInfo
import com.example.model.MedicationReminder
import com.example.model.ResolvedInteraction
import com.example.model.SymptomLog
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.io.IOException
import java.net.UnknownHostException

sealed interface CloudListState<out T> {
    data object Loading : CloudListState<Nothing>
    data class Success<T>(val data: T) : CloudListState<T>
    data class Error(val message: String) : CloudListState<Nothing>
}

sealed interface AiTriageUiState {
    data object Idle : AiTriageUiState
    data object Loading : AiTriageUiState
    data class Success(val symptomsInput: String, val result: AiTriageResult, val saved: Boolean = false) : AiTriageUiState
    data class Error(val message: String) : AiTriageUiState
}

sealed interface AiInteractionUiState {
    data object Idle : AiInteractionUiState
    data object Loading : AiInteractionUiState
    data class Streaming(val text: String) : AiInteractionUiState
    data class Success(val text: String) : AiInteractionUiState
    data class Error(val message: String) : AiInteractionUiState
}

class NabzYarViewModel(
    private val localRepository: LocalHealthRepository,
    private val catalogRepository: MedicalCatalogRepository,
    private val aiRepository: AiMedicalRepository
) : ViewModel() {

    private val _symptomQuery = MutableStateFlow("")
    val symptomQuery: StateFlow<String> = _symptomQuery.asStateFlow()

    private val _selectedBodySystem = MutableStateFlow(BodySystem.ALL)
    val selectedBodySystem: StateFlow<BodySystem> = _selectedBodySystem.asStateFlow()

    val filteredConditions: StateFlow<List<DiseaseCondition>> =
        combine(_symptomQuery, _selectedBodySystem) { query, system ->
            catalogRepository.filterConditions(query, system)
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MILLIS),
            initialValue = catalogRepository.getAllConditions()
        )

    private val _drugQuery = MutableStateFlow("")
    val drugQuery: StateFlow<String> = _drugQuery.asStateFlow()

    private val _selectedDrugCategory = MutableStateFlow(DrugCategory.ALL)
    val selectedDrugCategory: StateFlow<DrugCategory> = _selectedDrugCategory.asStateFlow()

    private val _onlyHighRiskDrugs = MutableStateFlow(false)
    val onlyHighRiskDrugs: StateFlow<Boolean> = _onlyHighRiskDrugs.asStateFlow()

    val filteredDrugs: StateFlow<List<DrugInfo>> =
        combine(_drugQuery, _selectedDrugCategory, _onlyHighRiskDrugs) { query, category, onlyHighRisk ->
            catalogRepository.filterDrugs(query, category, onlyHighRisk)
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MILLIS),
            initialValue = catalogRepository.getAllDrugs()
        )

    val allDrugs: List<DrugInfo> = catalogRepository.getAllDrugs()
    val highRiskDrugCount: Int = allDrugs.count { it.isHighRisk }

    private val _selectedInteractionDrugIds = MutableStateFlow<Set<String>>(emptySet())
    val selectedInteractionDrugIds: StateFlow<Set<String>> = _selectedInteractionDrugIds.asStateFlow()

    val resolvedInteractions: StateFlow<List<ResolvedInteraction>> =
        _selectedInteractionDrugIds.map { ids ->
            catalogRepository.findInteractions(ids)
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MILLIS),
            initialValue = emptyList()
        )

    private val _aiInteractionState = MutableStateFlow<AiInteractionUiState>(AiInteractionUiState.Idle)
    val aiInteractionState: StateFlow<AiInteractionUiState> = _aiInteractionState.asStateFlow()

    private val _aiTriageState = MutableStateFlow<AiTriageUiState>(AiTriageUiState.Idle)
    val aiTriageState: StateFlow<AiTriageUiState> = _aiTriageState.asStateFlow()

    private val _chatMessages = MutableStateFlow<List<ChatTurn>>(emptyList())
    val chatMessages: StateFlow<List<ChatTurn>> = _chatMessages.asStateFlow()

    private val _streamingChatReply = MutableStateFlow<String?>(null)
    val streamingChatReply: StateFlow<String?> = _streamingChatReply.asStateFlow()

    private val _isChatSending = MutableStateFlow(false)
    val isChatSending: StateFlow<Boolean> = _isChatSending.asStateFlow()

    private val _chatError = MutableStateFlow<String?>(null)
    val chatError: StateFlow<String?> = _chatError.asStateFlow()

    private val _toastMessage = MutableSharedFlow<String>(extraBufferCapacity = 4)
    val toastMessage = _toastMessage.asSharedFlow()

    val bookmarksState: StateFlow<CloudListState<List<BookmarkItem>>> =
        localRepository.observeBookmarks()
            .map<List<BookmarkItem>, CloudListState<List<BookmarkItem>>> { CloudListState.Success(it) }
            .catch { error ->
                if (error is CancellationException) throw error
                Log.w(TAG, "Error observing bookmarks", error)
                emit(CloudListState.Error(error.localizedMessage ?: "خطا در خواندن نشان‌شده‌ها"))
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MILLIS),
                initialValue = CloudListState.Loading
            )

    val remindersState: StateFlow<CloudListState<List<MedicationReminder>>> =
        localRepository.observeReminders()
            .map<List<MedicationReminder>, CloudListState<List<MedicationReminder>>> { CloudListState.Success(it) }
            .catch { error ->
                if (error is CancellationException) throw error
                Log.w(TAG, "Error observing reminders", error)
                emit(CloudListState.Error(error.localizedMessage ?: "خطا در خواندن یادآورهای دارو"))
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MILLIS),
                initialValue = CloudListState.Loading
            )

    val symptomLogsState: StateFlow<CloudListState<List<SymptomLog>>> =
        localRepository.observeSymptomLogs()
            .map<List<SymptomLog>, CloudListState<List<SymptomLog>>> { CloudListState.Success(it) }
            .catch { error ->
                if (error is CancellationException) throw error
                Log.w(TAG, "Error observing symptom logs", error)
                emit(CloudListState.Error(error.localizedMessage ?: "خطا در خواندن سوابق تحلیل علایم"))
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MILLIS),
                initialValue = CloudListState.Loading
            )

    fun getConditionById(id: String): DiseaseCondition? = catalogRepository.getConditionById(id)

    fun getDrugById(id: String): DrugInfo? = catalogRepository.getDrugById(id)

    fun updateSymptomQuery(query: String) {
        _symptomQuery.value = query
    }

    fun selectBodySystem(system: BodySystem) {
        _selectedBodySystem.value = system
    }

    fun updateDrugQuery(query: String) {
        _drugQuery.value = query
    }

    fun selectDrugCategory(category: DrugCategory) {
        _selectedDrugCategory.value = category
    }

    fun toggleOnlyHighRiskDrugs() {
        _onlyHighRiskDrugs.value = !_onlyHighRiskDrugs.value
    }

    fun toggleInteractionDrug(drugId: String) {
        val current = _selectedInteractionDrugIds.value
        _selectedInteractionDrugIds.value = if (drugId in current) current - drugId else current + drugId
        _aiInteractionState.value = AiInteractionUiState.Idle
    }

    fun clearInteractionSelection() {
        _selectedInteractionDrugIds.value = emptySet()
        _aiInteractionState.value = AiInteractionUiState.Idle
    }

    private fun formatAiErrorMessage(e: Exception, defaultMsg: String): String {
        val hasNetworkCause = generateSequence<Throwable>(e) { it.cause }
            .any { it is UnknownHostException || it is IOException }
        val lower = e.message.orEmpty().lowercase()
        return if (hasNetworkCause || "network" in lower || "unable to resolve host" in lower || "failed to connect" in lower) {
            "اتصال اینترنت برقرار نیست؛ بخش‌های علایم، بانک داروها، تداخلات و یادآور دارو کاملاً آفلاین کار می‌کنند و دستیار هوشمند نیازمند اینترنت است."
        } else {
            e.localizedMessage ?: defaultMsg
        }
    }

    fun analyzeSelectedInteractionsWithAi() {
        val selected = allDrugs.filter { it.id in _selectedInteractionDrugIds.value }
        if (selected.size < 2) {
            _toastMessage.tryEmit("حداقل دو دارو برای تحلیل هوشمند تداخل انتخاب کنید.")
            return
        }
        viewModelScope.launch {
            _aiInteractionState.value = AiInteractionUiState.Loading
            try {
                val descriptions = selected.map { "${it.nameFa} (${it.latinName})" }
                val finalReply = aiRepository.streamDrugInteractionAnalysis(descriptions) { partial ->
                    _aiInteractionState.value = AiInteractionUiState.Streaming(partial)
                }
                if (finalReply.isNotBlank()) {
                    _aiInteractionState.value = AiInteractionUiState.Success(finalReply)
                } else {
                    _aiInteractionState.value = AiInteractionUiState.Error("پاسخی از سرویس هوش مصنوعی دریافت نشد.")
                }
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "AI drug interaction analysis timed out", e)
                _aiInteractionState.value = AiInteractionUiState.Error("زمان پاسخ‌گویی به پایان رسید. لطفاً دوباره تلاش کنید.")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "AI drug interaction analysis failed", e)
                _aiInteractionState.value = AiInteractionUiState.Error(
                    formatAiErrorMessage(e, "خطا در تحلیل هوشمند تداخل دارویی")
                )
            }
        }
    }

    fun analyzeSymptomsWithAi(symptoms: String, durationFa: String, severityFa: String) {
        val clean = symptoms.trim()
        if (clean.isEmpty()) {
            _toastMessage.tryEmit("لطفاً علایم خود را وارد کنید.")
            return
        }
        viewModelScope.launch {
            _aiTriageState.value = AiTriageUiState.Loading
            try {
                val result = aiRepository.analyzeSymptoms(clean, durationFa, severityFa)
                _aiTriageState.value = AiTriageUiState.Success(
                    symptomsInput = clean,
                    result = result,
                    saved = false
                )
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "AI symptom triage timed out", e)
                _aiTriageState.value = AiTriageUiState.Error("زمان پاسخ‌گویی سرویس هوشمند به پایان رسید. دوباره تلاش کنید.")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "AI symptom triage failed", e)
                _aiTriageState.value = AiTriageUiState.Error(
                    formatAiErrorMessage(e, "خطا در تحلیل هوشمند علایم")
                )
            }
        }
    }

    fun saveCurrentTriageToLocal() {
        val current = _aiTriageState.value as? AiTriageUiState.Success ?: return
        if (current.saved) return
        viewModelScope.launch {
            val summary = current.symptomsInput.take(600)
            localRepository.saveSymptomLog(summary, current.result)
                .onSuccess {
                    _aiTriageState.value = current.copy(saved = true)
                    _toastMessage.tryEmit("تحلیل علایم روی دستگاه ذخیره شد.")
                }
                .onFailure { error ->
                    _toastMessage.tryEmit(error.localizedMessage ?: "خطا در ذخیره تحلیل علایم")
                }
        }
    }

    fun sendChatMessage(message: String) {
        val clean = message.trim()
        if (clean.isEmpty() || _isChatSending.value) return
        val historySnapshot = _chatMessages.value
        val userTurn = ChatTurn(id = "u_${System.currentTimeMillis()}", isUser = true, text = clean)
        _chatMessages.value = historySnapshot + userTurn
        _chatError.value = null
        _isChatSending.value = true
        _streamingChatReply.value = ""

        viewModelScope.launch {
            try {
                val reply = aiRepository.streamChatReply(historySnapshot, clean) { partial ->
                    _streamingChatReply.value = partial
                }
                _streamingChatReply.value = null
                _isChatSending.value = false
                if (reply.isNotBlank()) {
                    _chatMessages.value = _chatMessages.value + ChatTurn(
                        id = "m_${System.currentTimeMillis()}",
                        isUser = false,
                        text = reply
                    )
                } else {
                    _chatError.value = "پاسخ خالی دریافت شد."
                }
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "AI medical chat timed out", e)
                _streamingChatReply.value = null
                _isChatSending.value = false
                _chatError.value = "زمان پاسخ‌گویی به پایان رسید. دوباره ارسال کنید."
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "AI medical chat failed", e)
                _streamingChatReply.value = null
                _isChatSending.value = false
                _chatError.value = formatAiErrorMessage(e, "خطا در گفتگو با دستیار هوشمند")
            }
        }
    }

    fun clearChatHistory() {
        _chatMessages.value = emptyList()
        _streamingChatReply.value = null
        _chatError.value = null
    }

    fun toggleConditionBookmark(condition: DiseaseCondition, currentlyBookmarked: Boolean) {
        viewModelScope.launch {
            localRepository.toggleBookmark(
                targetId = condition.id,
                type = BookmarkType.CONDITION,
                titleFa = condition.nameFa,
                subtitleLatin = condition.latinName,
                categoryFa = condition.system.labelFa,
                currentlyBookmarked = currentlyBookmarked
            ).onSuccess {
                _toastMessage.tryEmit(if (currentlyBookmarked) "از نشان‌شده‌ها حذف شد." else "بیماری نشان شد.")
            }.onFailure { error ->
                _toastMessage.tryEmit(error.localizedMessage ?: "خطا در تغییر نشان‌شده")
            }
        }
    }

    fun toggleDrugBookmark(drug: DrugInfo, currentlyBookmarked: Boolean) {
        viewModelScope.launch {
            localRepository.toggleBookmark(
                targetId = drug.id,
                type = BookmarkType.DRUG,
                titleFa = drug.nameFa,
                subtitleLatin = drug.latinName,
                categoryFa = drug.category.labelFa,
                currentlyBookmarked = currentlyBookmarked
            ).onSuccess {
                _toastMessage.tryEmit(if (currentlyBookmarked) "از نشان‌شده‌ها حذف شد." else "دارو نشان شد.")
            }.onFailure { error ->
                _toastMessage.tryEmit(error.localizedMessage ?: "خطا در تغییر نشان‌شده")
            }
        }
    }

    fun removeBookmark(bookmark: BookmarkItem) {
        viewModelScope.launch {
            localRepository.toggleBookmark(
                targetId = bookmark.targetId,
                type = BookmarkType.fromRaw(bookmark.itemType),
                titleFa = bookmark.titleFa,
                subtitleLatin = bookmark.subtitleLatin,
                categoryFa = bookmark.categoryFa,
                currentlyBookmarked = true
            ).onFailure { error ->
                _toastMessage.tryEmit(error.localizedMessage ?: "خطا در حذف نشان‌شده")
            }
        }
    }

    fun addReminder(
        drugNameFa: String,
        latinName: String,
        dosageNote: String,
        hour: Int,
        minute: Int,
        frequencyLabel: String,
        onScheduled: (MedicationReminder) -> Unit
    ) {
        viewModelScope.launch {
            localRepository.addReminder(
                drugNameFa = drugNameFa,
                latinName = latinName,
                dosageNote = dosageNote,
                hour = hour,
                minute = minute,
                frequencyLabel = frequencyLabel
            ).onSuccess { reminder ->
                onScheduled(reminder)
                _toastMessage.tryEmit("یادآور دارو روی دستگاه ثبت شد.")
            }.onFailure { error ->
                _toastMessage.tryEmit(error.localizedMessage ?: "خطا در ثبت یادآور")
            }
        }
    }

    fun toggleReminder(reminder: MedicationReminder, enabled: Boolean, onUpdated: (MedicationReminder) -> Unit) {
        viewModelScope.launch {
            localRepository.toggleReminderEnabled(reminder.id, enabled)
                .onSuccess {
                    onUpdated(reminder.copy(enabled = enabled))
                }
                .onFailure { error ->
                    _toastMessage.tryEmit(error.localizedMessage ?: "خطا در تغییر وضعیت یادآور")
                }
        }
    }

    fun deleteReminder(reminderId: String, onDeleted: () -> Unit) {
        viewModelScope.launch {
            localRepository.deleteReminder(reminderId)
                .onSuccess {
                    onDeleted()
                    _toastMessage.tryEmit("یادآور حذف شد.")
                }
                .onFailure { error ->
                    _toastMessage.tryEmit(error.localizedMessage ?: "خطا در حذف یادآور")
                }
        }
    }

    fun deleteSymptomLog(logId: String) {
        viewModelScope.launch {
            localRepository.deleteSymptomLog(logId)
                .onSuccess { _toastMessage.tryEmit("سابقه حذف شد.") }
                .onFailure { error ->
                    _toastMessage.tryEmit(error.localizedMessage ?: "خطا در حذف سابقه")
                }
        }
    }

    private companion object {
        const val TAG = "NabzYarVM"
        const val STOP_TIMEOUT_MILLIS = 5000L
    }
}
