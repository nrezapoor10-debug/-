package com.example.ui.reports

import android.content.Context
import android.content.res.AssetManager
import android.media.AudioFormat
import android.media.AudioRecord
import android.media.MediaRecorder
import android.util.Log
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import org.json.JSONObject
import org.vosk.Model
import org.vosk.Recognizer
import java.io.File
import java.io.FileOutputStream
import java.io.IOException
import java.util.concurrent.atomic.AtomicBoolean

enum class ModelState {
    NOT_INITIALIZED,
    UNPACKING,
    READY,
    ERROR
}

/**
 * On-device, fully offline speech-to-text recognition engine using Vosk (com.alphacephei:vosk-android).
 *
 * Requirements implemented:
 * - Robust recursive asset extraction into app's persistent internal storage (noBackupFilesDir).
 * - Structural and integrity validation of the Persian mobile model (vosk-model-small-fa-0.42).
 * - Native Android AudioRecord at 16,000 Hz, mono, PCM 16-bit.
 * - Continuous audio feed to Vosk Recognizer without stopping on silence or pauses.
 * - Tap-to-toggle microphone operation with strict Persian state strings:
 *   "در حال آماده‌سازی مدل صدا…"
 *   "مدل صدا آماده است"
 *   "در حال شنیدن…"
 *   "میکروفون متوقف شد"
 * - Live partial results in separate stream, finalized phrases appended with spacing.
 * - Duplicate final phrase prevention.
 * - Safe lifecycle handling: immediate audio release on screen disposal / backgrounding.
 * - Safe diagnostic logging without logging sensitive clinical or patient content.
 */
