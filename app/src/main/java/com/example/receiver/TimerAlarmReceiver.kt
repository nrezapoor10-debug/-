package com.example.receiver

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.example.data.local.AppDatabase
import com.example.data.model.TimerCategory
import com.example.ui.timers.AlarmAlertActivity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class TimerAlarmReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        val timerId = intent.getLongExtra(EXTRA_TIMER_ID, -1L)
        val categoryKey = intent.getStringExtra(EXTRA_CATEGORY) ?: "MEDICATION"
        val label = intent.getStringExtra(EXTRA_LABEL) ?: ""

        val category = TimerCategory.fromKey(categoryKey)

        // 1. Mark alarming in database (persisted immediately)
        if (timerId != -1L) {
            val pendingResult = goAsync()
            CoroutineScope(Dispatchers.IO).launch {
                try {
                    AppDatabase.getDatabase(context).timerDao().setAlarming(timerId, true)
                } catch (e: Exception) {
                    e.printStackTrace()
                } finally {
                    pendingResult.finish()
                }
            }
        }

        // 2. Start Foreground Alarm Service (Continuous looping sound & repeating vibration & ongoing notification)
        AlarmService.startAlarm(context, timerId, category.key, label)

        // 3. Launch Full-Screen Alarm Alert Activity
        try {
            val alertIntent = Intent(context, AlarmAlertActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
                putExtra(AlarmService.EXTRA_TIMER_ID, timerId)
                putExtra(AlarmService.EXTRA_CATEGORY, category.key)
                putExtra(AlarmService.EXTRA_LABEL, label)
            }
            context.startActivity(alertIntent)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    companion object {
        const val EXTRA_TIMER_ID = "extra_timer_id"
        const val EXTRA_CATEGORY = "extra_category"
        const val EXTRA_LABEL = "extra_label"
    }
}
