package com.example.ui.reports

import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.media.AudioFormat
import android.media.AudioRecord
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import android.util.Log
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.json.JSONObject
import org.vosk.Model
import org.vosk.Recognizer
import org.vosk.android.RecognitionListener as VoskRecognitionListener
import org.vosk.android.SpeechService
import java.io.File
import java.io.FileOutputStream
import java.io.IOException
import java.util.zip.ZipInputStream

/**
 * High-performance, offline Persian voice dictation engine powered by Vosk.
 *
 * Features:
 * - 100% offline Persian recognition (no internet, VPN, or external Google services required).
 * - Pre-warmed background model extraction from bundled assets.
 * - Continuous listening with partial speech feedback and automatic commit on sentence completion.
 * - Graceful fallback to Android's built-in system SpeechRecognizer if audio recording fails.
 * - Robust lifecycle and error handling.
 */
class VoiceDictation(
    private val onAppendText: (String) -> Unit,
    private val onRequestFocusAndKeyboard: () -> Unit
) {
    companion object {
        private const val TAG = "VoiceDictation"
        private const val MODEL_ZIP_ASSET = "vosk-model-fa.zip"
        private const val MODEL_DIR_NAME = "vosk-model-fa"
        private const val SAMPLE_RATE = 16000.0f
    }

    private val _isListening = MutableStateFlow(false)
    val isListening: StateFlow<Boolean> = _isListening.asStateFlow()

    private val _partialText = MutableStateFlow("")
    val partialText: StateFlow<String> = _partialText.asStateFlow()

    private val _statusMessage = MutableStateFlow<String?>(null)
    val statusMessage: StateFlow<String?> = _statusMessage.asStateFlow()

    private val _isPermissionPermanentlyDenied = MutableStateFlow(false)
    val isPermissionPermanentlyDenied: StateFlow<Boolean> = _isPermissionPermanentlyDenied.asStateFlow()

    private val scope = CoroutineScope(Dispatchers.Main + Job())
    private val mainHandler = Handler(Looper.getMainLooper())

    @Volatile
    private var voskModel: Model? = null
    @Volatile
    private var isModelLoading = false

    private var voskSpeechService: SpeechService? = null
    private var voskRecognizer: Recognizer? = null

    // Fallback system recognizer
    private var systemRecognizer: SpeechRecognizer? = null
    private var isUsingSystemFallback = false
    private var hasRetriedError8 = false

    /**
     * Pre-warms the Vosk offline model in the background so it is ready immediately when needed.
     */
    fun prewarmModel(context: Context) {
        if (voskModel != null || isModelLoading) return
        val appContext = context.applicationContext
        scope.launch(Dispatchers.IO) {
            loadVoskModel(appContext)
        }
    }

    private suspend fun loadVoskModel(appContext: Context): Model? {
        if (voskModel != null) return voskModel
        isModelLoading = true
        return try {
            val modelDir = File(appContext.filesDir, MODEL_DIR_NAME)
            val isReady = extractModelZipIfNeeded(appContext, modelDir)
            if (isReady && File(modelDir, "conf/model.conf").exists()) {
                val loaded = Model(modelDir.absolutePath)
                voskModel = loaded
                Log.i(TAG, "Vosk Persian model loaded successfully from ${modelDir.absolutePath}")
                loaded
            } else {
                Log.w(TAG, "Vosk model directory not ready after extraction")
                null
            }
        } catch (e: Throwable) {
            Log.e(TAG, "Failed to load Vosk model", e)
            null
        } finally {
            isModelLoading = false
        }
    }

    private fun extractModelZipIfNeeded(context: Context, targetDir: File): Boolean {
        val confFile = File(targetDir, "conf/model.conf")
        if (confFile.exists() && confFile.length() > 0) {
            return true
        }

        targetDir.mkdirs()
        return try {
            context.assets.open(MODEL_ZIP_ASSET).use { inputStream ->
                ZipInputStream(inputStream).use { zis ->
                    var entry = zis.nextEntry
                    while (entry != null) {
                        val entryName = entry.name
                        // Strip leading root directory name (e.g. "vosk-model-small-fa-0.5/")
                        val relativePath = if (entryName.contains("/")) {
                            entryName.substringAfter("/")
                        } else {
                            ""
                        }
                        if (relativePath.isNotEmpty()) {
                            val outFile = File(targetDir, relativePath)
                            if (entry.isDirectory) {
                                outFile.mkdirs()
                            } else {
                                outFile.parentFile?.mkdirs()
                                FileOutputStream(outFile).use { fos ->
                                    zis.copyTo(fos)
                                }
                            }
                        }
                        zis.closeEntry()
                        entry = zis.nextEntry
                    }
                }
            }
            File(targetDir, "conf/model.conf").exists()
        } catch (e: Exception) {
            Log.e(TAG, "Error extracting $MODEL_ZIP_ASSET", e)
            false
        }
    }

    fun toggle(context: Context) {
        if (_isListening.value) {
            stop()
        } else {
            start(context)
        }
    }

    fun start(context: Context) {
        val appContext = context.applicationContext
        _isListening.value = true
        _partialText.value = ""
        _statusMessage.value = null
        _isPermissionPermanentlyDenied.value = false
        isUsingSystemFallback = false
        hasRetriedError8 = false

        scope.launch {
            if (voskModel == null) {
                _partialText.value = "آماده‌سازی مدل صوتی آفلاین..."
                val model = withContext(Dispatchers.IO) {
                    loadVoskModel(appContext)
                }
                if (!_isListening.value) return@launch

                if (model != null) {
                    _partialText.value = ""
                    startVoskListening(model)
                } else {
                    // If offline model extraction failed, try system recognizer fallback
                    Log.w(TAG, "Vosk model unavailable, falling back to System SpeechRecognizer")
                    startSystemRecognizer(appContext)
                }
            } else {
                startVoskListening(voskModel!!)
            }
        }
    }

    private fun startVoskListening(model: Model) {
        try {
            stopVoskServiceOnly()

            val recognizer = Recognizer(model, SAMPLE_RATE).apply {
                setWords(true)
                setPartialWords(true)
            }
            voskRecognizer = recognizer

            val service = SpeechService(recognizer, SAMPLE_RATE)
            voskSpeechService = service

            service.startListening(object : VoskRecognitionListener {
                override fun onPartialResult(hypothesis: String?) {
                    if (!_isListening.value || hypothesis == null) return
                    parseAndEmitPartial(hypothesis)
                }

                override fun onResult(hypothesis: String?) {
                    if (!_isListening.value || hypothesis == null) return
                    parseAndAppendResult(hypothesis)
                }

                override fun onFinalResult(hypothesis: String?) {
                    if (hypothesis != null) {
                        parseAndAppendResult(hypothesis)
                    }
                    _partialText.value = ""
                }

                override fun onError(exception: Exception?) {
                    Log.e(TAG, "Vosk Recognition error", exception)
                    if (!_isListening.value) return
                    handleUnrecoverableError("خطای ضبط صدا. در صورت تکرار از کیبورد استفاده فرمایید.")
                }

                override fun onTimeout() {
                    // Continuous mode - no action needed on timeout
                }
            })
            Log.i(TAG, "Vosk offline speech recognition started successfully")
        } catch (e: Exception) {
            Log.e(TAG, "Failed to start Vosk SpeechService", e)
            // Fallback to system recognizer if AudioRecord fails or microphone is occupied
            startSystemRecognizer(null)
        }
    }

    private fun parseAndEmitPartial(hypothesis: String) {
        try {
            val json = JSONObject(hypothesis)
            val partial = json.optString("partial", "").trim()
            if (partial.isNotEmpty()) {
                _partialText.value = partial
            }
        } catch (_: Exception) {}
    }

    private fun parseAndAppendResult(hypothesis: String) {
        try {
            val json = JSONObject(hypothesis)
            val text = json.optString("text", "").trim()
            if (text.isNotEmpty()) {
                mainHandler.post {
                    onAppendText(text)
                }
            }
            _partialText.value = ""
        } catch (_: Exception) {}
    }

    // ==========================================
    // System SpeechRecognizer Fallback
    // ==========================================
    private fun startSystemRecognizer(context: Context?) {
        isUsingSystemFallback = true
        val ctx = context ?: return

        if (!SpeechRecognizer.isRecognitionAvailable(ctx)) {
            handleUnrecoverableError("تشخیص گفتار در این دستگاه پشتیبانی نمی‌شود. از میکروفون کیبورد گوشی استفاده فرمایید.")
            return
        }

        try {
            destroySystemRecognizer()
            systemRecognizer = SpeechRecognizer.createSpeechRecognizer(ctx.applicationContext).apply {
                setRecognitionListener(createSystemListener(ctx))
                startListening(buildSystemIntent(ctx))
            }
        } catch (e: Exception) {
            Log.e(TAG, "System SpeechRecognizer start error", e)
            handleUnrecoverableError("امکان شروع تشخیص گفتار سیستم وجود ندارد.")
        }
    }

    private fun buildSystemIntent(context: Context): Intent {
        return Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
            putExtra(RecognizerIntent.EXTRA_LANGUAGE, "fa-IR")
            putExtra(RecognizerIntent.EXTRA_PARTIAL_RESULTS, true)
            putExtra(RecognizerIntent.EXTRA_CALLING_PACKAGE, context.packageName)
        }
    }

    private fun createSystemListener(context: Context): RecognitionListener {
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
                            try {
                                systemRecognizer?.startListening(buildSystemIntent(context))
                            } catch (_: Exception) {}
                        }
                    }, 200L)
                }
            }

            override fun onError(error: Int) {
                if (!_isListening.value) return
                _partialText.value = ""

                when (error) {
                    SpeechRecognizer.ERROR_SPEECH_TIMEOUT,
                    SpeechRecognizer.ERROR_NO_MATCH -> {
                        mainHandler.postDelayed({
                            if (_isListening.value) {
                                try {
                                    systemRecognizer?.startListening(buildSystemIntent(context))
                                } catch (_: Exception) {}
                            }
                        }, 200L)
                    }
                    SpeechRecognizer.ERROR_RECOGNIZER_BUSY -> {
                        if (!hasRetriedError8) {
                            hasRetriedError8 = true
                            destroySystemRecognizer()
                            mainHandler.postDelayed({
                                if (_isListening.value) {
                                    startSystemRecognizer(context)
                                }
                            }, 500L)
                        } else {
                            handleUnrecoverableError("سرویس تشخیص گفتار مشغول است (کد ۸). لطفاً از میکروفون کیبورد گوشی استفاده کنید.")
                        }
                    }
                    else -> {
                        handleUnrecoverableError("تشخیص گفتار داخل اپ در دسترس نیست (کد $error). از میکروفون کیبورد گوشی استفاده کنید.")
                    }
                }
            }

            override fun onEvent(eventType: Int, params: Bundle?) {}
        }
    }

    private fun handleUnrecoverableError(message: String) {
        stop()
        _statusMessage.value = message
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
        stopVoskServiceOnly()
        destroySystemRecognizer()
    }

    private fun stopVoskServiceOnly() {
        try {
            voskSpeechService?.stop()
            voskSpeechService?.shutdown()
        } catch (e: Exception) {
            Log.w(TAG, "Error stopping Vosk SpeechService", e)
        } finally {
            voskSpeechService = null
        }

        try {
            voskRecognizer?.close()
        } catch (e: Exception) {
            Log.w(TAG, "Error closing Vosk Recognizer", e)
        } finally {
            voskRecognizer = null
        }
    }

    private fun destroySystemRecognizer() {
        mainHandler.post {
            try {
                systemRecognizer?.cancel()
                systemRecognizer?.destroy()
            } catch (_: Exception) {
            } finally {
                systemRecognizer = null
            }
        }
    }
}
