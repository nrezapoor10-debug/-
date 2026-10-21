package com.example.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.data.model.ClinicalReport
import kotlinx.coroutines.flow.Flow

@Dao
interface ReportDao {
    @Query("SELECT * FROM clinical_reports ORDER BY timestampMillis DESC")
    fun getAllReports(): Flow<List<ClinicalReport>>

    @Query("SELECT * FROM clinical_reports ORDER BY timestampMillis DESC")
    suspend fun getAllReportsList(): List<ClinicalReport>

    @Query("SELECT * FROM clinical_reports WHERE id = :reportId LIMIT 1")
    suspend fun getReportById(reportId: Long): ClinicalReport?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertReport(report: ClinicalReport): Long

    @Update
    suspend fun updateReport(report: ClinicalReport)

    @Delete
    suspend fun deleteReport(report: ClinicalReport)

    @Query("DELETE FROM clinical_reports WHERE id = :reportId")
    suspend fun deleteReportById(reportId: Long)
}
