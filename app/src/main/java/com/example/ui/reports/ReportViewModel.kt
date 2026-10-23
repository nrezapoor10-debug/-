package com.example.ui.reports

import android.app.Application
import android.content.Context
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

    // Isolated Voice Dictation Engine
    private val _requestKeyboardFocus = MutableStateFlow(false)
    val requestKeyboardFocus: StateFlow<Boolean> = _requestKeyboardFocus.asStateFlow()

    fun consumeKeyboardFocus() {
        _requestKeyboardFocus.value = false
    }

    private val voiceDictation = VoiceDictation(
        onAppendText = { text -> appendToFreeText(text) },
        onRequestFocusAndKeyboard = { _requestKeyboardFocus.value = true }
    )

    val isListening: StateFlow<Boolean> = voiceDictation.isListening
    val dictationState: StateFlow<DictationState> = voiceDictation.dictationState
    val speechSessionNumber: StateFlow<Int> = voiceDictation.sessionNumber
    val speechSoundLevelBars: StateFlow<Int> = voiceDictation.soundLevelBars
    val isSpeechSilenceWarning: StateFlow<Boolean> = voiceDictation.isSilenceWarning
    val speechPartialText: StateFlow<String> = voiceDictation.partialText
    val speechNote: StateFlow<String?> = voiceDictation.statusMessage
    val showSpeechFallbackButtons: StateFlow<Boolean> = voiceDictation.showFallbackButtons
    val speechEventLogs: StateFlow<List<VoiceEventLog>> = voiceDictation.eventLogs
    val isPermissionPermanentlyDenied: StateFlow<Boolean> = voiceDictation.isPermissionPermanentlyDenied
    val isSpeechPermissionPermanentlyDenied: StateFlow<Boolean> = isPermissionPermanentlyDenied
    val showTokenConfigDialog: StateFlow<Boolean> = voiceDictation.showTokenConfigDialog
    private val _isSpeechEnabled = MutableStateFlow(true)
    val isSpeechEnabled: StateFlow<Boolean> = _isSpeechEnabled.asStateFlow()

    fun openTokenConfig() {
        voiceDictation.openTokenConfig()
    }

    fun closeTokenConfig() {
        voiceDictation.closeTokenConfig()
    }

    fun saveIoTypeToken(context: Context, token: String, tokenType: String) {
        voiceDictation.saveToken(context, token, tokenType)
    }

    fun getIoTypeToken(context: Context): Pair<String, String> {
        return voiceDictation.getToken(context)
    }

    fun triggerKeyboardInputPrompt() {
        _requestKeyboardFocus.value = true
    }

    companion object {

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
        voiceDictation.toggle(context)
    }

    fun startSpeechRecognition(context: Context) {
        voiceDictation.start(context)
    }

    fun stopSpeechRecognition() {
        voiceDictation.stop()
    }

    fun setSpeechPermissionDenied(isPermanentlyDenied: Boolean) {
        voiceDictation.onPermissionDenied(isPermanentlyDenied)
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
