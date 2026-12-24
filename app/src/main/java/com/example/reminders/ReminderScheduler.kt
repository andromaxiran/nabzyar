package com.example.reminders

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.util.Log
import com.example.model.MedicationReminder
import java.util.Calendar
import kotlin.math.abs

object ReminderScheduler {

    private const val TAG = "ReminderScheduler"

    fun scheduleDailyReminder(context: Context, reminder: MedicationReminder) {
        if (!reminder.enabled) {
            cancelReminder(context, reminder.id)
            return
        }
        try {
            val appContext = context.applicationContext
            val alarmManager = appContext.getSystemService(Context.ALARM_SERVICE) as? AlarmManager ?: return
            val requestCode = requestCodeFor(reminder.id)

            val intent = Intent(appContext, ReminderReceiver::class.java).apply {
                putExtra(ReminderReceiver.EXTRA_DRUG_NAME_FA, reminder.drugNameFa)
                putExtra(ReminderReceiver.EXTRA_LATIN_NAME, reminder.latinName)
                putExtra(ReminderReceiver.EXTRA_DOSAGE_NOTE, reminder.dosageNote)
                putExtra(ReminderReceiver.EXTRA_NOTIFICATION_ID, requestCode)
            }

            val pendingIntent = PendingIntent.getBroadcast(
                appContext,
                requestCode,
                intent,
                PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
            )

            val triggerAtMillis = Calendar.getInstance().apply {
                set(Calendar.HOUR_OF_DAY, reminder.hour.toInt().coerceIn(0, 23))
                set(Calendar.MINUTE, reminder.minute.toInt().coerceIn(0, 59))
                set(Calendar.SECOND, 0)
                set(Calendar.MILLISECOND, 0)
                if (timeInMillis <= System.currentTimeMillis()) {
                    add(Calendar.DAY_OF_YEAR, 1)
                }
            }.timeInMillis

            alarmManager.setInexactRepeating(
                AlarmManager.RTC_WAKEUP,
                triggerAtMillis,
                AlarmManager.INTERVAL_DAY,
                pendingIntent
            )
        } catch (t: Throwable) {
            Log.w(TAG, "Unable to schedule reminder alarm on this device", t)
        }
    }

    fun cancelReminder(context: Context, reminderId: String) {
        try {
            val appContext = context.applicationContext
            val alarmManager = appContext.getSystemService(Context.ALARM_SERVICE) as? AlarmManager ?: return
            val requestCode = requestCodeFor(reminderId)
            val intent = Intent(appContext, ReminderReceiver::class.java)
            val pendingIntent = PendingIntent.getBroadcast(
                appContext,
                requestCode,
                intent,
                PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_NO_CREATE
            )
            if (pendingIntent != null) {
                alarmManager.cancel(pendingIntent)
                pendingIntent.cancel()
            }
        } catch (t: Throwable) {
            Log.w(TAG, "Unable to cancel reminder alarm", t)
        }
    }

    fun syncReminders(context: Context, reminders: List<MedicationReminder>) {
        reminders.forEach { reminder ->
            if (reminder.enabled) {
                scheduleDailyReminder(context, reminder)
            } else {
                cancelReminder(context, reminder.id)
            }
        }
    }

    fun sendPreviewNotification(context: Context, reminder: MedicationReminder) {
        try {
            ReminderReceiver.showReminderNotification(
                context = context.applicationContext,
                notificationId = requestCodeFor(reminder.id),
                drugNameFa = reminder.drugNameFa,
                latinName = reminder.latinName,
                dosageNote = reminder.dosageNote
            )
        } catch (t: Throwable) {
            Log.w(TAG, "Unable to show preview notification", t)
        }
    }

    private fun requestCodeFor(reminderId: String): Int =
        abs(reminderId.hashCode()).coerceAtLeast(1000)
}
