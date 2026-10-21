package com.example.data.repository

import com.example.data.local.ReportDao
import com.example.data.model.ClinicalReport
import kotlinx.coroutines.flow.Flow

class ReportRepository(private val reportDao: ReportDao) {
    val allReports: Flow<List<ClinicalReport>> = reportDao.getAllReports()

    suspend fun saveReport(report: ClinicalReport): Long {
        return if (report.id == 0L) {
            reportDao.insertReport(report)
        } else {
            reportDao.updateReport(report)
            report.id
        }
    }

    suspend fun deleteReport(report: ClinicalReport) {
        reportDao.deleteReport(report)
    }

    suspend fun deleteReportById(reportId: Long) {
        reportDao.deleteReportById(reportId)
    }
}
