package com.example.receiver

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.app.Service
import android.content.Context
import android.content.Intent
import android.content.pm.ServiceInfo
import android.media.AudioAttributes
import android.media.AudioManager
import android.media.MediaPlayer
import android.media.RingtoneManager
import android.net.Uri
import android.os.Build
import android.os.IBinder
import android.os.PowerManager
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import androidx.core.app.NotificationCompat
import com.example.MainActivity
import com.example.data.local.AppDatabase
import com.example.data.model.TimerCategory
import com.example.ui.timers.AlarmAlertActivity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class AlarmService : Service() {

    private var mediaPlayer: MediaPlayer? = null
    private var vibrator: Vibrator? = null
    private var wakeLock: PowerManager.WakeLock? = null
    private var currentTimerId: Long = -1L

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onCreate() {
        super.onCreate()
        val powerManager = getSystemService(Context.POWER_SERVICE) as? PowerManager
        wakeLock = powerManager?.newWakeLock(
            PowerManager.PARTIAL_WAKE_LOCK or PowerManager.ACQUIRE_CAUSES_WAKEUP,
            "NurseAssistant:AlarmWakeLock"
        )?.apply {
            setReferenceCounted(false)
        }

        vibrator = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            val vibratorManager = getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as? VibratorManager
            vibratorManager?.defaultVibrator
        } else {
            @Suppress("DEPRECATION")
            getSystemService(Context.VIBRATOR_SERVICE) as? Vibrator
        }
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        val action = intent?.action

        if (action == ACTION_DISMISS_ALARM) {
            val timerId = intent.getLongExtra(EXTRA_TIMER_ID, -1L)
            stopAlarm(timerId)
            return START_NOT_STICKY
        }

        if (action == ACTION_START_ALARM) {
            val timerId = intent.getLongExtra(EXTRA_TIMER_ID, -1L)
            val categoryKey = intent.getStringExtra(EXTRA_CATEGORY) ?: "MEDICATION"
            val label = intent.getStringExtra(EXTRA_LABEL) ?: ""

            currentTimerId = timerId
            startAlarm(timerId, categoryKey, label)
            return START_STICKY
        }

        return START_NOT_STICKY
    }

    private fun startAlarm(timerId: Long, categoryKey: String, label: String) {
        try {
            wakeLock?.acquire(10 * 60 * 1000L) // 10 minutes max safety limit
        } catch (e: Exception) {
            e.printStackTrace()
        }

        val category = TimerCategory.fromKey(categoryKey)

        // 1. Build and post Ongoing Notification in Foreground
        createNotificationChannel()
        val notification = buildAlarmNotification(timerId, category, label)

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            startForeground(
                NOTIFICATION_ID_OFFSET + (timerId.toInt().coerceAtLeast(1)),
                notification,
                ServiceInfo.FOREGROUND_SERVICE_TYPE_MEDIA_PLAYBACK
            )
        } else {
            startForeground(
                NOTIFICATION_ID_OFFSET + (timerId.toInt().coerceAtLeast(1)),
                notification
            )
        }

        // 2. Play Continuous Looping Alarm Sound
        playLoopingSound()

        // 3. Start Repeating Vibration
        startRepeatingVibration()

        // 4. Update Database
        if (timerId != -1L) {
            CoroutineScope(Dispatchers.IO).launch {
                try {
                    AppDatabase.getDatabase(applicationContext).timerDao().setAlarming(timerId, true)
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            }
        }
    }

    private fun playLoopingSound() {
        try {
            mediaPlayer?.stop()
            mediaPlayer?.release()
            mediaPlayer = null

            val alarmSoundUri: Uri = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_ALARM)
                ?: RingtoneManager.getDefaultUri(RingtoneManager.TYPE_RINGTONE)
                ?: RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION)

            mediaPlayer = MediaPlayer().apply {
                setDataSource(applicationContext, alarmSoundUri)
                setAudioAttributes(
                    AudioAttributes.Builder()
                        .setUsage(AudioAttributes.USAGE_ALARM)
                        .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                        .build()
                )
                isLooping = true
                setVolume(1.0f, 1.0f)
                prepare()
                start()
            }
        } catch (e: Exception) {
            e.printStackTrace()
            // Fallback: try default ringtone
            try {
                val fallbackUri = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_RINGTONE)
                mediaPlayer = MediaPlayer.create(applicationContext, fallbackUri)?.apply {
                    isLooping = true
                    start()
                }
            } catch (ex: Exception) {
                ex.printStackTrace()
            }
        }
    }

    private fun startRepeatingVibration() {
        val pattern = longArrayOf(0, 800, 400, 800, 400)
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                val effect = VibrationEffect.createWaveform(pattern, 0) // 0 = repeat indefinitely
                vibrator?.vibrate(effect)
            } else {
                @Suppress("DEPRECATION")
                vibrator?.vibrate(pattern, 0)
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun stopAlarm(timerId: Long) {
        try {
            mediaPlayer?.stop()
            mediaPlayer?.release()
            mediaPlayer = null
        } catch (e: Exception) {
            e.printStackTrace()
        }

        try {
            vibrator?.cancel()
        } catch (e: Exception) {
            e.printStackTrace()
        }

        try {
            if (wakeLock?.isHeld == true) {
                wakeLock?.release()
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }

        // Cancel notification & stop foreground
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            stopForeground(STOP_FOREGROUND_REMOVE)
        } else {
            @Suppress("DEPRECATION")
            stopForeground(true)
        }

        val targetId = if (timerId != -1L) timerId else currentTimerId
        if (targetId != -1L) {
            val notificationManager = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            notificationManager.cancel(NOTIFICATION_ID_OFFSET + targetId.toInt())

            CoroutineScope(Dispatchers.IO).launch {
                try {
                    AppDatabase.getDatabase(applicationContext).timerDao().dismissAlarm(targetId)
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            }
        }

        stopSelf()
    }

    private fun buildAlarmNotification(
        timerId: Long,
        category: TimerCategory,
        label: String
    ): Notification {
        val fullScreenIntent = Intent(this, AlarmAlertActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NO_USER_ACTION
            putExtra(EXTRA_TIMER_ID, timerId)
            putExtra(EXTRA_CATEGORY, category.key)
            putExtra(EXTRA_LABEL, label)
        }

        val fullScreenPendingIntent = PendingIntent.getActivity(
            this,
            timerId.toInt(),
            fullScreenIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        // Dismiss Action Intent
        val dismissIntent = Intent(this, AlarmDismissReceiver::class.java).apply {
            action = ACTION_DISMISS_ALARM
            putExtra(EXTRA_TIMER_ID, timerId)
        }

        val dismissPendingIntent = PendingIntent.getBroadcast(
            this,
            (timerId + 1000).toInt(),
            dismissIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val title = "موعد تایمر بالینی: ${category.persianName}"
        val body = if (label.isNotBlank()) {
            "$label — لطفاً پس از انجام کار، آلارم را قطع کنید"
        } else {
            "زمان تایمر ${category.persianName} به پایان رسید (در حال پخش تا زمان قطع توسط شما)"
        }

        return NotificationCompat.Builder(this, CHANNEL_ID)
            .setSmallIcon(android.R.drawable.ic_lock_idle_alarm)
            .setContentTitle(title)
            .setContentText(body)
            .setPriority(NotificationCompat.PRIORITY_MAX)
            .setCategory(NotificationCompat.CATEGORY_ALARM)
            .setVisibility(NotificationCompat.VISIBILITY_PUBLIC)
            .setOngoing(true)
            .setAutoCancel(false)
            .setContentIntent(fullScreenPendingIntent)
            .setFullScreenIntent(fullScreenPendingIntent, true)
            .addAction(
                android.R.drawable.ic_menu_close_clear_cancel,
                "قطع آلارم (خاموش کردن)",
                dismissPendingIntent
            )
            .build()
    }

    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val notificationManager = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            val channel = NotificationChannel(
                CHANNEL_ID,
                "زنگ هشدار مداوم تایمرهای بالینی",
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = "پخش پیوسته صدا و لرزش تا زمان فشردن دکمه قطع آلارم"
                enableVibration(true)
                setBypassDnd(true)
                lockscreenVisibility = Notification.VISIBILITY_PUBLIC
            }
            notificationManager.createNotificationChannel(channel)
        }
    }

    override fun onDestroy() {
        try {
            mediaPlayer?.stop()
            mediaPlayer?.release()
            mediaPlayer = null
        } catch (e: Exception) {
            e.printStackTrace()
        }

        try {
            vibrator?.cancel()
        } catch (e: Exception) {
            e.printStackTrace()
        }

        try {
            if (wakeLock?.isHeld == true) {
                wakeLock?.release()
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }

        super.onDestroy()
    }

    companion object {
        const val CHANNEL_ID = "clinical_alarm_service_channel"
        const val ACTION_START_ALARM = "com.example.action.START_ALARM"
        const val ACTION_DISMISS_ALARM = "com.example.action.DISMISS_ALARM"

        const val EXTRA_TIMER_ID = "extra_timer_id"
        const val EXTRA_CATEGORY = "extra_category"
        const val EXTRA_LABEL = "extra_label"

        const val NOTIFICATION_ID_OFFSET = 5000

        fun startAlarm(context: Context, timerId: Long, categoryKey: String, label: String) {
            val intent = Intent(context, AlarmService::class.java).apply {
                action = ACTION_START_ALARM
                putExtra(EXTRA_TIMER_ID, timerId)
                putExtra(EXTRA_CATEGORY, categoryKey)
                putExtra(EXTRA_LABEL, label)
            }
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                context.startForegroundService(intent)
            } else {
                context.startService(intent)
            }
        }

        fun stopAlarm(context: Context, timerId: Long) {
            val intent = Intent(context, AlarmService::class.java).apply {
                action = ACTION_DISMISS_ALARM
                putExtra(EXTRA_TIMER_ID, timerId)
            }
            context.startService(intent)
        }
    }
}
