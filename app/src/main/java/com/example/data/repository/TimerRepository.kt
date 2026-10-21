package com.example.data.repository

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import com.example.data.local.TimerDao
import com.example.data.model.ClinicalTimer
import com.example.data.model.TimerCategory
import com.example.receiver.AlarmService
import com.example.receiver.TimerAlarmReceiver
import kotlinx.coroutines.flow.Flow

class TimerRepository(
    private val context: Context,
    private val timerDao: TimerDao
) {
    val activeTimers: Flow<List<ClinicalTimer>> = timerDao.getActiveTimers()

    suspend fun startTimer(category: TimerCategory, durationMinutes: Int, label: String): Long {
        val now = System.currentTimeMillis()
        val durationMillis = durationMinutes * 60 * 1000L
        val endTimeMillis = now + durationMillis

        val timer = ClinicalTimer(
            category = category.key,
            label = label.trim(),
            durationMinutes = durationMinutes,
            startTimeMillis = now,
            endTimeMillis = endTimeMillis,
            isCompleted = false,
            isCancelled = false,
            isAlarming = false
        )

        val timerId = timerDao.insertTimer(timer)

        // Schedule AlarmManager
        scheduleAlarm(timerId, category, label.trim(), endTimeMillis)

        return timerId
    }

    suspend fun cancelTimer(timerId: Long) {
        cancelAlarm(timerId)
        AlarmService.stopAlarm(context, timerId)
        timerDao.cancelTimer(timerId)
    }

    suspend fun dismissAlarm(timerId: Long) {
        AlarmService.stopAlarm(context, timerId)
        timerDao.dismissAlarm(timerId)
    }

    private fun scheduleAlarm(
        timerId: Long,
        category: TimerCategory,
        label: String,
        triggerAtMillis: Long
    ) {
        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager

        val intent = Intent(context, TimerAlarmReceiver::class.java).apply {
            putExtra(TimerAlarmReceiver.EXTRA_TIMER_ID, timerId)
            putExtra(TimerAlarmReceiver.EXTRA_CATEGORY, category.key)
            putExtra(TimerAlarmReceiver.EXTRA_LABEL, label)
        }

        val pendingIntent = PendingIntent.getBroadcast(
            context,
            timerId.toInt(),
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                alarmManager.setExactAndAllowWhileIdle(
                    AlarmManager.RTC_WAKEUP,
                    triggerAtMillis,
                    pendingIntent
                )
            } else {
                alarmManager.setExact(
                    AlarmManager.RTC_WAKEUP,
                    triggerAtMillis,
                    pendingIntent
                )
            }
        } catch (e: Exception) {
            // Fallback if exact alarm permission is restricted on Android 12+
            alarmManager.set(
                AlarmManager.RTC_WAKEUP,
                triggerAtMillis,
                pendingIntent
            )
        }
    }

    private fun cancelAlarm(timerId: Long) {
        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
        val intent = Intent(context, TimerAlarmReceiver::class.java)

        val pendingIntent = PendingIntent.getBroadcast(
            context,
            timerId.toInt(),
            intent,
            PendingIntent.FLAG_NO_CREATE or PendingIntent.FLAG_IMMUTABLE
        )

        if (pendingIntent != null) {
            alarmManager.cancel(pendingIntent)
            pendingIntent.cancel()
        }
    }
}
