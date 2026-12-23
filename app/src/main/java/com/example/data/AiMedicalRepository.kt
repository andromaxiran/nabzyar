package com.example.data

import android.util.Log
import com.example.model.AiTriageResult
import com.example.model.ChatTurn
import com.example.model.UrgencyLevel
import com.google.firebase.Firebase
import com.google.firebase.ai.GenerativeModel
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.QuotaExceededException
import com.google.firebase.ai.type.RequestTimeoutException
import com.google.firebase.ai.type.Schema
import com.google.firebase.ai.type.ServerException
import com.google.firebase.ai.type.ThinkingLevel
import com.google.firebase.ai.type.content
import com.google.firebase.ai.type.generationConfig
import com.google.firebase.ai.type.thinkingConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withTimeout
import org.json.JSONObject

private const val AI_TAG = "AiMedicalRepo"
private const val PRIMARY_MODEL = "gemini-4-hydrogen"
private const val FALLBACK_MODEL = "gemini-3.5-flash-lite"
private const val PRIMARY_TIMEOUT_MS = 25_000L
private const val FALLBACK_TIMEOUT_MS = 35_000L

private val TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:429|503|504)\\b")
private val NON_TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:400|401|403)\\b")
private val TRANSIENT_SERVER_ERROR_PHRASES = listOf(
    "unavailable",
    "overloaded",
    "high demand",
    "resource exhausted",
    "resource_exhausted",
    "quota",
    "rate limit",
    "too many requests",
    "deadline exceeded",
)

class AiMedicalRepository {

    private val medicalSystemInstruction = content {
        text(
            """
            شما دستیار آموزشی سلامت و داروشناسی اپلیکیشن فارسی «نبض‌یار» هستید.
            قوانین پاسخ‌دهی:
            1. همیشه به زبان فارسی روان، محترمانه، علمی و قابل فهم پاسخ دهید.
            2. هنگام اشاره به هر دارو، حتماً نام علمی لاتین آن را در پرانتز یا کنار نام فارسی ذکر کنید (مثلاً استامینوفن (Acetaminophen)).
            3. هرگز تشخیص قطعی پزشکی ندهید و دارو تجویز نکنید؛ همیشه یادآوری کنید که اطلاعات جنبه آموزشی دارد و جایگزین ویزیت پزشک یا داروساز نیست.
            4. اگر علامت‌ها نشان‌دهنده اورژانس هستند (درد قفسه سینه، تنگی نفس شدید، علایم سکته، خونریزی شدید)، در اولین جمله مراجعه فوری به اورژانس ۱۱۵ را توصیه کنید.
            """.trimIndent()
        )
    }

    private val triageSchema = Schema.obj(
        properties = mapOf(
            "urgencyLevel" to Schema.enumeration(
                values = listOf("ROUTINE", "SOON", "URGENT"),
                description = "Urgency triage level: ROUTINE, SOON, or URGENT"
            ),
            "urgencyLabelFa" to Schema.string(
                description = "Short Persian summary label for the urgency level"
            ),
            "possibleCauses" to Schema.array(
                items = Schema.string(),
                description = "3 to 5 probable educational causes in Persian"
            ),
            "redFlags" to Schema.array(
                items = Schema.string(),
                description = "3 to 5 warning signs requiring immediate emergency care in Persian"
            ),
            "doctorQuestions" to Schema.array(
                items = Schema.string(),
                description = "2 to 4 useful questions for the user to ask their physician in Persian"
            ),
            "recommendedSpecialist" to Schema.string(
                description = "Recommended medical specialty in Persian"
            ),
            "selfCareAdvice" to Schema.string(
                description = "Safe general supportive care advice in Persian without prescribing drugs"
            )
        )
    )

    private fun createTriageModel(modelName: String, level: ThinkingLevel): GenerativeModel =
        Firebase.ai.generativeModel(
            modelName = modelName,
            generationConfig = generationConfig {
                responseMimeType = "application/json"
                responseSchema = triageSchema
                maxOutputTokens = 4096
                thinkingConfig = thinkingConfig {
                    thinkingLevel = level
                }
            },
            systemInstruction = medicalSystemInstruction
        )

    private fun createTextModel(modelName: String, level: ThinkingLevel): GenerativeModel =
        Firebase.ai.generativeModel(
            modelName = modelName,
            generationConfig = generationConfig {
                thinkingConfig = thinkingConfig {
                    thinkingLevel = level
                }
            },
            systemInstruction = medicalSystemInstruction
        )

    private val primaryTriageModel by lazy {
        createTriageModel(PRIMARY_MODEL, ThinkingLevel.LOW)
    }

    private val fallbackTriageModel by lazy {
        createTriageModel(FALLBACK_MODEL, ThinkingLevel.MINIMAL)
    }

    private val primaryChatModel by lazy {
        createTextModel(PRIMARY_MODEL, ThinkingLevel.LOW)
    }

    private val fallbackChatModel by lazy {
        createTextModel(FALLBACK_MODEL, ThinkingLevel.MINIMAL)
    }

    private fun isTransientAiFailure(e: Exception): Boolean {
        if (e is RequestTimeoutException || e is QuotaExceededException) {
            return true
        }
        if (e is ServerException) {
            val message = e.message.orEmpty().lowercase()
            if ("app check" in message || NON_TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(message)) {
                return false
            }
            return TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(message) ||
                TRANSIENT_SERVER_ERROR_PHRASES.any { phrase -> phrase in message }
        }
        return false
    }

