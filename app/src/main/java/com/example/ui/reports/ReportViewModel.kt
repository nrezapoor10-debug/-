package com.example.ui.reports

import android.app.Application
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.AppDatabase
import com.example.data.model.ClinicalReport
import com.example.data.model.ReportTemplateConfig
import com.example.data.model.ReportWritingGuideConfig
import com.example.data.model.TerminologyCorrection
import com.example.data.parser.ReportGuideParser
import com.example.data.repository.ReportRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class PatientDemographics(
    val bedOrCode: String = "",
    val age: String = "",
    val gender: String = "", // "مرد" / "زن"
    val admissionType: String = "" // "اورژانس" / "کلینیک" / "انتقالی"
) {
    val isFilled: Boolean get() = bedOrCode.isNotBlank() || age.isNotBlank() || gender.isNotBlank() || admissionType.isNotBlank()

    fun toSummaryLine(): String {
        val parts = mutableListOf<String>()
        if (bedOrCode.isNotBlank()) parts.add("تخت/کد: ${bedOrCode.trim()}")
        if (age.isNotBlank()) parts.add("سن: ${age.trim()}")
        if (gender.isNotBlank()) parts.add("جنسیت: ${gender.trim()}")
        if (admissionType.isNotBlank()) parts.add("پذیرش: ${admissionType.trim()}")
        return parts.joinToString(" | ")
    }
}

data class MedLabRow(
    val id: String = java.util.UUID.randomUUID().toString(),
    val name: String = "",
    val doseAmount: String = "", // "مقدار"
    val route: String = "",      // "نحوه تجویز"
    val customRoute: String = "", // for "سایر"
    val time: String = "",
    val isReferenceExpanded: Boolean = false
) {
    val effectiveRoute: String
        get() = if (route == "سایر") customRoute.trim() else route.trim()

    val isComplete: Boolean
        get() = name.isNotBlank() && doseAmount.isNotBlank() && time.isNotBlank()
}

class ReportViewModel(application: Application) : AndroidViewModel(application) {

    private val reportRepository: ReportRepository
    private val drugDao = AppDatabase.getDatabase(application).drugDao()
    private val prefs = application.getSharedPreferences("report_guide_pref", Context.MODE_PRIVATE)

    init {
        val reportDao = AppDatabase.getDatabase(application).reportDao()
        reportRepository = ReportRepository(reportDao)
    }

    val savedReports: StateFlow<List<ClinicalReport>> = reportRepository.allReports
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val allDrugs: StateFlow<List<com.example.data.model.Drug>> = drugDao.getAllDrugs()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    // Nurse Name and Role (Asked once, stored locally)
    private val _nurseName = MutableStateFlow(prefs.getString("saved_nurse_name", "") ?: "")
    val nurseName: StateFlow<String> = _nurseName.asStateFlow()

    private val _nurseRole = MutableStateFlow(prefs.getString("saved_nurse_role", "") ?: "")
    val nurseRole: StateFlow<String> = _nurseRole.asStateFlow()

    private val _nurseNameAndRole = MutableStateFlow(
        run {
            val combinedStored = prefs.getString("saved_nurse_name_and_role", "") ?: ""
            if (combinedStored.isNotBlank()) {
                combinedStored
            } else {
                val n = prefs.getString("saved_nurse_name", "") ?: ""
                val r = prefs.getString("saved_nurse_role", "") ?: ""
                if (n.isNotBlank() && r.isNotBlank()) "$n — $r" else n.ifBlank { r }
            }
        }
    )
    val nurseNameAndRole: StateFlow<String> = _nurseNameAndRole.asStateFlow()

    // Dialog prompt for nurse name & role
    private val _isNurseInfoDialogOpen = MutableStateFlow(false)
    val isNurseInfoDialogOpen: StateFlow<Boolean> = _isNurseInfoDialogOpen.asStateFlow()

    // Patient Demographics (4 compact fields)
    private val _patientDemographics = MutableStateFlow(PatientDemographics())
    val patientDemographics: StateFlow<PatientDemographics> = _patientDemographics.asStateFlow()

