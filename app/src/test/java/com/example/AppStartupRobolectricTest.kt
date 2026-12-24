package com.example

import android.content.Context
import android.content.Intent
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.test.core.app.ApplicationProvider
import com.example.reminders.ReminderReceiver
import com.example.reminders.ReminderScheduler
import com.example.model.MedicationReminder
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
    fun `main activity launches and renders without crash`() {
        composeRule.waitForIdle()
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
            userId = "u1",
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
