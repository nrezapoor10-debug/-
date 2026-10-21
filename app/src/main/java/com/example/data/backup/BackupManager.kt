package com.example.data.backup

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.core.content.FileProvider
import com.example.data.local.DrugDao
import com.example.data.local.ReportDao
import com.example.data.model.ClinicalReport
import com.example.data.model.Drug
import com.example.data.parser.DrugDataParser
import org.json.JSONArray
import org.json.JSONObject
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

data class DatabaseBackup(
    val backupVersion: Int = 1,
    val appName: String = "دستیار پرستاری",
    val exportedAt: String,
    val timestampMillis: Long,
    val drugs: List<Drug>,
    val reports: List<ClinicalReport>
)

data class RestoreResult(
    val drugsCount: Int,
    val reportsCount: Int,
    val lockedReportsPreserved: Int
)

object BackupManager {

    fun generateBackupJson(drugs: List<Drug>, reports: List<ClinicalReport>): String {
        val now = System.currentTimeMillis()
        val sdf = SimpleDateFormat("yyyy/MM/dd HH:mm:ss", Locale.US)
        val exportedAtStr = sdf.format(Date(now))

        val rootObj = JSONObject()
        rootObj.put("backup_version", 1)
        rootObj.put("app_name", "دستیار پرستاری")
        rootObj.put("exported_at", exportedAtStr)
        rootObj.put("timestamp_millis", now)

        // Drugs JSON array (using DrugDataParser JSON format with all fields)
        val exportedObj = JSONObject(DrugDataParser.exportToJson(drugs))
        rootObj.put("drugs", exportedObj.optJSONArray("drugs") ?: JSONArray())

        // Reports JSON array
        val reportsArray = JSONArray()
        for (r in reports) {
            val rObj = JSONObject()
            rObj.put("id", r.id)
            rObj.put("template_type", r.templateType)
            rObj.put("patient_code", r.patientCode)
            rObj.put("nurse_name_and_role", r.nurseNameAndRole)
            rObj.put("formatted_content", r.formattedContent)
            rObj.put("timestamp_millis", r.timestampMillis)
            reportsArray.put(rObj)
        }
        rootObj.put("reports", reportsArray)

        return rootObj.toString(2)
    }

    fun parseBackupJson(jsonString: String): DatabaseBackup {
        val rootObj = JSONObject(jsonString)
        val version = rootObj.optInt("backup_version", 1)
        val appName = rootObj.optString("app_name", "دستیار پرستاری")
        val exportedAt = rootObj.optString("exported_at", "")
        val timestamp = rootObj.optLong("timestamp_millis", System.currentTimeMillis())

        val drugsList = if (rootObj.has("drugs")) {
            val drugsArray = rootObj.getJSONArray("drugs")
            DrugDataParser.parseJson(drugsArray.toString())
        } else {
            emptyList()
        }

        val reportsList = mutableListOf<ClinicalReport>()
        if (rootObj.has("reports")) {
            val reportsArray = rootObj.getJSONArray("reports")
            for (i in 0 until reportsArray.length()) {
                val rObj = reportsArray.getJSONObject(i)
                reportsList.add(
                    ClinicalReport(
                        id = rObj.optLong("id", 0L),
                        templateType = rObj.optString("template_type", rObj.optString("templateType", "SHIFT")),
                        patientCode = rObj.optString("patient_code", rObj.optString("patientCode", "")),
                        nurseNameAndRole = rObj.optString("nurse_name_and_role", rObj.optString("nurseNameAndRole", "")),
                        formattedContent = rObj.optString("formatted_content", rObj.optString("formattedContent", "")),
                        timestampMillis = rObj.optLong("timestamp_millis", rObj.optLong("timestampMillis", System.currentTimeMillis()))
                    )
                )
            }
        }

        return DatabaseBackup(
            backupVersion = version,
            appName = appName,
            exportedAt = exportedAt,
            timestampMillis = timestamp,
            drugs = drugsList,
            reports = reportsList
        )
    }