    // Repeating Med/Lab Rows for tabular report
    private val _medLabRows = MutableStateFlow(listOf(MedLabRow()))
    val medLabRows: StateFlow<List<MedLabRow>> = _medLabRows.asStateFlow()

    // Raw Guide JSON & Config
    private val _rawJson = MutableStateFlow("")
    val rawJson: StateFlow<String> = _rawJson.asStateFlow()

    private val _guideConfig = MutableStateFlow(
        ReportWritingGuideConfig(
            templates = emptyList(),
            terminologyCorrections = emptyList(),
            clinicalNotes = emptyList()
        )
    )
    val guideConfig: StateFlow<ReportWritingGuideConfig> = _guideConfig.asStateFlow()

    // Template selection
    private val _selectedTemplate = MutableStateFlow<ReportTemplateConfig?>(null)
    val selectedTemplate: StateFlow<ReportTemplateConfig?> = _selectedTemplate.asStateFlow()

    // Shift selector (صبح / عصر / شب)
    private val _selectedShift = MutableStateFlow("صبح")
    val selectedShift: StateFlow<String> = _selectedShift.asStateFlow()

    // Free text report body
    private val _freeText = MutableStateFlow("")
    val freeText: StateFlow<String> = _freeText.asStateFlow()

    // Import Dialog State
    private val _isImportDialogOpen = MutableStateFlow(false)
    val isImportDialogOpen: StateFlow<Boolean> = _isImportDialogOpen.asStateFlow()

    // Preview & Edit State
    private val _previewContent = MutableStateFlow("")
    val previewContent: StateFlow<String> = _previewContent.asStateFlow()

    private val _isPreviewOpen = MutableStateFlow(false)
    val isPreviewOpen: StateFlow<Boolean> = _isPreviewOpen.asStateFlow()

    private val _editingReport = MutableStateFlow<ClinicalReport?>(null)
    val editingReport: StateFlow<ClinicalReport?> = _editingReport.asStateFlow()

    // Terminology suggestions found in preview content
    private val _detectedTermCorrections = MutableStateFlow<List<TerminologyCorrection>>(emptyList())
    val detectedTermCorrections: StateFlow<List<TerminologyCorrection>> = _detectedTermCorrections.asStateFlow()

    // Missing section advisories found in free text
    private val _missingSectionLabels = MutableStateFlow<List<String>>(emptyList())
    val missingSectionLabels: StateFlow<List<String>> = _missingSectionLabels.asStateFlow()

    // Delete Confirmation State
    private val _reportToDelete = MutableStateFlow<ClinicalReport?>(null)
    val reportToDelete: StateFlow<ClinicalReport?> = _reportToDelete.asStateFlow()

    // Speech Recognition (Live Speech Recognizer fa-IR)
    private val _isListening = MutableStateFlow(false)
    val isListening: StateFlow<Boolean> = _isListening.asStateFlow()

    private val _speechPartialText = MutableStateFlow("")
    val speechPartialText: StateFlow<String> = _speechPartialText.asStateFlow()

    private val _speechNote = MutableStateFlow<String?>(null)
    val speechNote: StateFlow<String?> = _speechNote.asStateFlow()

    private val _isSpeechEnabled = MutableStateFlow(true)
    val isSpeechEnabled: StateFlow<Boolean> = _isSpeechEnabled.asStateFlow()

    private val _isSpeechPermissionPermanentlyDenied = MutableStateFlow(false)
    val isSpeechPermissionPermanentlyDenied: StateFlow<Boolean> = _isSpeechPermissionPermanentlyDenied.asStateFlow()

    private var speechRecognizer: SpeechRecognizer? = null
    private var hasRetriedError5 = false
    private var hasRetriedError8 = false
    private var noSpeechTimeoutRunnable: Runnable? = null
    private val mainHandler = Handler(Looper.getMainLooper())

