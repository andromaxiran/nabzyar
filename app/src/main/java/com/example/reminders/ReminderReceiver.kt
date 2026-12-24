package com.example.reminders

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import com.example.MainActivity
import com.example.R

class ReminderReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val drugNameFa = intent.getStringExtra(EXTRA_DRUG_NAME_FA).orEmpty().ifBlank { "داروی شما" }
        val latinName = intent.getStringExtra(EXTRA_LATIN_NAME).orEmpty()
        val dosageNote = intent.getStringExtra(EXTRA_DOSAGE_NOTE).orEmpty()
        val notificationId = intent.getIntExtra(EXTRA_NOTIFICATION_ID, 1001)

        showReminderNotification(context, notificationId, drugNameFa, latinName, dosageNote)
    }

    companion object {
        const val CHANNEL_ID = "nabzyar_medication_reminders"
        const val EXTRA_DRUG_NAME_FA = "extra_drug_name_fa"
        const val EXTRA_LATIN_NAME = "extra_latin_name"
        const val EXTRA_DOSAGE_NOTE = "extra_dosage_note"
        const val EXTRA_NOTIFICATION_ID = "extra_notification_id"

        fun ensureChannel(context: Context) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                val manager = context.getSystemService(NotificationManager::class.java)
                val existing = manager.getNotificationChannel(CHANNEL_ID)
                if (existing == null) {
                    val channel = NotificationChannel(
                        CHANNEL_ID,
                        "یادآور مصرف دارو",
                        NotificationManager.IMPORTANCE_HIGH
                    ).apply {
                        description = "اعلان‌های یادآور زمان مصرف دارو در نبض‌یار"
                    }
                    manager.createNotificationChannel(channel)
                }
            }
        }

        fun showReminderNotification(
            context: Context,
            notificationId: Int,
            drugNameFa: String,
            latinName: String,
            dosageNote: String
        ) {
            ensureChannel(context)
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                val granted = ContextCompat.checkSelfPermission(
                    context,
                    Manifest.permission.POST_NOTIFICATIONS
                ) == PackageManager.PERMISSION_GRANTED
                if (!granted) return
            }

            val launchIntent = Intent(context, MainActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
            }
            val contentPendingIntent = PendingIntent.getActivity(
                context,
                notificationId,
                launchIntent,
                PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
            )

            val title = if (latinName.isNotBlank()) {
                "یادآور مصرف دارو: $drugNameFa ($latinName)"
            } else {
                "یادآور مصرف دارو: $drugNameFa"
            }

            val notification = NotificationCompat.Builder(context, CHANNEL_ID)
                .setSmallIcon(R.drawable.ic_notification)
                .setContentTitle(title)
                .setContentText(dosageNote.ifBlank { "زمان مصرف داروی شما فرا رسیده است." })
                .setPriority(NotificationCompat.PRIORITY_HIGH)
                .setAutoCancel(true)
                .setContentIntent(contentPendingIntent)
                .build()

            try {
                NotificationManagerCompat.from(context).notify(notificationId, notification)
            } catch (_: SecurityException) {
                // Permission revoked at runtime
            }
        }
    }
}
