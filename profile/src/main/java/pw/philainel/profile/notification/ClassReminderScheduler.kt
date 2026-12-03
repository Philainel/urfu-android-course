package pw.philainel.profile.notification

import android.app.Activity
import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.provider.Settings
import java.time.LocalDateTime
import java.time.LocalTime
import java.time.ZoneId

class ClassReminderScheduler(
	private val context: Context,
	private val activityClass: Class<out Activity>
) {
	private val alarmManager =
		context.getSystemService(Context.ALARM_SERVICE) as AlarmManager

	fun requestExactAlarmPermission() {
		val alarmManager = context.getSystemService(
			Context.ALARM_SERVICE
		) as AlarmManager

		if (!alarmManager.canScheduleExactAlarms()) {
			val intent = Intent(
				Settings.ACTION_REQUEST_SCHEDULE_EXACT_ALARM
			).apply {
				data = Uri.parse("package:${context.packageName}")
				addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
			}

			context.startActivity(intent)
		}
	}
	fun schedule(fullName: String, time: Int) {
		val localTime = LocalTime.of(
			time / 60,
			time % 60
		)

		val now = LocalDateTime.now()
		var scheduledTime = now
			.withHour(localTime.hour)
			.withMinute(localTime.minute)
			.withSecond(0)
			.withNano(0)

		// If today's time has already passed, schedule for tomorrow.
		if (!scheduledTime.isAfter(now)) {
			scheduledTime = scheduledTime.plusDays(1)
		}

		val intent = Intent(context, ClassReminderReceiver::class.java).apply {
			putExtra(EXTRA_FULL_NAME, fullName)
			putExtra(EXTRA_ACTIVITY_CLASS, activityClass.name)
		}

		val pendingIntent = PendingIntent.getBroadcast(
			context,
			REQUEST_CODE,
			intent,
			PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
		)

		alarmManager.setExactAndAllowWhileIdle(
			AlarmManager.RTC_WAKEUP,
			scheduledTime.atZone(ZoneId.systemDefault())
				.toInstant()
				.toEpochMilli(),
			pendingIntent
		)
	}

	fun cancel() {
		val intent = Intent(context, ClassReminderReceiver::class.java).apply {
			action = ACTION_CLASS_REMINDER
			data = Uri.parse("class-reminder://favorite-class")
		}

		val pendingIntent = PendingIntent.getBroadcast(
			context,
			REQUEST_CODE,
			intent,
			PendingIntent.FLAG_NO_CREATE or PendingIntent.FLAG_IMMUTABLE
		)

		pendingIntent?.let {
			alarmManager.cancel(it)
			it.cancel()
		}
	}

	companion object {
		const val ACTION_CLASS_REMINDER =
			"CLASS_REMINDER"

		const val EXTRA_FULL_NAME =
			"extra_full_name"

		private const val REQUEST_CODE = 1001

		const val EXTRA_ACTIVITY_CLASS = "extra_activity_class"
	}
}