    companion object {
        private const val NO_SPEECH_TIMEOUT_MS = 15_000L

        fun normalizePersianText(input: String): String {
            if (input.isEmpty()) return ""
            return input
                .replace('ي', 'ی')
                .replace('ك', 'ک')
                .replace('ة', 'ه')
                .replace('ۀ', 'ه')
                .replace("\u200C", " ")
                .replace("\u00A0", " ")
                .replace(Regex("\\s+"), " ")
                .trim()
        }

        fun buildFlexibleRegexForWrong(wrong: String): Regex {
            val pattern = buildString {
                for (char in wrong) {
                    when (char) {
                        'ی', 'ي' -> append("[یي]")
                        'ک', 'ك' -> append("[کك]")
                        'ه', 'ة', 'ۀ' -> append("[هةۀ]")
                        'ا', 'آ', 'أ', 'إ' -> append("[اآأإ]")
                        ' ', '\u200C', '\u00A0' -> append("[\\s\\u200C\\u00A0]+")
                        else -> append(Regex.escape(char.toString()))
                    }
                }
            }
            return Regex(pattern, RegexOption.IGNORE_CASE)
        }
    }

    init {
        loadGuideConfig()
    }

    fun toggleSpeechRecognition(context: Context) {
        if (_isListening.value) {
            stopSpeechRecognition()
        } else {
            startSpeechRecognition(context)
        }
    }

    fun startSpeechRecognition(context: Context) {
        if (!SpeechRecognizer.isRecognitionAvailable(context)) {
            _isSpeechEnabled.value = false
            _speechNote.value = "سرویس تشخیص گفتار روی این گوشی در دسترس نیست"
            return
        }

        _isSpeechEnabled.value = true
        _isSpeechPermissionPermanentlyDenied.value = false
        _isListening.value = true
        _speechPartialText.value = ""
        _speechNote.value = "در حال شنیدن… برای توقف دوباره بزنید"
        hasRetriedError5 = false
        hasRetriedError8 = false

        startNoSpeechTimer()

        mainHandler.post {
            if (!_isListening.value) return@post
            try {
                if (speechRecognizer == null) {
                    val recognizer = SpeechRecognizer.createSpeechRecognizer(context.applicationContext)
                    recognizer.setRecognitionListener(createRecognitionListener(context))
                    speechRecognizer = recognizer
                }
                startListeningInternal(context)
            } catch (e: Exception) {
                _isListening.value = false
                _speechNote.value = "خطای سرویس تشخیص گفتار: ${e.message}"
                destroyRecognizer()
            }
        }
    }

