package com.example.ui.reports

import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Isolated, minimal speech recognition class for clinical report dictation.
 *
 * Implements tap-to-toggle, silent restarts on timeout/no-match, single retry on busy (error 8),
 * and graceful fallback to the soft keyboard with error notification for any other error.
 */
class VoiceDictation(
    private val onAppendText: (String) -> Unit,
    private val onRequestFocusAndKeyboard: () -> Unit
) {
    private val _isListening = MutableStateFlow(false)
    val isListening: StateFlow<Boolean> = _isListening.asStateFlow()

    private val _partialText = MutableStateFlow("")
    val partialText: StateFlow<String> = _partialText.asStateFlow()

    private val _statusMessage = MutableStateFlow<String?>(null)
    val statusMessage: StateFlow<String?> = _statusMessage.asStateFlow()

    private val _isPermissionPermanentlyDenied = MutableStateFlow(false)
    val isPermissionPermanentlyDenied: StateFlow<Boolean> = _isPermissionPermanentlyDenied.asStateFlow()

    private var speechRecognizer: SpeechRecognizer? = null
    private var hasRetriedError8 = false
    private val mainHandler = Handler(Looper.getMainLooper())

    fun toggle(context: Context) {
        if (_isListening.value) {
            stop()
        } else {
            start(context)
        }
    }

    fun start(context: Context) {
        if (!SpeechRecognizer.isRecognitionAvailable(context)) {
            _isListening.value = false
            _statusMessage.value = "تشخیص گفتار داخل اپ در دسترس نیست (سرویس در دسترس نیست). از میکروفون کیبورد گوشی استفاده کنید."
            onRequestFocusAndKeyboard()
            return
        }

        _isListening.value = true
        _partialText.value = ""
        _statusMessage.value = null
        _isPermissionPermanentlyDenied.value = false
        hasRetriedError8 = false

        mainHandler.post {
            if (!_isListening.value) return@post
            try {
                if (speechRecognizer == null) {
                    speechRecognizer = createRecognizer(context).apply {
                        setRecognitionListener(createListener(context))
                    }
                }
                startListening(context)
            } catch (e: Exception) {
                handleUnrecoverableError(0)
            }
        }
    }

    private fun createRecognizer(context: Context): SpeechRecognizer {
        val googleSearchPackage = "com.google.android.googlequicksearchbox"
        val isGoogleInstalled = try {
            context.packageManager.getPackageInfo(googleSearchPackage, 0)
            true
        } catch (e: PackageManager.NameNotFoundException) {
            false
        }

        return if (isGoogleInstalled) {
            try {
                SpeechRecognizer.createSpeechRecognizer(
                    context.applicationContext,
                    ComponentName(
                        googleSearchPackage,
                        "com.google.android.voicesearch.serviceapi.GoogleRecognitionService"
                    )
                )
            } catch (e: Exception) {
                SpeechRecognizer.createSpeechRecognizer(context.applicationContext)
            }
        } else {
            SpeechRecognizer.createSpeechRecognizer(context.applicationContext)
        }
    }

    private fun buildIntent(context: Context): Intent {
        return Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
            putExtra(RecognizerIntent.EXTRA_LANGUAGE, "fa-IR")
            putExtra(RecognizerIntent.EXTRA_PARTIAL_RESULTS, true)
            putExtra(RecognizerIntent.EXTRA_CALLING_PACKAGE, context.packageName)
        }
    }

    private fun startListening(context: Context) {
        val recognizer = speechRecognizer ?: return
        try {
            recognizer.startListening(buildIntent(context))
        } catch (e: Exception) {
            handleUnrecoverableError(0)
        }
    }

    private fun createListener(context: Context): RecognitionListener {
        return object : RecognitionListener {
            override fun onReadyForSpeech(params: Bundle?) {}
            override fun onBeginningOfSpeech() {}
            override fun onRmsChanged(rmsdB: Float) {}
            override fun onBufferReceived(buffer: ByteArray?) {}
            override fun onEndOfSpeech() {}

            override fun onPartialResults(partialResults: Bundle?) {
                if (!_isListening.value) return
                val matches = partialResults?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                if (!matches.isNullOrEmpty()) {
                    _partialText.value = matches[0]
                }
            }

            override fun onResults(results: Bundle?) {
                if (!_isListening.value) return
                val matches = results?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                if (!matches.isNullOrEmpty()) {
                    val text = matches[0].trim()
                    if (text.isNotEmpty()) {
                        onAppendText(text)
                    }
                }
                _partialText.value = ""

                if (_isListening.value) {
                    mainHandler.postDelayed({
                        if (_isListening.value) {
                            startListening(context)
                        }
                    }, 200L)
                }
            }

            override fun onError(error: Int) {
                if (!_isListening.value) return
                _partialText.value = ""

                when (error) {
                    SpeechRecognizer.ERROR_SPEECH_TIMEOUT, // 6
                    SpeechRecognizer.ERROR_NO_MATCH -> { // 7
                        // Silent restart after ~200ms
                        mainHandler.postDelayed({
                            if (_isListening.value) {
                                startListening(context)
                            }
                        }, 200L)
                    }
                    SpeechRecognizer.ERROR_RECOGNIZER_BUSY -> { // 8
                        if (!hasRetriedError8) {
                            hasRetriedError8 = true
                            destroyRecognizer()
                            mainHandler.postDelayed({
                                if (_isListening.value) {
                                    speechRecognizer = createRecognizer(context).apply {
                                        setRecognitionListener(createListener(context))
                                    }
                                    startListening(context)
                                }
                            }, 500L)
                        } else {
                            handleUnrecoverableError(8)
                        }
                    }
                    else -> {
                        // ANY other error (including 12 and 13):
                        // stop recognizer, focus text field, show soft keyboard, and show message
                        handleUnrecoverableError(error)
                    }
                }
            }

            override fun onEvent(eventType: Int, params: Bundle?) {}
        }
    }

    private fun handleUnrecoverableError(errorCode: Int) {
        stop()
        _statusMessage.value = "تشخیص گفتار داخل اپ در دسترس نیست (کد $errorCode). از میکروفون کیبورد گوشی استفاده کنید."
        onRequestFocusAndKeyboard()
    }

    fun onPermissionDenied(permanently: Boolean) {
        stop()
        _isPermissionPermanentlyDenied.value = permanently
        _statusMessage.value = if (permanently) {
            "دسترسی میکروفون رد شده است. لطفاً از بخش تنظیمات گوشی به برنامه دسترسی دهید."
        } else {
            "دسترسی میکروفون داده نشده است. تایپ دستی یا کیبورد گوشی همواره فعال است."
        }
    }

    fun stop() {
        _isListening.value = false
        _partialText.value = ""
        mainHandler.removeCallbacksAndMessages(null)
        destroyRecognizer()
    }

    private fun destroyRecognizer() {
        mainHandler.post {
            try {
                speechRecognizer?.cancel()
                speechRecognizer?.destroy()
            } catch (e: Exception) {
                // ignore
            } finally {
                speechRecognizer = null
            }
        }
    }
}
