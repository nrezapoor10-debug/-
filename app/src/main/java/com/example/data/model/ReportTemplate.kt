package com.example.data.model

data class RequiredElement(
    val id: String,
    val label: String,
    val keywords: List<String>
)

data class ReportTemplateConfig(
    val templateId: String,
    val templateName: String,
    val requiredElements: List<RequiredElement>
)

data class TerminologyCorrection(
    val wrong: String,
    val correct: String
)

data class ReportWritingGuideConfig(
    val fileLastUpdated: String = "",
    val templates: List<ReportTemplateConfig>,
    val terminologyCorrections: List<TerminologyCorrection>,
    val clinicalNotes: List<String> = emptyList()
)