class VoiceDictation(
    private val onAppendText: (String) -> Unit
) {
    companion object {
        private const val TAG = "VoiceDictation"
        const val ASSET_MODEL_DIR = "model-fa-small"
        const val STORAGE_MODEL_DIR_NAME = "vosk-model-fa-small"
        const val SAMPLE_RATE = 16000
        const val SAMPLE_RATE_F = 16000.0f

        // Essential model files required by vosk-model-small-fa-0.42
        val EXPECTED_MODEL_FILES = listOf(
            "am/final.mdl",
            "conf/model.conf",
            "conf/mfcc.conf",
            "graph/HCLr.fst",
            "graph/Gr.fst",
            "graph/disambig_tid.int",
            "graph/phones/word_boundary.int",
            "ivector/final.dubm",
            "ivector/final.ie",
            "ivector/final.mat",
            "ivector/global_cmvn.stats",
            "ivector/online_cmvn.conf",
            "ivector/splice.conf"
        )
    }

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main)
    private val sessionMutex = Mutex()

    private var model: Model? = null
    private var recognizer: Recognizer? = null
    private var audioRecord: AudioRecord? = null
    private var recordingJob: Job? = null
    private val isRecordingActive = AtomicBoolean(false)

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

    private var isExtracting = false
    private var lastFinalizedPhrase = ""
    private var lastFinalizedTimestamp = 0L

    /**
     * Initializes the Persian Vosk speech model asynchronously on IO dispatcher.
     * Reuses previously extracted and validated model if available.
     * Never fails silently; reports exact cause in Persian.
     */
    fun initModel(context: Context) {
        if (model != null && _modelState.value == ModelState.READY) {
            if (!_isListening.value) {
                _statusText.value = "مدل صدا آماده است"
            }
            return
        }

        if (isExtracting) return
        isExtracting = true

        _modelState.value = ModelState.UNPACKING
        _statusText.value = "در حال آماده‌سازی مدل صدا…"
        Log.i(TAG, "Starting offline Vosk model preparation...")

        val appContext = context.applicationContext
        scope.launch {
            try {
                val loadedModel = withContext(Dispatchers.IO) {
                    prepareAndLoadModel(appContext)
                }
                model = loadedModel
                _modelState.value = ModelState.READY
                _statusText.value = "مدل صدا آماده است"
                Log.i(TAG, "Offline Vosk model loaded successfully and ready.")
            } catch (e: Exception) {
                _modelState.value = ModelState.ERROR
                val reason = e.localizedMessage ?: e.message ?: "خطای ناشناخته در بارگذاری مدل"
                _statusText.value = "خطا در آماده‌سازی مدل صدا: $reason"
                Log.e(TAG, "Failed to prepare speech model: $reason", e)
            } finally {
                isExtracting = false
            }
        }
    }

    /**
     * Extracts model from assets to noBackupFilesDir atomically and validates file integrity.
     */
    @Throws(Exception::class)
    private fun prepareAndLoadModel(context: Context): Model {
        val baseDir = context.noBackupFilesDir ?: context.filesDir
        val targetModelDir = File(baseDir, STORAGE_MODEL_DIR_NAME)

        // 1. If destination exists and validates, reuse it immediately
        if (validateModelStructure(targetModelDir)) {
            Log.i(TAG, "Reusing existing verified Vosk model directory: ${targetModelDir.absolutePath}")
            return Model(targetModelDir.absolutePath)
        }

        Log.i(TAG, "Model not found or incomplete. Starting atomic extraction from assets to: ${targetModelDir.absolutePath}")

        // Clean up any stale incomplete model dir
        if (targetModelDir.exists()) {
            targetModelDir.deleteRecursively()
        }

        // 2. Extract into a temporary directory first (Atomic / Recoverable)
        val tmpDir = File(baseDir, "${STORAGE_MODEL_DIR_NAME}-tmp-${System.currentTimeMillis()}")
        if (tmpDir.exists()) {
            tmpDir.deleteRecursively()
        }
        tmpDir.mkdirs()

        try {
            copyAssetFolderRecursively(context.assets, ASSET_MODEL_DIR, tmpDir)

            // 3. Validate extracted temporary structure
            if (!validateModelStructure(tmpDir)) {
                tmpDir.deleteRecursively()
                throw IllegalStateException("فایل‌های ضروری مدل صوتی فارسی در دارایی‌های برنامه یافت نشد یا ناقص است.")
            }

            // 4. Move temporary directory to final target directory
            val renamed = tmpDir.renameTo(targetModelDir)
            if (!renamed) {
                targetModelDir.mkdirs()
                tmpDir.copyRecursively(targetModelDir, overwrite = true)
                tmpDir.deleteRecursively()
            }

            // 5. Final validation of target directory
            if (!validateModelStructure(targetModelDir)) {
                targetModelDir.deleteRecursively()
                throw IllegalStateException("تأیید نهایی فایل‌های مدل صوتی پس از استخراج ناموفق بود.")
            }

            Log.i(TAG, "Model extraction completed and verified successfully at ${targetModelDir.absolutePath}")
            return Model(targetModelDir.absolutePath)
        } catch (e: Exception) {
            tmpDir.deleteRecursively()
            if (targetModelDir.exists()) {
                targetModelDir.deleteRecursively()
            }
            throw e
        }
    }

    /**
     * Recursively copies assets folder contents to destination file directory.
     */
    private fun copyAssetFolderRecursively(assetManager: AssetManager, assetPath: String, targetDir: File) {
        val items = assetManager.list(assetPath)
        if (items.isNullOrEmpty()) {
            // Leaf item - try opening as file
            try {
                assetManager.open(assetPath).use { input ->
                    targetDir.parentFile?.mkdirs()
                    FileOutputStream(targetDir).use { output ->
                        input.copyTo(output, bufferSize = 65536)
                    }
                }
            } catch (_: IOException) {
                // Empty folder
                targetDir.mkdirs()
            }
            return
        }

        targetDir.mkdirs()
        for (item in items) {
            val childAssetPath = if (assetPath.isEmpty()) item else "$assetPath/$item"
            val childTarget = File(targetDir, item)
            val subItems = assetManager.list(childAssetPath)
            if (subItems.isNullOrEmpty()) {
                try {
                    assetManager.open(childAssetPath).use { input ->
                        childTarget.parentFile?.mkdirs()
                        FileOutputStream(childTarget).use { output ->
                            input.copyTo(output, bufferSize = 65536)
                        }
                    }
                } catch (_: IOException) {
                    childTarget.mkdirs()
                }
            } else {
                copyAssetFolderRecursively(assetManager, childAssetPath, childTarget)
            }
        }
    }

    /**
     * Validates that all critical model files exist and have non-zero size.
     */
    private fun validateModelStructure(modelDir: File): Boolean {
        if (!modelDir.exists() || !modelDir.isDirectory) return false
        for (relPath in EXPECTED_MODEL_FILES) {
            val file = File(modelDir, relPath)
            if (!file.exists() || !file.isFile || file.length() <= 0L) {
                Log.w(TAG, "Model validation failed: missing or empty file: $relPath")
                return false
            }
        }
        return true
    }

    /**
     * Tap-to-toggle: starts or stops microphone recognition session.
     */
    fun toggle(context: Context) {
        if (_isListening.value) {
            stopListening(userInitiated = true)
        } else {
            startListening(context)
        }
    }

    /**
     * Starts continuous audio capture and Vosk recognition.
     */
    fun startListening(context: Context) {
        if (_modelState.value != ModelState.READY || model == null) {
            if (_modelState.value == ModelState.UNPACKING || isExtracting) {
                _statusText.value = "در حال آماده‌سازی مدل صدا… لطفاً کمی صبر کنید"
            } else {
                initModel(context)
            }
            return
        }

        if (isRecordingActive.get()) return

        scope.launch {
            sessionMutex.withLock {
                if (isRecordingActive.get()) return@launch

                try {
                    val currentModel = model ?: run {
                        _statusText.value = "مدل صدا در دسترس نیست"
                        return@launch
                    }

                    // Create Vosk Recognizer with 16000 Hz sample rate
                    val currentRecognizer = Recognizer(currentModel, SAMPLE_RATE_F)
                    recognizer = currentRecognizer

                    // Configure AudioRecord (16000 Hz, Mono, PCM 16-bit)
                    val channelConfig = AudioFormat.CHANNEL_IN_MONO
                    val audioFormat = AudioFormat.ENCODING_PCM_16BIT
                    val minBufferSize = AudioRecord.getMinBufferSize(SAMPLE_RATE, channelConfig, audioFormat)
                    if (minBufferSize == AudioRecord.ERROR || minBufferSize == AudioRecord.ERROR_BAD_VALUE || minBufferSize <= 0) {
                        currentRecognizer.close()
                        throw IllegalStateException("فرمت صوتی ۱۶ کیلوهرتز مونو توسط دستگاه پشتیبانی نمی‌شود.")
                    }

                    val bufferSize = maxOf(minBufferSize * 2, 8192)

                    // AudioSource fallback: VOICE_RECOGNITION -> MIC
                    val record = try {
                        AudioRecord(
                            MediaRecorder.AudioSource.VOICE_RECOGNITION,
                            SAMPLE_RATE,
                            channelConfig,
                            audioFormat,
                            bufferSize
                        ).takeIf { it.state == AudioRecord.STATE_INITIALIZED }
                            ?: AudioRecord(
                                MediaRecorder.AudioSource.MIC,
                                SAMPLE_RATE,
                                channelConfig,
                                audioFormat,
                                bufferSize
                            )
                    } catch (e: Exception) {
                        currentRecognizer.close()
                        throw IllegalStateException("خطا در ایجاد شیء AudioRecord: ${e.localizedMessage ?: e.message}")
                    }

                    if (record.state != AudioRecord.STATE_INITIALIZED) {
                        record.release()
                        currentRecognizer.close()
                        throw IllegalStateException("مقداردهی اولیه سخت‌افزار میکروفون ناموفق بود.")
                    }

                    record.startRecording()
                    if (record.recordingState != AudioRecord.RECORDSTATE_RECORDING) {
                        record.release()
                        currentRecognizer.close()
                        throw IllegalStateException("میکروفون در وضعیت ضبط قرار نگرفت.")
                    }

                    audioRecord = record
                    isRecordingActive.set(true)
                    _isListening.value = true
                    _statusText.value = "در حال شنیدن…"
                    _partialText.value = ""
                    _isPermissionPermanentlyDenied.value = false

                    Log.i(TAG, "AudioRecord started successfully (bufferSize: $bufferSize). Continuous listening active.")

                    // Background worker thread for streaming audio samples to Vosk
                    recordingJob = launch(Dispatchers.IO) {
                        val buffer = ShortArray(bufferSize / 2)
                        try {
                            while (isActive && isRecordingActive.get()) {
                                val read = record.read(buffer, 0, buffer.size)
                                if (read > 0) {
                                    val isFinal = currentRecognizer.acceptWaveForm(buffer, read)
                                    if (isFinal) {
                                        val phrase = extractText(currentRecognizer.result, "text")
                                        if (phrase.isNotBlank()) {
                                            Log.d(TAG, "Final phrase recognized (length: ${phrase.length})")
                                            handleFinalPhrase(phrase)
                                        }
                                        _partialText.value = ""
                                    } else {
                                        val partial = extractText(currentRecognizer.partialResult, "partial")
                                        if (partial.isNotBlank()) {
                                            Log.d(TAG, "Partial phrase updated (length: ${partial.length})")
                                        }
                                        _partialText.value = partial
                                    }
                                } else if (read < 0) {
                                    Log.e(TAG, "AudioRecord read error code: $read")
                                    if (read == AudioRecord.ERROR_INVALID_OPERATION || read == AudioRecord.ERROR_DEAD_OBJECT) {
                                        throw IOException("ارتباط با میکروفون قطع شد (کد $read).")
                                    }
                                }
                            }
                        } catch (e: Exception) {
                            if (isActive && isRecordingActive.get()) {
                                Log.e(TAG, "Error in audio reading loop", e)
                                withContext(Dispatchers.Main) {
                                    _statusText.value = "خطا در ضبط صدا: ${e.localizedMessage ?: e.message}"
                                    stopListening(userInitiated = false)
                                }
                            }
                        }
                    }
                } catch (e: Exception) {
                    Log.e(TAG, "Failed to start speech recognition", e)
                    val reason = e.localizedMessage ?: e.message ?: "میکروفون مشغول یا در دسترس نیست"
                    _statusText.value = "خطا در باز کردن میکروفون: $reason"
                    cleanupSession(userInitiated = false)
                }
            }
        }
    }

    /**
     * Handles finalized recognized speech phrase with duplicate prevention and clean spacing.
     */
    private fun handleFinalPhrase(phrase: String) {
        val clean = phrase.trim()
        if (clean.isBlank()) return

        val now = System.currentTimeMillis()
        // Prevent duplicate final text within 1.5 seconds
        if (clean == lastFinalizedPhrase && (now - lastFinalizedTimestamp) < 1500L) {
            Log.d(TAG, "Duplicate final phrase ignored.")
            return
        }

        lastFinalizedPhrase = clean
        lastFinalizedTimestamp = now

        scope.launch(Dispatchers.Main) {
            onAppendText(clean)
        }
    }

    /**
     * Stops listening session safely, flushing remaining recognized speech and releasing AudioRecord.
     */
    fun stopListening(userInitiated: Boolean = true) {
        scope.launch {
            sessionMutex.withLock {
                cleanupSession(userInitiated)
            }
        }
    }

    private fun cleanupSession(userInitiated: Boolean) {
        if (!isRecordingActive.getAndSet(false)) {
            if (userInitiated && _modelState.value == ModelState.READY) {
                _statusText.value = "میکروفون متوقف شد"
            }
            return
        }

        _isListening.value = false
        _partialText.value = ""

        try {
            recordingJob?.cancel()
            recordingJob = null

            audioRecord?.apply {
                if (recordingState == AudioRecord.RECORDSTATE_RECORDING) {
                    stop()
                }
                release()
            }
            audioRecord = null

            // Flush any remaining phrase from recognizer
            recognizer?.let { rec ->
                val finalPhrase = extractText(rec.finalResult, "text")
                if (finalPhrase.isNotBlank()) {
                    Log.d(TAG, "Flushed final phrase on stop (length: ${finalPhrase.length})")
                    handleFinalPhrase(finalPhrase)
                }
                rec.close()
            }
            recognizer = null

            Log.i(TAG, "AudioRecord and Recognizer successfully released.")
        } catch (e: Exception) {
            Log.e(TAG, "Error cleaning up AudioRecord/Recognizer session", e)
        }

        if (userInitiated) {
            _statusText.value = "میکروفون متوقف شد"
        }
    }

    private fun extractText(jsonStr: String?, key: String): String {
        if (jsonStr.isNullOrBlank()) return ""
        return try {
            val json = JSONObject(jsonStr)
            json.optString(key, "").trim()
        } catch (_: Exception) {
            ""
        }
    }

    fun onPermissionDenied(permanently: Boolean) {
        stopListening(userInitiated = false)
        _isPermissionPermanentlyDenied.value = permanently
        _statusText.value = if (permanently) {
            "دسترسی به میکروفون به صورت دائمی رد شده است. لطفاً از طریق تنظیمات برنامه دسترسی میکروفون را فعال کنید."
        } else {
            "برای ثبت صوتی گزارش به دسترسی میکروفون نیاز است."
        }
    }

    /**
     * Screen disposal / lifecycle stop: Releases AudioRecord and active recognizer immediately.
     * Note: Extracted model files in storage are preserved so future launches start instantly.
     */
    fun release() {
        cleanupSession(userInitiated = false)
        if (_modelState.value == ModelState.READY) {
            _statusText.value = "میکروفون متوقف شد"
        }
    }

    /**
     * ViewModel cleared: Closes the in-memory Vosk Model pointer.
     */
    fun closeModel() {
        release()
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