    private suspend fun <T> runWithFallback(
        primary: GenerativeModel,
        fallback: GenerativeModel,
        block: suspend (GenerativeModel) -> T
    ): T {
        try {
            return withTimeout(PRIMARY_TIMEOUT_MS) { block(primary) }
        } catch (e: TimeoutCancellationException) {
            currentCoroutineContext().ensureActive()
            Log.w(AI_TAG, "Primary model timed out after ${PRIMARY_TIMEOUT_MS}ms; failing over", e)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            if (!isTransientAiFailure(e)) {
                throw e
            }
            Log.w(AI_TAG, "Primary model hit transient error; failing over", e)
        }
        return withTimeout(FALLBACK_TIMEOUT_MS) { block(fallback) }
    }

    suspend fun analyzeSymptoms(
        symptoms: String,
        durationFa: String,
        severityFa: String
    ): AiTriageResult {
        val prompt = """
            علایم گزارش‌شده توسط کاربر: $symptoms
            مدت زمان بروز: $durationFa
            شدت علامت از دید کاربر: $severityFa

            لطفاً ارزیابی آموزشی و ساختاریافته (تریاژ اولیه، علل احتمالی، علایم هشدار، سوالات مفید برای پزشک، تخصص پیشنهادی و مراقبت عمومی ایمن) را در قالب JSON مطابق اسکیما برگردانید.
        """.trimIndent()

        val jsonString = runWithFallback(
            primary = primaryTriageModel,
            fallback = fallbackTriageModel
        ) { model ->
            val buffer = StringBuilder()
            model.generateContentStream(prompt).collect { chunk ->
                buffer.append(chunk.text.orEmpty())
            }
            buffer.toString()
        }

        if (jsonString.isBlank()) {
            throw IllegalStateException("پاسخ خالی از سرویس هوش مصنوعی دریافت شد.")
        }

        val json = JSONObject(jsonString)
        val urgency = UrgencyLevel.fromRaw(json.optString("urgencyLevel", "SOON"))
        val causesArray = json.optJSONArray("possibleCauses")
        val causes = if (causesArray != null) {
            (0 until causesArray.length()).map { causesArray.optString(it) }.filter { it.isNotBlank() }
        } else emptyList()

        val flagsArray = json.optJSONArray("redFlags")
        val flags = if (flagsArray != null) {
            (0 until flagsArray.length()).map { flagsArray.optString(it) }.filter { it.isNotBlank() }
        } else emptyList()

        val questionsArray = json.optJSONArray("doctorQuestions")
        val questions = if (questionsArray != null) {
            (0 until questionsArray.length()).map { questionsArray.optString(it) }.filter { it.isNotBlank() }
        } else emptyList()

        return AiTriageResult(
            urgencyLevel = urgency,
            urgencyLabelFa = json.optString("urgencyLabelFa", urgency.labelFa).ifBlank { urgency.labelFa },
            possibleCauses = causes,
            redFlags = flags,
            doctorQuestions = questions,
            recommendedSpecialist = json.optString("recommendedSpecialist", "پزشک عمومی یا داخلی"),
            selfCareAdvice = json.optString("selfCareAdvice", "")
        )
    }

    suspend fun streamChatReply(
        history: List<ChatTurn>,
        userMessage: String,
        onPartialText: (String) -> Unit
    ): String {
        val chatHistory = history.map { turn ->
            content(role = if (turn.isUser) "user" else "model") {
                text(turn.text)
            }
        }
        return runWithFallback(
            primary = primaryChatModel,
            fallback = fallbackChatModel
        ) { model ->
            val chat = model.startChat(history = chatHistory)
            val buffer = StringBuilder()
            chat.sendMessageStream(userMessage).collect { chunk ->
                val delta = chunk.text
                if (!delta.isNullOrEmpty()) {
                    buffer.append(delta)
                    onPartialText(buffer.toString())
                }
            }
            buffer.toString()
        }
    }

    suspend fun streamDrugInteractionAnalysis(
        drugDescriptions: List<String>,
        onPartialText: (String) -> Unit
    ): String {
        val prompt = """
            کاربر قصد بررسی تداخل احتمالی میان داروهای زیر را دارد:
            ${drugDescriptions.joinToString(separator = "\n- ", prefix = "- ")}

            لطفاً به زبان فارسی دقیق و مختصر موارد زیر را بررسی کنید:
            ۱. آیا تداخل دارویی مهمی میان این داروها وجود دارد؟ (شدت: خفیف / متوسط / شدید)
            ۲. مکانیسم یا ریسک بالینی آن چیست؟
            ۳. چه توصیه ایمنی و احتیاطی (مثل فاصله زمانی مصرف یا نیاز به مشورت پزشک/داروساز) پیشنهاد می‌شود؟
        """.trimIndent()

        return runWithFallback(
            primary = primaryChatModel,
            fallback = fallbackChatModel
        ) { model ->
            val buffer = StringBuilder()
            model.generateContentStream(prompt).collect { chunk ->
                val delta = chunk.text
                if (!delta.isNullOrEmpty()) {
                    buffer.append(delta)
                    onPartialText(buffer.toString())
                }
            }
            buffer.toString()
        }
    }
}
