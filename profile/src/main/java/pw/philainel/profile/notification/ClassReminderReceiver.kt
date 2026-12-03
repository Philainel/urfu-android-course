package pw.philainel.profile.notification

import android.Manifest
import android.R
import android.app.Activity
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import androidx.annotation.RequiresPermission
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat

class ClassReminderReceiver : BroadcastReceiver() {
	@RequiresPermission(Manifest.permission.POST_NOTIFICATIONS)
	override fun onReceive(context: Context, intent: Intent) {
		val fullName = intent.getStringExtra(
			ClassReminderScheduler.EXTRA_FULL_NAME
		).orEmpty()

		createNotificationChannel(context)

		val activityClassName = intent.getStringExtra(
			ClassReminderScheduler.EXTRA_ACTIVITY_CLASS
		) ?: return

		val activityIntent = Intent().apply {
			setClassName(context.packageName, activityClassName)
			flags = Intent.FLAG_ACTIVITY_NEW_TASK or
					Intent.FLAG_ACTIVITY_CLEAR_TOP
		}

		val contentIntent = PendingIntent.getActivity(
			context,
			1002,
			activityIntent,
			PendingIntent.FLAG_UPDATE_CURRENT or
					PendingIntent.FLAG_IMMUTABLE
		)

		val notification = NotificationCompat.Builder(
			context,
			CHANNEL_ID
		)
			.setSmallIcon(R.drawable.ic_dialog_info)
			.setContentTitle("Любимая пара начинается!")
			.setContentText(
				if (fullName.isNotBlank()) {
					"$fullName, пора на пару!"
				} else {
					"Пора на пару!"
				}
			)
			.setPriority(NotificationCompat.PRIORITY_HIGH)
			.setAutoCancel(true)
			.setContentIntent(contentIntent)
			.build()

		NotificationManagerCompat.from(context).notify(
			NOTIFICATION_ID,
			notification
		)
	}

	private fun createNotificationChannel(context: Context) {
		val channel = NotificationChannel(
			CHANNEL_ID,
			"Напоминания о парах",
			NotificationManager.IMPORTANCE_HIGH
		).apply {
			description = "Напоминания о начале любимой пары"
		}

		val manager = context.getSystemService(
			Context.NOTIFICATION_SERVICE
		) as NotificationManager

		manager.createNotificationChannel(channel)
	}

	companion object {
		private const val CHANNEL_ID = "class_reminders"
		private const val NOTIFICATION_ID = 1001
	}
}