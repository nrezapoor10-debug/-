package com.example.ui.reports

import android.content.Context
import android.os.Handler
import android.os.Looper
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * Log entry for speech events.
 */
data class VoiceEventLog(
    val time: String,
    val eventName: String,
    val errorCode: Int? = null,
    val textLength: Int? = null,
    val detail: String = ""
)

/**
 * State of the speech recognizer session.
 */
enum class DictationState(val persianLabel: String) {
    IDLE("متوقف شد"),
    CONNECTING("در حال اتصال به سرور زنده…"),
    AUTHORIZED("احراز هویت شد"),
    LISTENING("در حال شنیدن زنده…"),
    RECOGNIZING("در حال تشخیص…")
}

/**
 * Self-contained Realtime Speech Recognition engine using IoType WebSocket API.
 *
 * Implements:
 * - Real-time streaming to wss://iotype.com/socket/realtime with model io-fa
 * - Live partial text updates as the speaker talks without waiting for speech completion
 * - Finalized text committing cleanly to report with automatic space separation
 * - 20ms continuous audio framing (PCM 16-bit, little-endian, mono)
 * - Dynamic sample_rate negotiation from server reply
 * - Secure Flash Token and Access Token support with SharedPreferences persistence
 * - Sound-level metering (0..5 bars) and silence detector
 * - Fallback options (Google dialog / Keyboard mic) on errors
 * - 30-event diagnostic log for transparency and debugging
 */