    fun shareBackup(context: Context, drugs: List<Drug>, reports: List<ClinicalReport>) {
        try {
            val jsonContent = generateBackupJson(drugs, reports)
            val sdf = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.US)
            val fileName = "backup_nursing_assistant_${sdf.format(Date())}.json"

            val backupDir = File(context.cacheDir, "backups")
            if (!backupDir.exists()) {
                backupDir.mkdirs()
            }
            val backupFile = File(backupDir, fileName)
            backupFile.writeText(jsonContent, Charsets.UTF_8)

            val fileUri: Uri = FileProvider.getUriForFile(
                context,
                "${context.packageName}.fileprovider",
                backupFile
            )

            val sendIntent = Intent(Intent.ACTION_SEND).apply {
                type = "application/json"
                putExtra(Intent.EXTRA_STREAM, fileUri)
                putExtra(Intent.EXTRA_SUBJECT, "نسخه پشتیبان دستیار پرستاری")
                putExtra(
                    Intent.EXTRA_TEXT,
                    "نسخه پشتیبان پایگاه داده دستیار بالینی و پرستاری شامل ${drugs.size} پروتکل دارویی و ${reports.size} گزارش بالینی."
                )
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            }

            val chooser = Intent.createChooser(sendIntent, "تهیه و ارسال نسخه پشتیبان")
            chooser.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            context.startActivity(chooser)
        } catch (e: Exception) {
            e.printStackTrace()
            // Fallback to text share if FileProvider fails
            val jsonContent = generateBackupJson(drugs, reports)
            val sendIntent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_SUBJECT, "نسخه پشتیبان دستیار پرستاری")
                putExtra(Intent.EXTRA_TEXT, jsonContent)
            }
            val chooser = Intent.createChooser(sendIntent, "تهیه نسخه پشتیبان (متنی)")
            chooser.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            context.startActivity(chooser)
        }
    }

    suspend fun restoreDatabase(
        backup: DatabaseBackup,
        currentReports: List<ClinicalReport>,
        drugDao: DrugDao,
        reportDao: ReportDao
    ): RestoreResult {
        // 1. Restore Drug Protocols
        var drugsCount = 0
        if (backup.drugs.isNotEmpty()) {
            for (drug in backup.drugs) {
                // Insert or update
                drugDao.insertDrug(drug.copy(id = 0)) // insert fresh or replace
                drugsCount++
            }
        }

        // 2. Restore Clinical Reports according to Critical Rules:
        // Rule: Any report that is locked (saved > 10 hours ago) must always be restored/merged as read-only
        // and exactly as backed up — never overwritten with a different version, and never becomes editable again.
        // Unlocked reports restore normally.
        var reportsCount = 0
        var lockedPreserved = 0

        for (incomingReport in backup.reports) {
            val existing = currentReports.find {
                (incomingReport.id != 0L && it.id == incomingReport.id) ||
                        (it.timestampMillis == incomingReport.timestampMillis && it.patientCode == incomingReport.patientCode)
            }

            if (existing != null) {
                if (existing.isLocked()) {
                    // Critical safety: Existing locked report is never overwritten with a different version!
                    lockedPreserved++
                    continue
                } else {
                    // Existing report is unlocked (< 10 hours old)
                    // If incoming report is locked (e.g. from an old backup with timestamp > 10 hours ago),
                    // preserve its exact original timestampMillis so it becomes locked/read-only permanently.
                    val updated = incomingReport.copy(id = existing.id)
                    reportDao.updateReport(updated)
                    reportsCount++
                    if (updated.isLocked()) {
                        lockedPreserved++
                    }
                }
            } else {
                // New report from backup: insert with its exact timestampMillis preserved.
                // If timestampMillis is > 10 hours old, incomingReport.isLocked() will be true,
                // making it immediately and permanently read-only / locked.
                reportDao.insertReport(incomingReport.copy(id = 0))
                reportsCount++
                if (incomingReport.isLocked()) {
                    lockedPreserved++
                }
            }
        }

        return RestoreResult(
            drugsCount = drugsCount,
            reportsCount = reportsCount,
            lockedReportsPreserved = lockedPreserved
        )
    }

    suspend fun restoreDatabaseFromJson(context: Context, jsonString: String): RestoreResult {
        val backup = parseBackupJson(jsonString)
        val db = com.example.data.local.AppDatabase.getDatabase(context)
        val currentReports = db.reportDao().getAllReportsList()
        return restoreDatabase(
            backup = backup,
            currentReports = currentReports,
            drugDao = db.drugDao(),
            reportDao = db.reportDao()
        )
    }
}
