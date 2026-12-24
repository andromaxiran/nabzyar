package com.example

import android.content.Context
import android.content.Intent
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.example.data.LocalHealthRepository
import com.example.data.local.NabzYarDatabase
import com.example.model.AiTriageResult
import com.example.model.BookmarkType
import com.example.model.MedicationReminder
import com.example.model.UrgencyLevel
import com.example.reminders.ReminderReceiver
import com.example.reminders.ReminderScheduler
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [29, 30, 31, 36])
class AppStartupRobolectricTest {

    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun `main activity launches directly into offline tabs without login gate`() {
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("nav_tab_symptoms").assertExists()
        composeRule.onNodeWithTag("nav_tab_drugs").assertExists()
        composeRule.onNodeWithTag("nav_tab_assistant").assertExists()
        composeRule.onNodeWithTag("nav_tab_saved").assertExists()
    }

    @Test
    fun `local room repository persists bookmarks reminders and symptom logs offline`() = runTest {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val db = Room.inMemoryDatabaseBuilder(context, NabzYarDatabase::class.java)
            .allowMainThreadQueries()
            .build()
        try {
            val repo = LocalHealthRepository(db.nabzYarDao())

            val bookmarkRes = repo.toggleBookmark(
                targetId = "acetaminophen",
                type = BookmarkType.DRUG,
                titleFa = "استامینوفن",
                subtitleLatin = "Acetaminophen",
                categoryFa = "مسکن و تب‌بر",
                currentlyBookmarked = false
            )
            assertTrue(bookmarkRes.isSuccess)
            assertEquals(1, repo.observeBookmarks().first().size)

            val reminderRes = repo.addReminder(
                drugNameFa = "متفورمین",
                latinName = "Metformin",
                dosageNote = "۱ عدد بعد از غذا",
                hour = 8,
                minute = 30,
                frequencyLabel = "روزی یک بار"
            )
            assertTrue(reminderRes.isSuccess)
            assertEquals(1, repo.observeReminders().first().size)

            val logRes = repo.saveSymptomLog(
                symptomsSummary = "تب و سردرد خفیف",
                result = AiTriageResult(
                    urgencyLevel = UrgencyLevel.ROUTINE,
                    urgencyLabelFa = "مراقبت خانگی",
                    possibleCauses = listOf("سرماخوردگی ویروسی"),
                    redFlags = listOf("تنگی نفس شدید"),
                    doctorQuestions = listOf("آیا نیاز به آزمایش هست؟"),
                    recommendedSpecialist = "پزشک عمومی",
                    selfCareAdvice = "استراحت و نوشیدن مایعات"
                )
            )
            assertTrue(logRes.isSuccess)
            assertEquals(1, repo.observeSymptomLogs().first().size)
        } finally {
            db.close()
        }
    }

    @Test
    fun `reminder receiver handles broadcast without crash`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val intent = Intent(context, ReminderReceiver::class.java).apply {
            putExtra(ReminderReceiver.EXTRA_DRUG_NAME_FA, "استامینوفن")
            putExtra(ReminderReceiver.EXTRA_LATIN_NAME, "Acetaminophen")
            putExtra(ReminderReceiver.EXTRA_DOSAGE_NOTE, "۱ عدد")
            putExtra(ReminderReceiver.EXTRA_NOTIFICATION_ID, 1001)
        }
        ReminderReceiver().onReceive(context, intent)
    }

    @Test
    fun `reminder scheduler schedules without crash`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val reminder = MedicationReminder(
            id = "rem_1",
            drugNameFa = "متفورمین",
            latinName = "Metformin",
            dosageNote = "۱ عدد بعد از غذا",
            hour = 9L,
            minute = 30L,
            frequencyLabel = "روزی یک بار",
            enabled = true
        )
        ReminderScheduler.scheduleDailyReminder(context, reminder)
    }
}
