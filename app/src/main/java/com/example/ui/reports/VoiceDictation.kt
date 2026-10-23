package com.example.ui.reports

import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.os.SystemClock
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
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
    LISTENING("در حال شنیدن…"),
    RECOGNIZING("در حال تشخیص…")
}

/**
 * Self-contained Speech Recognition engine for clinical report dictation.
 *
 * Runs exclusively on the Main thread.
 * Supports:
 * - Single SpeechRecognizer lifecycle with default & explicit Google fallbacks
 * - Automatic session continuation (restart after 300ms on results or timeouts 6/7)
 * - Single retry on busy (error 8) after recreating recognizer
 * - 5-bar sound level meter updated <= 10 times/sec with 8-second silence detector
 * - Fallback triggers (after 3 empty sessions or unrecoverable error)
 * - Event logging of the last 30 events for user inspection and debugging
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

    // Internal Recognizer state
    private var speechRecognizer: SpeechRecognizer? = null
    private var isSessionActive = false
    private var hasRetriedError8 = false
    private var hasRetriedWithGoogleService = false

    // Rms and Silence Tracking
    private var lastRmsUpdateTime = 0L
    private var lastAudibleSoundTime = 0L
    private val silenceCheckRunnable = object : Runnable {
        override fun run() {
            if (_isListening.value) {
                val now = SystemClock.elapsedRealtime()
                if (lastAudibleSoundTime > 0L && (now - lastAudibleSoundTime >= 8000L)) {
                    _isSilenceWarning.value = true
                }
                mainHandler.postDelayed(this, 1000L)
            }
        }
    }

    // Empty sessions counter (resets when valid text received)
    private var consecutiveEmptySessions = 0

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

    fun toggle(context: Context) {
        if (_isListening.value) {
            stop()
            addLog("کاربر متوقف کرد")
        } else {
            start(context)
        }
    }

    fun start(context: Context) {
        if (!SpeechRecognizer.isRecognitionAvailable(context)) {
            _isListening.value = false
            _dictationState.value = DictationState.IDLE
            _statusMessage.value = "سرویس تشخیص گفتار در این دستگاه در دسترس نیست."
            _showFallbackButtons.value = true
            addLog("عدم دسترسی به سرویس گفتار", errorCode = 0)
            onRequestFocusAndKeyboard()
            return
        }

        _isListening.value = true
        _dictationState.value = DictationState.LISTENING
        _statusMessage.value = null
        _partialText.value = ""
        _isSilenceWarning.value = false
        _isPermissionPermanentlyDenied.value = false
        hasRetriedError8 = false
        hasRetriedWithGoogleService = false
        consecutiveEmptySessions = 0
        _sessionNumber.value = 1

        lastAudibleSoundTime = SystemClock.elapsedRealtime()
        mainHandler.removeCallbacks(silenceCheckRunnable)
        mainHandler.postDelayed(silenceCheckRunnable, 1000L)

        addLog("شروع ضبط (جلسه ۱)")
        initAndStart(context, useExplicitGoogle = false)
    }

    private fun initAndStart(context: Context, useExplicitGoogle: Boolean) {
        destroyRecognizer()

        try {
            speechRecognizer = if (useExplicitGoogle) {
                addLog("تلاش با سرویس صوتی گوگل")
                SpeechRecognizer.createSpeechRecognizer(
                    context,
                    ComponentName(
                        "com.google.android.googlequicksearchbox",
                        "com.google.android.voicesearch.serviceapi.GoogleRecognitionService"
                    )
                )
            } else {
                SpeechRecognizer.createSpeechRecognizer(context)
            }

            speechRecognizer?.setRecognitionListener(createListener(context))
            startListeningInternal(context)
        } catch (e: Exception) {
            addLog("خطا در ایجاد سرویس", detail = e.message ?: "")
            handleFatalError(context, 0)
        }
    }

    private fun buildIntent(context: Context): Intent {
        return Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
            putExtra(RecognizerIntent.EXTRA_LANGUAGE, "fa-IR")
            putExtra(RecognizerIntent.EXTRA_PARTIAL_RESULTS, true)
            putExtra(RecognizerIntent.EXTRA_MAX_RESULTS, 1)
            putExtra(RecognizerIntent.EXTRA_CALLING_PACKAGE, context.packageName)
            putExtra(RecognizerIntent.EXTRA_SPEECH_INPUT_COMPLETE_SILENCE_LENGTH_MILLIS, 4000L)
            putExtra(RecognizerIntent.EXTRA_SPEECH_INPUT_POSSIBLY_COMPLETE_SILENCE_LENGTH_MILLIS, 4000L)
        }
    }

    private fun startListeningInternal(context: Context) {
        if (!_isListening.value || isSessionActive) return

        val recognizer = speechRecognizer
        if (recognizer == null) {
            initAndStart(context, hasRetriedWithGoogleService)
            return
        }

        try {
            isSessionActive = true
            _dictationState.value = DictationState.LISTENING
            _soundLevelBars.value = 0
            recognizer.startListening(buildIntent(context))
            addLog("ارسال Intent گوش دادن (جلسه ${_sessionNumber.value})")
        } catch (e: Exception) {
            isSessionActive = false
            addLog("خطا در استارت", detail = e.message ?: "")
            handleFatalError(context, 0)
        }
    }

    private fun createListener(context: Context): RecognitionListener {
        return object : RecognitionListener {
            override fun onReadyForSpeech(params: Bundle?) {
                if (!_isListening.value) return
                _dictationState.value = DictationState.LISTENING
                addLog("آماده دریافت صدا")
            }

            override fun onBeginningOfSpeech() {
                if (!_isListening.value) return
                _dictationState.value = DictationState.LISTENING
                lastAudibleSoundTime = SystemClock.elapsedRealtime()
                _isSilenceWarning.value = false
                addLog("شروع صحبت بیمار/پرستار")
            }

            override fun onRmsChanged(rmsdB: Float) {
                if (!_isListening.value) return
                val now = SystemClock.elapsedRealtime()
                // Update at most 10 times per second (100ms throttle)
                if (now - lastRmsUpdateTime < 100L) return
                lastRmsUpdateTime = now

                // Map RMS to 0..5 bars
                val bars = when {
                    rmsdB < 1.0f -> 0
                    rmsdB < 3.0f -> 1
                    rmsdB < 5.0f -> 2
                    rmsdB < 7.0f -> 3
                    rmsdB < 9.0f -> 4
                    else -> 5
                }
                _soundLevelBars.value = bars

                if (bars > 0) {
                    lastAudibleSoundTime = now
                    _isSilenceWarning.value = false
                }
            }

            override fun onBufferReceived(buffer: ByteArray?) {}

            override fun onEndOfSpeech() {
                if (!_isListening.value) return
                _dictationState.value = DictationState.RECOGNIZING
                _soundLevelBars.value = 0
                addLog("پایان صوت، در حال پردازش")
            }

            override fun onPartialResults(partialResults: Bundle?) {
                if (!_isListening.value) return
                val matches = partialResults?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                if (!matches.isNullOrEmpty()) {
                    val partial = matches[0].trim()
                    _partialText.value = partial
                    addLog("نتیجه میانی", textLength = partial.length, detail = partial.take(20))
                }
            }

            override fun onResults(results: Bundle?) {
                isSessionActive = false
                _soundLevelBars.value = 0
                _partialText.value = ""

                val matches = results?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                val recognized = matches?.firstOrNull()?.trim().orEmpty()

                if (recognized.isNotEmpty()) {
                    consecutiveEmptySessions = 0
                    _showFallbackButtons.value = false
                    addLog("نتیجه نهایی دریافت شد", textLength = recognized.length, detail = recognized.take(25))
                    onAppendText(recognized)
                } else {
                    consecutiveEmptySessions++
                    addLog("جلسه خالی (بدون متن)", detail = "جلسات متوالی خالی: $consecutiveEmptySessions")
                    if (consecutiveEmptySessions >= 3) {
                        _showFallbackButtons.value = true
                    }
                }

                if (_isListening.value) {
                    _dictationState.value = DictationState.LISTENING
                    _sessionNumber.value = _sessionNumber.value + 1
                    mainHandler.postDelayed({
                        if (_isListening.value && !isSessionActive) {
                            startListeningInternal(context)
                        }
                    }, 300L)
                }
            }

            override fun onError(error: Int) {
                isSessionActive = false
                _soundLevelBars.value = 0
                _partialText.value = ""

                addLog("رخداد خطا", errorCode = error)

                if (!_isListening.value) return

                when (error) {
                    SpeechRecognizer.ERROR_SPEECH_TIMEOUT, // 6
                    SpeechRecognizer.ERROR_NO_MATCH -> {  // 7
                        consecutiveEmptySessions++
                        addLog("پایان به دلیل عدم تشخیص یا مهلت زمانی (کد $error)", errorCode = error, detail = "خالی: $consecutiveEmptySessions")
                        if (consecutiveEmptySessions >= 3) {
                            _showFallbackButtons.value = true
                        }

                        // Silent restart after 300ms
                        if (_isListening.value) {
                            _dictationState.value = DictationState.LISTENING
                            _sessionNumber.value = _sessionNumber.value + 1
                            mainHandler.postDelayed({
                                if (_isListening.value && !isSessionActive) {
                                    startListeningInternal(context)
                                }
                            }, 300L)
                        }
                    }

                    SpeechRecognizer.ERROR_RECOGNIZER_BUSY -> { // 8
                        if (!hasRetriedError8) {
                            hasRetriedError8 = true
                            addLog("سرویس مشغول بود (کد 8)، ایجاد مجدد و تلاش بعد از ۵۰۰ میلی‌ثانیه")
                            destroyRecognizer()
                            mainHandler.postDelayed({
                                if (_isListening.value) {
                                    initAndStart(context, hasRetriedWithGoogleService)
                                }
                            }, 500L)
                        } else {
                            handleFatalError(context, error)
                        }
                    }

                    // 5 (Client), 12 (Language not supported), 13 (Language unavailable)
                    5, 12, 13 -> {
                        if (!hasRetriedWithGoogleService) {
                            hasRetriedWithGoogleService = true
                            addLog("سرویس پیش‌فرض با کد $error ناموفق بود؛ تلاش مجدد با سرویس صوتی گوگل")
                            initAndStart(context, useExplicitGoogle = true)
                        } else {
                            handleFatalError(context, error)
                        }
                    }

                    else -> {
                        // All other errors immediately stop listening and show appropriate Persian message
                        handleFatalError(context, error)
                    }
                }
            }

            override fun onEvent(eventType: Int, params: Bundle?) {}
        }
    }

    private fun handleFatalError(context: Context, errorCode: Int) {
        stop()
        _showFallbackButtons.value = true

        val message = when (errorCode) {
            SpeechRecognizer.ERROR_NETWORK_TIMEOUT, // 1
            SpeechRecognizer.ERROR_NETWORK,         // 2
            SpeechRecognizer.ERROR_SERVER,          // 4
            11 /* ERROR_SERVER_DISCONNECTED */ -> {
                "اتصال سرویس تشخیص گفتار برقرار نشد (کد $errorCode)"
            }
            SpeechRecognizer.ERROR_AUDIO -> { // 3
                "مشکل میکروفون (کد 3)"
            }
            SpeechRecognizer.ERROR_INSUFFICIENT_PERMISSIONS -> { // 9
                "دسترسی میکروفون داده نشده است (کد 9)"
            }
            12, 13 -> {
                "زبان فارسی در سرویس گوشی در دسترس نیست (کد $errorCode)"
            }
            8 -> {
                "سرویس تشخیص گفتار مشغول است (کد 8)"
            }
            else -> {
                "اتصال سرویس تشخیص گفتار برقرار نشد (کد $errorCode)"
            }
        }

        _statusMessage.value = message
        addLog("توقف به دلیل خطای غیرقابل جبران", errorCode = errorCode, detail = message)
        onRequestFocusAndKeyboard()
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
        isSessionActive = false
        mainHandler.removeCallbacksAndMessages(null)
        destroyRecognizer()
    }

    private fun destroyRecognizer() {
        try {
            speechRecognizer?.setRecognitionListener(null)
            speechRecognizer?.cancel()
            speechRecognizer?.destroy()
        } catch (e: Exception) {
            // ignore cleanup errors
        } finally {
            speechRecognizer = null
            isSessionActive = false
        }
    }
}