class VoiceDictation(
    private val onAppendText: (String) -> Unit,
    private val onRequestFocusAndKeyboard: () -> Unit
) {
    private val mainHandler = Handler(Looper.getMainLooper())
    private val timeFormat = SimpleDateFormat("HH:mm:ss", Locale.getDefault())

    // UI States
    private val _isListening = MutableStateFlow(false)
    val isListening: StateFlow<Boolean> = _isListening.asStateFlow()

    private val _dictationState = MutableStateFlow(DictationState.IDLE)
    val dictationState: StateFlow<DictationState> = _dictationState.asStateFlow()

    private val _sessionNumber = MutableStateFlow(0)
    val sessionNumber: StateFlow<Int> = _sessionNumber.asStateFlow()

    private val _soundLevelBars = MutableStateFlow(0)
    val soundLevelBars: StateFlow<Int> = _soundLevelBars.asStateFlow()

    private val _isSilenceWarning = MutableStateFlow(false)
    val isSilenceWarning: StateFlow<Boolean> = _isSilenceWarning.asStateFlow()

    private val _partialText = MutableStateFlow("")
    val partialText: StateFlow<String> = _partialText.asStateFlow()

    private val _statusMessage = MutableStateFlow<String?>(null)
    val statusMessage: StateFlow<String?> = _statusMessage.asStateFlow()

    private val _showFallbackButtons = MutableStateFlow(false)
    val showFallbackButtons: StateFlow<Boolean> = _showFallbackButtons.asStateFlow()

    private val _isPermissionPermanentlyDenied = MutableStateFlow(false)
    val isPermissionPermanentlyDenied: StateFlow<Boolean> = _isPermissionPermanentlyDenied.asStateFlow()

    private val _eventLogs = MutableStateFlow<List<VoiceEventLog>>(emptyList())
    val eventLogs: StateFlow<List<VoiceEventLog>> = _eventLogs.asStateFlow()

    private val _showTokenConfigDialog = MutableStateFlow(false)
    val showTokenConfigDialog: StateFlow<Boolean> = _showTokenConfigDialog.asStateFlow()

    private var ioTypeService: IoTypeRealtimeService? = null

    init {
        ioTypeService = IoTypeRealtimeService(object : IoTypeListener {
            override fun onConnecting() {
                _dictationState.value = DictationState.CONNECTING
                _statusMessage.value = "در حال اتصال به سرویس تایپ صوتی زنده IoType…"
                addLog("اتصال به سرور زنده IoType")
            }

            override fun onAuthorized(sampleRate: Int, model: String) {
                _dictationState.value = DictationState.LISTENING
                _statusMessage.value = "متصل شد — با نرخ ${sampleRate}Hz در حال تبدیل همزمان گفتار…"
                addLog("احراز هویت موفقیت‌آمیز", detail = "مدل: $model | نرخ: ${sampleRate}Hz")
            }

            override fun onPartial(partialText: String) {
                if (!_isListening.value) return
                val trimmed = partialText.trim()
                _partialText.value = trimmed
                if (trimmed.isNotEmpty()) {
                    _statusMessage.value = "در حال صحبت…"
                    addLog("متن موقت (partial)", textLength = trimmed.length, detail = trimmed.take(20))
                }
            }

            override fun onFinal(finalText: String) {
                val clean = finalText.trim()
                _partialText.value = ""
                if (clean.isNotEmpty()) {
                    addLog("بخش نهایی دریافت شد (text)", textLength = clean.length, detail = clean.take(30))
                    onAppendText(clean)
                    _statusMessage.value = "ثبت شد: $clean"
                }
            }

            override fun onSoundLevel(bars: Int, rmsDb: Float) {
                if (_isListening.value) {
                    _soundLevelBars.value = bars
                }
            }

            override fun onSilenceWarning(isSilent: Boolean) {
                if (_isListening.value) {
                    _isSilenceWarning.value = isSilent
                }
            }

            override fun onError(errorMessage: String, isAuthError: Boolean) {
                addLog("خطا در ارتباط صوتی", detail = errorMessage)
                _statusMessage.value = errorMessage
                _soundLevelBars.value = 0
                _partialText.value = ""
                _showFallbackButtons.value = true

                if (isAuthError) {
                    _showTokenConfigDialog.value = true
                }
                stop()
            }

            override fun onClosed() {
                addLog("پایان نشست صوتی")
                _soundLevelBars.value = 0
                _dictationState.value = DictationState.IDLE
            }
        })
    }

    private fun addLog(eventName: String, errorCode: Int? = null, textLength: Int? = null, detail: String = "") {
        val entry = VoiceEventLog(
            time = timeFormat.format(Date()),
            eventName = eventName,
            errorCode = errorCode,
            textLength = textLength,
            detail = detail
        )
        val updated = (listOf(entry) + _eventLogs.value).take(30)
        _eventLogs.value = updated
    }

    fun openTokenConfig() {
        _showTokenConfigDialog.value = true
    }

    fun closeTokenConfig() {
        _showTokenConfigDialog.value = false
    }

    fun saveToken(context: Context, token: String, tokenType: String) {
        val prefs = context.getSharedPreferences("iotype_prefs", Context.MODE_PRIVATE)
        prefs.edit()
            .putString("token", token.trim())
            .putString("token_type", tokenType.trim())
            .apply()
        _showTokenConfigDialog.value = false
        _statusMessage.value = "توکن IoType ذخیره شد."
        addLog("ذخیره توکن IoType", detail = "نوع: $tokenType")
    }

    fun getToken(context: Context): Pair<String, String> {
        val prefs = context.getSharedPreferences("iotype_prefs", Context.MODE_PRIVATE)
        val token = prefs.getString("token", "").orEmpty()
        val type = prefs.getString("token_type", "flash_token") ?: "flash_token"
        return Pair(token, type)
    }

    fun toggle(context: Context) {
        if (_isListening.value) {
            stop()
            addLog("کاربر متوقف کرد")
        } else {
            start(context)
        }
    }

    fun start(context: Context) {
        val (token, tokenType) = getToken(context)

        // If no token is configured, prompt user to set token
        if (token.isBlank()) {
            _showTokenConfigDialog.value = true
            _statusMessage.value = "برای استفاده از تایپ صوتی زنده IoType، لطفاً توکن خود را وارد کنید."
            _showFallbackButtons.value = true
            addLog("درخواست توکن IoType")
            return
        }

        _isListening.value = true
        _dictationState.value = DictationState.CONNECTING
        _statusMessage.value = "در حال اتصال به سرور زنده IoType…"
        _partialText.value = ""
        _isSilenceWarning.value = false
        _isPermissionPermanentlyDenied.value = false
        _soundLevelBars.value = 0
        _sessionNumber.value = _sessionNumber.value + 1

        addLog("شروع ضبط زنده IoType (جلسه ${_sessionNumber.value})")

        ioTypeService?.start(token = token, tokenType = tokenType, model = IoTypeRealtimeService.MODEL_PERSIAN)
    }

    fun onPermissionDenied(permanently: Boolean) {
        stop()
        _isPermissionPermanentlyDenied.value = permanently
        _showFallbackButtons.value = true
        _statusMessage.value = if (permanently) {
            "دسترسی میکروفون به صورت دائمی رد شده است. لطفاً از بخش تنظیمات گوشی به برنامه دسترسی دهید."
        } else {
            "دسترسی میکروفون داده نشده است."
        }
        addLog("دسترسی میکروفون رد شد", detail = "دائمی: $permanently")
    }

    fun stop() {
        _isListening.value = false
        _dictationState.value = DictationState.IDLE
        _soundLevelBars.value = 0
        _partialText.value = ""
        ioTypeService?.stop()
    }
}