    private fun startListeningInternal(context: Context) {
        val recognizer = speechRecognizer ?: return
        try {
            val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
                putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
                putExtra(RecognizerIntent.EXTRA_LANGUAGE, "fa-IR")
                putExtra(RecognizerIntent.EXTRA_LANGUAGE_PREFERENCE, "fa-IR")
                putExtra("android.speech.extra.EXTRA_ADDITIONAL_LANGUAGES", arrayOf("fa"))
                putExtra(RecognizerIntent.EXTRA_PARTIAL_RESULTS, true)
                putExtra(RecognizerIntent.EXTRA_PREFER_OFFLINE, true)
                putExtra(RecognizerIntent.EXTRA_CALLING_PACKAGE, context.packageName)
                putExtra(RecognizerIntent.EXTRA_MAX_RESULTS, 1)
            }
            recognizer.startListening(intent)
        } catch (e: Exception) {
            _isListening.value = false
            _speechNote.value = "خطای شروع ضبط گفتار: ${e.message}"
            destroyRecognizer()
        }
    }

    private fun createRecognitionListener(context: Context): RecognitionListener {
        return object : RecognitionListener {
            override fun onReadyForSpeech(params: Bundle?) {
                if (_isListening.value && _speechNote.value != "هنوز صدایی تشخیص داده نشده — میکروفون و اتصال را بررسی کنید") {
                    _speechNote.value = "در حال شنیدن… برای توقف دوباره بزنید"
                }
            }

            override fun onBeginningOfSpeech() {
                resetNoSpeechTimer()
                if (_isListening.value) {
                    _speechNote.value = "در حال شنیدن… برای توقف دوباره بزنید"
                }
            }

            override fun onRmsChanged(rmsdB: Float) {}
            override fun onBufferReceived(buffer: ByteArray?) {}
            override fun onEndOfSpeech() {}

            override fun onError(error: Int) {
                if (!_isListening.value) return

                when (error) {
                    SpeechRecognizer.ERROR_NO_MATCH,
                    SpeechRecognizer.ERROR_SPEECH_TIMEOUT -> {
                        // Silent restart: Android ends session after a short silence; treat as normal
                        _speechPartialText.value = ""
                        scheduleSilentRestart(context, 200L)
                    }
                    SpeechRecognizer.ERROR_CLIENT -> { // Code 5
                        _speechPartialText.value = ""
                        if (!hasRetriedError5) {
                            hasRetriedError5 = true
                            recreateRecognizerAndStart(context, 500L)
                        } else {
                            _isListening.value = false
                            cancelNoSpeechTimer()
                            _speechNote.value = "خطای سرویس تشخیص گفتار (کد 5)"
                            destroyRecognizer()
                        }
                    }
                    SpeechRecognizer.ERROR_RECOGNIZER_BUSY -> { // Code 8
                        _speechPartialText.value = ""
                        if (!hasRetriedError8) {
                            hasRetriedError8 = true
                            recreateRecognizerAndStart(context, 500L)
                        } else {
                            _isListening.value = false
                            cancelNoSpeechTimer()
                            _speechNote.value = "خطای سرویس تشخیص گفتار (کد 8)"
                            destroyRecognizer()
                        }
                    }
                    SpeechRecognizer.ERROR_AUDIO -> { // Code 3
                        _isListening.value = false
                        _speechPartialText.value = ""
                        cancelNoSpeechTimer()
                        _speechNote.value = "مشکل میکروفون (کد 3)"
                        destroyRecognizer()
                    }
                    SpeechRecognizer.ERROR_INSUFFICIENT_PERMISSIONS -> { // Code 9
                        _isListening.value = false
                        _isSpeechEnabled.value = false
                        _isSpeechPermissionPermanentlyDenied.value = true
                        _speechPartialText.value = ""
                        cancelNoSpeechTimer()
                        _speechNote.value = "دسترسی میکروفون داده نشده است (کد 9)"
                        destroyRecognizer()
                    }
                    SpeechRecognizer.ERROR_NETWORK_TIMEOUT,
                    SpeechRecognizer.ERROR_NETWORK,
                    SpeechRecognizer.ERROR_SERVER,
                    11 -> { // 1, 2, 4, 11 (ERROR_SERVER_DISCONNECTED)
                        _isListening.value = false
                        _speechPartialText.value = ""
                        cancelNoSpeechTimer()
                        _speechNote.value = "اتصال به سرویس تشخیص گفتار برقرار نشد (کد $error)"
                        destroyRecognizer()
                    }
                    12, 13 -> { // ERROR_LANGUAGE_NOT_SUPPORTED, ERROR_LANGUAGE_UNAVAILABLE
                        _isListening.value = false
                        _speechPartialText.value = ""
                        cancelNoSpeechTimer()
                        _speechNote.value = "زبان فارسی روی این گوشی در دسترس نیست (کد $error)"
                        destroyRecognizer()
                    }
                    else -> {
                        _isListening.value = false
                        _speechPartialText.value = ""
                        cancelNoSpeechTimer()
                        _speechNote.value = "خطای سرویس تشخیص گفتار (کد $error)"
                        destroyRecognizer()
                    }
                }
            }

            override fun onResults(results: Bundle?) {
                if (!_isListening.value) return
                resetNoSpeechTimer()

                val matches = results?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                if (!matches.isNullOrEmpty()) {
                    val recognized = matches[0]
                    if (recognized.isNotBlank()) {
                        appendToFreeText(recognized)
                    }
                }
                _speechPartialText.value = ""

                if (_isListening.value) {
                    _speechNote.value = "در حال شنیدن… برای توقف دوباره بزنید"
                    scheduleSilentRestart(context, 200L)
                }
            }

            override fun onPartialResults(partialResults: Bundle?) {
                if (!_isListening.value) return
                resetNoSpeechTimer()
                val matches = partialResults?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                if (!matches.isNullOrEmpty()) {
                    _speechPartialText.value = matches[0]
                }
            }

            override fun onEvent(eventType: Int, params: Bundle?) {}
        }
    }

    private fun startNoSpeechTimer() {
        cancelNoSpeechTimer()
        noSpeechTimeoutRunnable = Runnable {
            if (_isListening.value) {
                _speechNote.value = "هنوز صدایی تشخیص داده نشده — میکروفون و اتصال را بررسی کنید"
            }
        }
        mainHandler.postDelayed(noSpeechTimeoutRunnable!!, NO_SPEECH_TIMEOUT_MS)
    }

    private fun resetNoSpeechTimer() {
        if (_isListening.value) {
            startNoSpeechTimer()
        }
    }

    private fun cancelNoSpeechTimer() {
        noSpeechTimeoutRunnable?.let { mainHandler.removeCallbacks(it) }
        noSpeechTimeoutRunnable = null
    }

    private fun scheduleSilentRestart(context: Context, delayMillis: Long) {
        mainHandler.postDelayed({
            if (_isListening.value) {
                try {
                    startListeningInternal(context)
                } catch (e: Exception) {
                    recreateRecognizerAndStart(context, 300L)
                }
            }
        }, delayMillis)
    }

    private fun recreateRecognizerAndStart(context: Context, delayMillis: Long) {
        mainHandler.postDelayed({
            if (_isListening.value) {
                destroyRecognizer()
                try {
                    val recognizer = SpeechRecognizer.createSpeechRecognizer(context.applicationContext)
                    recognizer.setRecognitionListener(createRecognitionListener(context))
                    speechRecognizer = recognizer
                    startListeningInternal(context)
                } catch (e: Exception) {
                    _isListening.value = false
                    _speechNote.value = "خطای سرویس تشخیص گفتار: ${e.message}"
                    destroyRecognizer()
                }
            }
        }, delayMillis)
    }

    fun stopSpeechRecognition() {
        _isListening.value = false
        _speechPartialText.value = ""
        _speechNote.value = null
        cancelNoSpeechTimer()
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

    fun setSpeechPermissionDenied(isPermanentlyDenied: Boolean) {
        _isListening.value = false
        _speechPartialText.value = ""
        _isSpeechPermissionPermanentlyDenied.value = isPermanentlyDenied
        _speechNote.value = if (isPermanentlyDenied) {
            "دسترسی میکروفون رد شده است. لطفاً از بخش تنظیمات گوشی به برنامه دسترسی دهید."
        } else {
            "دسترسی میکروفون داده نشده است (کد 9)"
        }
        cancelNoSpeechTimer()
        destroyRecognizer()
    }

    fun appendToFreeText(transcribedText: String) {
        val clean = transcribedText.trim()
        if (clean.isBlank()) return
        val current = _freeText.value.trim()
        _freeText.value = if (current.isEmpty()) {
            clean
        } else {
            "$current $clean"
        }
    }

    override fun onCleared() {
        super.onCleared()
        stopSpeechRecognition()
    }

    fun loadGuideConfig() {
        var json = prefs.getString("guide_json_v7", null)
        if (json.isNullOrBlank()) {
            json = try {
                getApplication<Application>().assets.open("report_writing_guide_FINAL.json")
                    .bufferedReader(Charsets.UTF_8).use { it.readText() }
            } catch (e: Exception) {
                ReportGuideParser.getDefaultSeedGuideJson()
            }
            prefs.edit().putString("guide_json_v7", json).apply()
        }
        _rawJson.value = json
        val parsed = ReportGuideParser.parseGuideJson(json)
        if (parsed.templates.isNotEmpty()) {
            _guideConfig.value = parsed
            _selectedTemplate.value = parsed.templates.first()
        } else {
            val seedJson = ReportGuideParser.getDefaultSeedGuideJson()
            _rawJson.value = seedJson
            val seedParsed = ReportGuideParser.parseGuideJson(seedJson)
            _guideConfig.value = seedParsed
            _selectedTemplate.value = seedParsed.templates.firstOrNull()
        }
    }

    fun importCustomGuideJson(jsonStr: String): Boolean {
        val parsed = ReportGuideParser.parseGuideJson(jsonStr)
        if (parsed.templates.isNotEmpty() || parsed.terminologyCorrections.isNotEmpty()) {
            prefs.edit().putString("guide_json_v7", jsonStr).apply()
            _rawJson.value = jsonStr
            _guideConfig.value = parsed
            _selectedTemplate.value = parsed.templates.firstOrNull()
            return true
        }
        return false
    }

    fun resetGuideToDefault() {
        val seedJson = try {
            getApplication<Application>().assets.open("report_writing_guide_FINAL.json")
                .bufferedReader(Charsets.UTF_8).use { it.readText() }
        } catch (e: Exception) {
            ReportGuideParser.getDefaultSeedGuideJson()
        }
        prefs.edit().putString("guide_json_v7", seedJson).apply()
        loadGuideConfig()
    }

    fun openImportDialog() { _isImportDialogOpen.value = true }
    fun closeImportDialog() { _isImportDialogOpen.value = false }

    fun openNurseInfoDialog() {
        _isNurseInfoDialogOpen.value = true
    }

    fun closeNurseInfoDialog() {
        _isNurseInfoDialogOpen.value = false
    }

    fun saveNurseInfo(name: String, role: String) {
        val trimmedName = name.trim()
        val trimmedRole = role.trim()
        val combined = if (trimmedName.isNotBlank() && trimmedRole.isNotBlank()) {
            "$trimmedName — $trimmedRole"
        } else {
            trimmedName.ifBlank { trimmedRole }
        }

        _nurseName.value = trimmedName
        _nurseRole.value = trimmedRole
        _nurseNameAndRole.value = combined

        prefs.edit()
            .putString("saved_nurse_name", trimmedName)
            .putString("saved_nurse_role", trimmedRole)
            .putString("saved_nurse_name_and_role", combined)
            .apply()

        _isNurseInfoDialogOpen.value = false

        // If preview is open and report save was waiting for nurse info, complete the save
        if (_isPreviewOpen.value) {
            saveCurrentReport()
        }
    }

    fun updateNurseNameAndRole(value: String) {
        _nurseNameAndRole.value = value
        prefs.edit().putString("saved_nurse_name_and_role", value).apply()
    }

    fun selectTemplate(template: ReportTemplateConfig) {
        _selectedTemplate.value = template
    }

    fun selectShift(shift: String) {
        _selectedShift.value = shift
    }

    fun updatePatientBedOrCode(value: String) {
        _patientDemographics.value = _patientDemographics.value.copy(bedOrCode = value)
    }

    fun updatePatientAge(value: String) {
        _patientDemographics.value = _patientDemographics.value.copy(age = value)
    }

    fun updatePatientGender(gender: String) {
        val current = _patientDemographics.value.gender
        _patientDemographics.value = _patientDemographics.value.copy(gender = if (current == gender) "" else gender)
    }

    fun updatePatientAdmissionType(admission: String) {
        val current = _patientDemographics.value.admissionType
        _patientDemographics.value = _patientDemographics.value.copy(admissionType = if (current == admission) "" else admission)
    }

    fun addMedLabRow() {
        _medLabRows.value = _medLabRows.value + MedLabRow()
    }

    fun removeMedLabRow(id: String) {
        val current = _medLabRows.value
        val updated = current.filterNot { it.id == id }
        _medLabRows.value = if (updated.isEmpty()) listOf(MedLabRow()) else updated
    }

    fun updateMedLabRow(id: String, name: String, doseAmount: String, time: String, route: String = "") {
        _medLabRows.value = _medLabRows.value.map {
            if (it.id == id) it.copy(name = name, doseAmount = doseAmount, time = time, route = route) else it
        }
    }

    fun updateMedLabRowName(id: String, name: String) {
        _medLabRows.value = _medLabRows.value.map {
            if (it.id == id) it.copy(name = name) else it
        }
    }

    fun updateMedLabRowDoseAmount(id: String, doseAmount: String) {
        _medLabRows.value = _medLabRows.value.map {
            if (it.id == id) it.copy(doseAmount = doseAmount) else it
        }
    }

    fun updateMedLabRowRoute(id: String, route: String) {
        _medLabRows.value = _medLabRows.value.map {
            if (it.id == id) it.copy(route = route) else it
        }
    }

    fun updateMedLabRowCustomRoute(id: String, customRoute: String) {
        _medLabRows.value = _medLabRows.value.map {
            if (it.id == id) it.copy(customRoute = customRoute) else it
        }
    }

    fun updateMedLabRowTime(id: String, time: String) {
        _medLabRows.value = _medLabRows.value.map {
            if (it.id == id) it.copy(time = time) else it
        }
    }

    fun toggleMedLabRowReference(id: String) {
        _medLabRows.value = _medLabRows.value.map {
            if (it.id == id) it.copy(isReferenceExpanded = !it.isReferenceExpanded) else it
        }
    }

    fun updateFreeText(text: String) {
        _freeText.value = text
    }

    fun updatePreviewContent(content: String) {
        _previewContent.value = content
        reScanTerminologyAndMissingSections(content)
    }

    /**
     * Builds ONE unified shift report:
     * Header (Template + Shift)
     * Patient Demographics (if filled)
     * Narrative text body
     * Clearly labeled "داروها و آزمایشات" section listing each filled table row as one line (or omitted if table is empty)
     */
    fun buildAndOpenPreview() {
        val rawBody = _freeText.value.trim()
        val validRows = _medLabRows.value.filter { it.isComplete }

        val assembledHeader = buildString {
            append("📋 گزارش شیفت پرستاری (شیفت: ")
            append(_selectedShift.value)
            append(")\n")
            if (_nurseNameAndRole.value.isNotBlank()) {
                append("👩‍⚕️ نام و سمت پرستار: ")
                append(_nurseNameAndRole.value.trim())
                append("\n")
            }
            if (_patientDemographics.value.isFilled) {
                append("👤 مشخصات: ")
                append(_patientDemographics.value.toSummaryLine())
                append("\n")
            }
            append("───────────────────────\n")
        }

        val fullText = buildString {
            append(assembledHeader)
            if (rawBody.isNotBlank()) {
                append(rawBody)
            } else if (validRows.isEmpty()) {
                append("(شرح گزارشی نوشته نشده است)")
            }

            if (validRows.isNotEmpty()) {
                if (rawBody.isNotBlank()) {
                    append("\n\n")
                }
                append("💊 داروها و آزمایشات:\n")
                validRows.forEach { row ->
                    val r = row.effectiveRoute
                    if (r.isNotBlank()) {
                        append("• ${row.name.trim()} — ${row.doseAmount.trim()} — $r — ${row.time.trim()}\n")
                    } else {
                        append("• ${row.name.trim()} — ${row.doseAmount.trim()} — ${row.time.trim()}\n")
                    }
                }
            }
        }.trim()

        _editingReport.value = null
        _previewContent.value = fullText

        reScanTerminologyAndMissingSections(fullText)

        _isPreviewOpen.value = true
    }

    /**
     * Re-scans current preview text for terminology corrections & missing sections
     */
    private fun reScanTerminologyAndMissingSections(text: String) {
        val allCorrections = _guideConfig.value.terminologyCorrections
        val normalizedText = normalizePersianText(text)

        val matches = allCorrections.filter { correction ->
            val normWrong = normalizePersianText(correction.wrong)
            normWrong.isNotBlank() && normalizedText.contains(normWrong, ignoreCase = true)
        }
        _detectedTermCorrections.value = matches

        // Check required elements from template (or default template)
        val template = _selectedTemplate.value ?: _guideConfig.value.templates.firstOrNull()
        if (template != null) {
            val missing = mutableListOf<String>()
            template.requiredElements.forEach { req ->
                val keywordFound = req.keywords.any { kw ->
                    val normKw = normalizePersianText(kw)
                    normKw.isNotBlank() && normalizedText.contains(normKw, ignoreCase = true)
                }
                if (!keywordFound) {
                    missing.add(req.label)
                }
            }
            _missingSectionLabels.value = missing
        } else {
            _missingSectionLabels.value = emptyList()
        }
    }

    /**
     * Replaces a specific terminology mistake in the editable preview text.
     * Never auto-replaces without user tapping the suggestion.
     */
    fun applyTerminologyCorrection(wrong: String, correct: String) {
        val editing = _editingReport.value
        if (editing != null && editing.isLocked()) {
            return
        }

        val currentText = _previewContent.value
        val regex = buildFlexibleRegexForWrong(wrong)

        val updated = if (regex.containsMatchIn(currentText)) {
            currentText.replace(regex, correct)
        } else if (currentText.contains(wrong, ignoreCase = true)) {
            currentText.replace(wrong, correct, ignoreCase = true)
        } else {
            currentText
        }

        if (updated != currentText) {
            _previewContent.value = updated
            reScanTerminologyAndMissingSections(updated)
        }
    }

    /**
     * Opens an existing saved report from history
     */
    fun openExistingReport(report: ClinicalReport) {
        _editingReport.value = report
        _previewContent.value = report.formattedContent
        val isShiftReport = report.templateType == "shift_report" || report.templateType == "SHIFT" || report.formattedContent.contains("شیفت")
        if (isShiftReport) {
            reScanTerminologyAndMissingSections(report.formattedContent)
        } else {
            _detectedTermCorrections.value = emptyList()
            _missingSectionLabels.value = emptyList()
        }
        _isPreviewOpen.value = true
    }

    fun closePreview() {
        _isPreviewOpen.value = false
        _editingReport.value = null
    }

    /**
     * EXPLICIT Save function called ONLY when user taps "ذخیره گزارش" (Save Report)
     */
    fun saveCurrentReport() {
        val existing = _editingReport.value
        if (existing != null && existing.isLocked()) {
            closePreview()
            return
        }

        val content = _previewContent.value.trim()
        if (content.isBlank()) return

        val patientCodeVal = if (existing != null) {
            existing.patientCode
        } else if (_patientDemographics.value.bedOrCode.isNotBlank()) {
            _patientDemographics.value.bedOrCode.trim()
        } else {
            // Find lines starting with تخت or کد or P
            val lines = content.lines()
            val codeLine = lines.firstOrNull { it.contains("تخت") || it.contains("کد") }
            codeLine?.trim() ?: "گزارش ثبت‌شده"
        }

        val nurseVal = if (existing != null) {
            existing.nurseNameAndRole.ifBlank { _nurseNameAndRole.value.trim() }
        } else {
            _nurseNameAndRole.value.trim()
        }

        if (nurseVal.isBlank()) {
            _isNurseInfoDialogOpen.value = true
            return
        }

        val templateId = existing?.templateType ?: (_selectedTemplate.value?.templateId ?: "shift_report")

        val reportToSave = ClinicalReport(
            id = existing?.id ?: 0L,
            templateType = templateId,
            patientCode = patientCodeVal,
            nurseNameAndRole = nurseVal,
            formattedContent = content,
            timestampMillis = existing?.timestampMillis ?: System.currentTimeMillis()
        )

        viewModelScope.launch {
            reportRepository.saveReport(reportToSave)
            closePreview()
            _freeText.value = ""
            _medLabRows.value = listOf(MedLabRow())
        }
    }

    fun requestDeleteReport(report: ClinicalReport) {
        if (report.isLocked()) return
        _reportToDelete.value = report
    }

    fun dismissDeleteConfirmation() {
        _reportToDelete.value = null
    }

    fun confirmDeleteReport() {
        val report = _reportToDelete.value ?: return
        if (report.isLocked()) {
            _reportToDelete.value = null
            return
        }
        viewModelScope.launch {
            reportRepository.deleteReport(report)
            _reportToDelete.value = null
        }
    }
}
