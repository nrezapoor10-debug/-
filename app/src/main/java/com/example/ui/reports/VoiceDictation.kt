package com.example.ui.reports

import android.content.Context
import android.util.Log
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import org.json.JSONObject
import org.vosk.Model
import org.vosk.Recognizer
import org.vosk.android.RecognitionListener
import org.vosk.android.SpeechService
import org.vosk.android.StorageService
import java.io.IOException

enum class ModelState {
    NOT_INITIALIZED,
    UNPACKING,
    READY,
    ERROR
}

/**
 * On-device, fully offline speech recognition engine using Vosk (com.alphacephei:vosk-android).
 *
 * - Unpacks the pre-bundled Persian model from assets on first use into internal storage.
 * - Streams audio continuously at 16000 Hz using Vosk SpeechService.
 * - Shows onPartialResult in grey under the report box.
 * - Appends each recognized phrase from onResult to the report box with a space without stopping.
 * - Never stops on silence and does not use any timeout.
 * - Handles RECORD_AUDIO runtime permission and permanently denied states.
 * - Releases the speech service and model when screen is left.
 */
class VoiceDictation(
    private val onAppendText: (String) -> Unit
) {
    companion object {
        private const val TAG = "VoiceDictation"
        const val ASSET_MODEL_NAME = "model-fa-small"
        const val STORAGE_MODEL_NAME = "model"
        const val SAMPLE_RATE = 16000.0f
    }

    private var model: Model? = null
    private var speechService: SpeechService? = null

    private val _isListening = MutableStateFlow(false)
    val isListening: StateFlow<Boolean> = _isListening.asStateFlow()

    private val _modelState = MutableStateFlow(ModelState.NOT_INITIALIZED)
    val modelState: StateFlow<ModelState> = _modelState.asStateFlow()

    private val _statusText = MutableStateFlow("در حال آماده‌سازی مدل صدا…")
    val statusText: StateFlow<String> = _statusText.asStateFlow()

    private val _partialText = MutableStateFlow("")
    val partialText: StateFlow<String> = _partialText.asStateFlow()

    private val _isPermissionPermanentlyDenied = MutableStateFlow(false)
    val isPermissionPermanentlyDenied: StateFlow<Boolean> = _isPermissionPermanentlyDenied.asStateFlow()

    private var isUnpackingInProgress = false

    /**
     * Prepares the offline Vosk Persian model.
     * Shows "در حال آماده‌سازی مدل صدا…" while unpacking (first run only) and "مدل صدا آماده است" when done.
     * Never fails silently: shows exact Persian error with the reason.
     */
    fun initModel(context: Context) {
        if (model != null) {
            _modelState.value = ModelState.READY
            if (!_isListening.value) {
                _statusText.value = "مدل صدا آماده است"
            }
            return
        }

        if (isUnpackingInProgress) return
        isUnpackingInProgress = true

        _modelState.value = ModelState.UNPACKING
        _statusText.value = "در حال آماده‌سازی مدل صدا…"

        try {
            StorageService.unpack(
                context.applicationContext,
                ASSET_MODEL_NAME,
                STORAGE_MODEL_NAME,
                { loadedModel ->
                    isUnpackingInProgress = false
                    this.model = loadedModel
                    _modelState.value = ModelState.READY
                    _statusText.value = "مدل صدا آماده است"
                    Log.i(TAG, "Vosk offline Persian model loaded successfully")
                },
                { exception ->
                    isUnpackingInProgress = false
                    _modelState.value = ModelState.ERROR
                    val reason = exception.localizedMessage ?: exception.message ?: "خطا در دسترسی به فایل‌های مدل صدا در حافظه"
                    _statusText.value = "خطا در آماده‌سازی مدل صدا: $reason"
                    Log.e(TAG, "Vosk model unpacking failed: $reason", exception)
                }
            )
        } catch (e: Exception) {
            isUnpackingInProgress = false
            _modelState.value = ModelState.ERROR
            val reason = e.localizedMessage ?: e.message ?: "خطای ناشناخته در استخراج مدل"
            _statusText.value = "خطا در آماده‌سازی مدل صدا: $reason"
            Log.e(TAG, "Vosk unpack error: $reason", e)
        }
    }

    /**
     * Tap-to-toggle: starts Vosk's SpeechService (16000 Hz) or stops it if already active.
     */
    fun toggle(context: Context) {
        if (_isListening.value) {
            stopListening()
        } else {
            startListening(context)
        }
    }

    fun startListening(context: Context) {
        if (_modelState.value != ModelState.READY || model == null) {
            if (_modelState.value == ModelState.UNPACKING || isUnpackingInProgress) {
                _statusText.value = "در حال آماده‌سازی مدل صدا… لطفاً کمی صبر کنید"
            } else {
                initModel(context)
            }
            return
        }

        if (_isListening.value) return

        try {
            val loadedModel = model ?: return
            val recognizer = Recognizer(loadedModel, SAMPLE_RATE)
            val service = SpeechService(recognizer, SAMPLE_RATE)
            this.speechService = service

            _isListening.value = true
            _statusText.value = "در حال شنیدن…"
            _partialText.value = ""
            _isPermissionPermanentlyDenied.value = false

            // Continuous recognition until explicit user stop, screen exit, or backgrounding
            service.startListening(object : RecognitionListener {
                override fun onPartialResult(hypothesis: String?) {
                    if (!_isListening.value) return
                    val partial = extractText(hypothesis, "partial")
                    _partialText.value = partial
                }

                override fun onResult(hypothesis: String?) {
                    // onResult is only the end of one phrase: never stop on it;
                    // append the phrase text (the "text" field of the JSON) to the report box with a space.
                    val text = extractText(hypothesis, "text")
                    if (text.isNotBlank()) {
                        onAppendText(text)
                    }
                    _partialText.value = ""
                }

                override fun onFinalResult(hypothesis: String?) {
                    val text = extractText(hypothesis, "text")
                    if (text.isNotBlank()) {
                        onAppendText(text)
                    }
                    _partialText.value = ""
                }

                override fun onError(exception: Exception?) {
                    val reason = exception?.localizedMessage ?: exception?.message ?: "خطای ناشناخته"
                    _statusText.value = "خطا در ضبط صدا: $reason"
                    _partialText.value = ""
                    stopListening(updateStatus = false)
                }

                override fun onTimeout() {
                    // Never stop on silence and do not use any timeout
                }
            })
        } catch (e: IOException) {
            Log.e(TAG, "AudioRecord or Vosk Recognizer init failure", e)
            _statusText.value = "خطا در باز کردن میکروفون: ${e.localizedMessage ?: e.message ?: "میکروفون مشغول یا در دسترس نیست"}"
            stopListening(updateStatus = false)
        } catch (e: Exception) {
            Log.e(TAG, "Unexpected error in Vosk startListening", e)
            _statusText.value = "خطای غیرمنتظره: ${e.localizedMessage ?: e.message}"
            stopListening(updateStatus = false)
        }
    }

    private fun extractText(jsonStr: String?, key: String): String {
        if (jsonStr.isNullOrBlank()) return ""
        return try {
            val json = JSONObject(jsonStr)
            json.optString(key, "").trim()
        } catch (e: Exception) {
            ""
        }
    }

    fun stopListening(updateStatus: Boolean = true) {
        _isListening.value = false
        _partialText.value = ""
        try {
            speechService?.stop()
            speechService?.shutdown()
        } catch (e: Exception) {
            Log.e(TAG, "Error stopping SpeechService", e)
        } finally {
            speechService = null
        }
        if (updateStatus) {
            _statusText.value = if (_modelState.value == ModelState.READY) "مدل صدا آماده است" else _statusText.value
        }
    }

    fun onPermissionDenied(permanently: Boolean) {
        stopListening(updateStatus = false)
        _isPermissionPermanentlyDenied.value = permanently
        _statusText.value = if (permanently) {
            "دسترسی به میکروفون به صورت دائمی رد شده است. لطفاً از طریق تنظیمات برنامه دسترسی میکروفون را فعال کنید."
        } else {
            "برای ثبت صوتی گزارش به دسترسی میکروفون نیاز است."
        }
    }

    /**
     * Release the service and model when the screen is left.
     */
    fun release() {
        stopListening(updateStatus = false)
        try {
            model?.close()
        } catch (e: Exception) {
            Log.e(TAG, "Error closing Vosk Model", e)
        } finally {
            model = null
            _modelState.value = ModelState.NOT_INITIALIZED
        }
    }
}
