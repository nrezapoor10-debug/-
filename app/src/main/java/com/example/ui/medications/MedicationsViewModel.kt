package com.example.ui.medications

import android.app.Application
import android.net.Uri
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.AppDatabase
import com.example.data.model.CalculationMethod
import com.example.data.model.Drug
import com.example.data.model.ReferenceDocument
import com.example.data.parser.DrugDataParser
import com.example.data.repository.DrugRepository
import com.example.data.repository.ReferenceDocRepository
import com.example.domain.CalculationResult
import com.example.domain.DoseCalculator
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch


data class FileMetadata(
    val verifiedBy: String = "",
    val approvalDate: String = "",
    val fileLastUpdated: String = ""
)

class MedicationsViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: DrugRepository
    private val referenceDocRepository: ReferenceDocRepository
    private val reportDao = AppDatabase.getDatabase(application).reportDao()

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage

    fun clearErrorMessage() {
        _errorMessage.value = null
    }

    fun setErrorMessage(message: String) {
        _errorMessage.value = message
    }

    init {
        val db = AppDatabase.getDatabase(application)
        repository = DrugRepository(db.drugDao())
        referenceDocRepository = ReferenceDocRepository(db.referenceDocDao())

        viewModelScope.launch {
            try {
                repository.ensureInitialDataSeeded()
            } catch (e: Exception) {
                _errorMessage.value = "خطا در بارگذاری اولیه پایگاه داده داروها: ${e.localizedMessage ?: e.message ?: "دلیل نامشخص"}"
            }
            try {
                referenceDocRepository.ensureInitialDocsSeeded(application)
            } catch (e: Exception) {
                // Non-fatal
            }
        }
    }

    val allReports: StateFlow<List<com.example.data.model.ClinicalReport>> = reportDao.getAllReports().stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    val referenceDocs: StateFlow<List<ReferenceDocument>> = referenceDocRepository.allDocs.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    private val _selectedDocForViewing = MutableStateFlow<ReferenceDocument?>(null)
    val selectedDocForViewing: StateFlow<ReferenceDocument?> = _selectedDocForViewing

    private val _docToRename = MutableStateFlow<ReferenceDocument?>(null)
    val docToRename: StateFlow<ReferenceDocument?> = _docToRename

    fun selectDocForViewing(doc: ReferenceDocument?) {
        _selectedDocForViewing.value = doc
    }

    fun openRenameDocDialog(doc: ReferenceDocument?) {
        _docToRename.value = doc
    }

    fun closeRenameDocDialog() {
        _docToRename.value = null
    }

    fun addReferenceDocFromUri(uri: Uri, customTitle: String? = null, onComplete: ((ReferenceDocument?) -> Unit)? = null) {
        viewModelScope.launch {
            val doc = referenceDocRepository.addDocFromUri(getApplication(), uri, customTitle)
            onComplete?.invoke(doc)
        }
    }

    fun renameReferenceDoc(doc: ReferenceDocument, newTitle: String) {
        viewModelScope.launch {
            referenceDocRepository.updateDocTitle(doc, newTitle)
            if (_selectedDocForViewing.value?.id == doc.id) {
                _selectedDocForViewing.value = _selectedDocForViewing.value?.copy(title = newTitle.trim())
            }
            closeRenameDocDialog()
        }
    }

    fun deleteReferenceDoc(doc: ReferenceDocument) {
        viewModelScope.launch {
            referenceDocRepository.deleteDoc(getApplication(), doc)
            if (_selectedDocForViewing.value?.id == doc.id) {
                _selectedDocForViewing.value = null
            }
            if (_docToRename.value?.id == doc.id) {
                _docToRename.value = null
            }
        }
    }

    enum class DrugClinicalFilter(val label: String) {
        HIGH_RISK("داروهای پرخطر"),
        NEEDS_REVIEW("نیاز به بررسی")
    }

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery

    private val _selectedClinicalFilter = MutableStateFlow<DrugClinicalFilter?>(null)
    val selectedClinicalFilter: StateFlow<DrugClinicalFilter?> = _selectedClinicalFilter

    private val _selectedMethodFilter = MutableStateFlow<CalculationMethod?>(null)
    val selectedMethodFilter: StateFlow<CalculationMethod?> = _selectedMethodFilter

    val allDrugs: StateFlow<List<Drug>> = repository.allDrugs.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    val filteredDrugs: StateFlow<List<Drug>> = combine(
        allDrugs,
        _searchQuery,
        _selectedClinicalFilter
    ) { drugs, query, filter ->
        val trimmedQuery = query.trim()
        val normQuery = normalizeForSearch(trimmedQuery)
        val compactQuery = normQuery.replace(" ", "")
        val queryTokens = normQuery.split("\\s+".toRegex()).filter { it.isNotBlank() }

        drugs.filter { drug ->
            val matchesFilter = when (filter) {
                null -> true
                DrugClinicalFilter.HIGH_RISK -> drug.isHighRisk
                DrugClinicalFilter.NEEDS_REVIEW -> drug.needsHumanReview
            }
            if (!matchesFilter) return@filter false

            if (trimmedQuery.isBlank()) return@filter true

            val pName = normalizeForSearch(drug.drugName)
            val gName = normalizeForSearch(drug.genericNameEn)
            val tName = normalizeForSearch(drug.tradeNames)
            val ind = normalizeForSearch(drug.indications)
            val pClass = normalizeForSearch(drug.pharmClass)
            val tClass = normalizeForSearch(drug.therapeuticClass)

            val namesCorpus = "$pName $gName $tName"
            val namesCompact = namesCorpus.replace(" ", "")

            val fullCorpus = "$namesCorpus $ind $pClass $tClass"
            val fullCompact = fullCorpus.replace(" ", "")

            namesCompact.contains(compactQuery) ||
                fullCompact.contains(compactQuery) ||
                (queryTokens.isNotEmpty() && queryTokens.all { token ->
                    fullCorpus.contains(token) || fullCompact.contains(token.replace(" ", ""))
                })
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    val fileMetadata: StateFlow<FileMetadata> = allDrugs.combine(MutableStateFlow(Unit)) { drugs, _ ->
        val firstWithMeta = drugs.firstOrNull { it.fileLastUpdated.isNotBlank() || it.verifiedBy.isNotBlank() }
        val rawVerifier = firstWithMeta?.verifiedBy.orEmpty().trim()
        val cleanVerifier = if (rawVerifier.contains("سارا") || rawVerifier.contains("علوی")) "" else rawVerifier
        FileMetadata(
            verifiedBy = cleanVerifier,
            approvalDate = firstWithMeta?.approvalDate ?: "",
            fileLastUpdated = firstWithMeta?.fileLastUpdated ?: "2026-08-15"
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = FileMetadata("", "", "2026-08-15")
    )

    // Interactive Calculator State
    private val _selectedDrug = MutableStateFlow<Drug?>(null)
    val selectedDrug: StateFlow<Drug?> = _selectedDrug

    private val _patientWeightKg = MutableStateFlow("70.0")
    val patientWeightKg: StateFlow<String> = _patientWeightKg

    private val _patientHeightCm = MutableStateFlow("170.0")
    val patientHeightCm: StateFlow<String> = _patientHeightCm

    private val _infusionVolumeMl = MutableStateFlow("1000.0")
    val infusionVolumeMl: StateFlow<String> = _infusionVolumeMl

    private val _infusionTimeMinutes = MutableStateFlow("60.0")
    val infusionTimeMinutes: StateFlow<String> = _infusionTimeMinutes

    private val _dropFactorGttMl = MutableStateFlow(20) // 10, 15, 20, 60
    val dropFactorGttMl: StateFlow<Int> = _dropFactorGttMl

    val calculationResult: StateFlow<CalculationResult?> = combine(
        _selectedDrug,
        _patientWeightKg,
        _patientHeightCm,
        _infusionVolumeMl,
        _infusionTimeMinutes,
        _dropFactorGttMl
    ) { args: Array<Any?> ->
        val drug = args[0] as? Drug
        val wStr = (args[1] as? String) ?: ""
        val hStr = (args[2] as? String) ?: ""
        val volStr = (args[3] as? String) ?: ""
        val timeStr = (args[4] as? String) ?: ""
        val dropFactor = (args[5] as? Int) ?: 20

        if (drug == null) null
        else {
            val weight = wStr.toDoubleOrNull()
            val height = hStr.toDoubleOrNull()
            val volume = volStr.toDoubleOrNull()
            val timeMin = timeStr.toDoubleOrNull()

            DoseCalculator.calculate(
                drug = drug,
                patientWeightKg = weight,
                patientHeightCm = height,
                infusionVolumeMl = volume,
                infusionTimeMinutes = timeMin,
                dropFactorGttMl = dropFactor
            )
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = null
    )

    // Dialog visibilities
    private val _isImportDialogOpen = MutableStateFlow(false)
    val isImportDialogOpen: StateFlow<Boolean> = _isImportDialogOpen

    private val _isExportDialogOpen = MutableStateFlow(false)
    val isExportDialogOpen: StateFlow<Boolean> = _isExportDialogOpen

    private val _exportContent = MutableStateFlow("")
    val exportContent: StateFlow<String> = _exportContent

    private val _isAddEditOpen = MutableStateFlow(false)
    val isAddEditOpen: StateFlow<Boolean> = _isAddEditOpen

    private val _drugToEdit = MutableStateFlow<Drug?>(null)
    val drugToEdit: StateFlow<Drug?> = _drugToEdit

    fun onSearchQueryChange(query: String) {
        _searchQuery.value = query
    }

    fun onClinicalFilterSelect(filter: DrugClinicalFilter?) {
        _selectedClinicalFilter.value = if (_selectedClinicalFilter.value == filter) null else filter
    }

    fun onMethodFilterSelect(filter: CalculationMethod?) {
        _selectedMethodFilter.value = if (_selectedMethodFilter.value == filter) null else filter
    }

    fun selectDrug(drug: Drug?) {
        _selectedDrug.value = drug
    }

    fun selectDrugForCalculation(drug: Drug?) {
        selectDrug(drug)
    }

    fun updatePatientWeight(weight: String) {
        _patientWeightKg.value = weight
    }

    fun updatePatientHeight(height: String) {
        _patientHeightCm.value = height
    }

    fun updateInfusionVolume(volume: String) {
        _infusionVolumeMl.value = volume
    }

    fun updateInfusionTime(time: String) {
        _infusionTimeMinutes.value = time
    }

    fun updateDropFactor(dropFactor: Int) {
        _dropFactorGttMl.value = dropFactor
    }

    fun openImportDialog() {
        _isImportDialogOpen.value = true
    }

    fun closeImportDialog() {
        _isImportDialogOpen.value = false
    }

    fun openExportDialog(formatCsv: Boolean) {
        val drugs = allDrugs.value
        _exportContent.value = if (formatCsv) DrugDataParser.exportToCsv(drugs) else DrugDataParser.exportToJson(drugs)
        _isExportDialogOpen.value = true
    }

    fun closeExportDialog() {
        _isExportDialogOpen.value = false
    }

    fun openAddDrugDialog(drug: Drug? = null) {
        _drugToEdit.value = drug
        _isAddEditOpen.value = true
    }

    fun closeAddEditDialog() {
        _isAddEditOpen.value = false
        _drugToEdit.value = null
    }

    fun importFileContent(content: String, replaceExisting: Boolean): Int {
        return try {
            val trimmed = content.trim()
            if (trimmed.isBlank()) {
                val msg = "متن فایل وارد شده خالی است."
                _errorMessage.value = msg
                return 0
            }
            val parsedDrugs = if (trimmed.startsWith("[") || trimmed.startsWith("{")) {
                DrugDataParser.parseJson(trimmed)
            } else {
                DrugDataParser.parseCsv(trimmed)
            }

            if (parsedDrugs.isEmpty()) {
                val msg = "هیچ دارویی در متن وارد شده یافت نشد. لطفاً فرمت CSV یا JSON را بررسی نمایید."
                _errorMessage.value = msg
                return 0
            }

            viewModelScope.launch {
                try {
                    repository.importDrugs(parsedDrugs, replaceExisting)
                    _errorMessage.value = null
                } catch (e: Exception) {
                    _errorMessage.value = "خطا در ثبت داروها در پایگاه داده: ${e.localizedMessage ?: e.message ?: "دلیل نامشخص"}"
                }
            }
            parsedDrugs.size
        } catch (e: Exception) {
            val errorMsg = "خطا در پردازش فایل داروها: ${e.localizedMessage ?: e.message ?: "فرمت نامعتبر"}"
            _errorMessage.value = errorMsg
            0
        }
    }

    fun saveDrug(drug: Drug) {
        viewModelScope.launch {
            try {
                if (drug.id == 0L) {
                    repository.insertDrug(drug)
                } else {
                    repository.updateDrug(drug)
                }
                _errorMessage.value = null
            } catch (e: Exception) {
                _errorMessage.value = "خطا در ذخیره دارو: ${e.localizedMessage ?: e.message ?: "دلیل نامشخص"}"
            }
        }
    }

    fun deleteDrug(drug: Drug) {
        viewModelScope.launch {
            try {
                repository.deleteDrug(drug.id)
                if (_selectedDrug.value?.id == drug.id) {
                    _selectedDrug.value = null
                }
                _errorMessage.value = null
            } catch (e: Exception) {
                _errorMessage.value = "خطا در حذف دارو: ${e.localizedMessage ?: e.message ?: "دلیل نامشخص"}"
            }
        }
    }

    fun resetToDefaults() {
        viewModelScope.launch {
            try {
                repository.resetToDefaults()
                _errorMessage.value = null
            } catch (e: Exception) {
                _errorMessage.value = "خطا در بازگردانی داروهای پیش‌فرض: ${e.localizedMessage ?: e.message ?: "دلیل نامشخص"}"
            }
        }
    }



    companion object {
        /**
         * Normalizes text for search:
         * - Converts to lowercase (case-insensitive for English generic & trade names)
         * - Removes ZWNJ (\u200C), ZWJ, and zero-width spaces
         * - Unifies Arabic/Persian letter variants: ي/ى/ئ -> ی, ك -> ک, ة/ۀ -> ه, آ/أ/إ -> ا
         * - Normalizes Persian/Arabic digits
         */
        fun normalizeForSearch(text: String): String {
            if (text.isEmpty()) return ""
            return text.lowercase()
                .replace("\u200C", "") // ZWNJ (نیم‌فاصله)
                .replace("\u200D", "") // ZWJ
                .replace("\u200E", "") // LRM
                .replace("\u200F", "") // RLM
                .replace("\u0640", "") // Tatweel/Kashida (ـ)
                .replace("\uFEFF", "") // BOM
                .replace('ي', 'ی')     // Arabic Yeh -> Persian Yeh
                .replace('ئ', 'ی')
                .replace('ى', 'ی')
                .replace('ك', 'ک')     // Arabic Kaf -> Persian Keheh
                .replace('آ', 'ا')
                .replace('أ', 'ا')
                .replace('إ', 'ا')
                .replace('ة', 'ه')
                .replace('ۀ', 'ه')
                .replace('۰', '0').replace('۱', '1').replace('۲', '2').replace('۳', '3').replace('۴', '4')
                .replace('۵', '5').replace('۶', '6').replace('۷', '7').replace('۸', '8').replace('۹', '9')
                .replace('٠', '0').replace('١', '1').replace('٢', '2').replace('٣', '3').replace('٤', '4')
                .replace('٥', '5').replace('٦', '6').replace('٧', '7').replace('٨', '8').replace('٩', '9')
                .trim()
        }
    }
}
