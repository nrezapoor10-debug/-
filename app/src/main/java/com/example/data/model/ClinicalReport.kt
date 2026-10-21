package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

enum class ReportTemplateType(
    val titlePersian: String,
    val descriptionPersian: String,
    val iconName: String
) {
    SHIFT(
        titlePersian = "گزارش شیفت پرستاری",
        descriptionPersian = "ثبت جامع شیفت، علائم حیاتی، وقایع و داروها",
        iconName = "shift"
    )
}

@Entity(tableName = "clinical_reports")
data class ClinicalReport(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val templateType: String = "shift_report", // "SHIFT", "shift_report"
    val patientCode: String,   // Bed or Patient Code e.g., "تخت ۴ - کد B12" (NO real names)
    val nurseNameAndRole: String = "", // "نام و سمت پرستار" e.g., "پرستار رضاپور - مسئول شیفت"
    val formattedContent: String, // Assembled text preview
    val timestampMillis: Long = System.currentTimeMillis()
) {
    fun getTemplateTypeEnum(): ReportTemplateType {
        return ReportTemplateType.SHIFT
    }

    fun getFormattedDatePersian(): String {
        val sdf = SimpleDateFormat("yyyy/MM/dd - HH:mm", Locale.US)
        return sdf.format(Date(timestampMillis))
    }

    fun getDayGroupHeaderPersian(): String {
        val sdf = SimpleDateFormat("yyyy/MM/dd", Locale.US)
        return sdf.format(Date(timestampMillis))
    }

    fun isLocked(currentTimeMillis: Long = System.currentTimeMillis()): Boolean {
        val tenHoursMillis = 10 * 60 * 60 * 1000L
        return (currentTimeMillis - timestampMillis) > tenHoursMillis
    }
}
