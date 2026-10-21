package com.example.data.repository

import com.example.data.local.DrugDao
import com.example.data.model.Drug
import com.example.data.parser.DrugDataParser
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first

class DrugRepository(private val drugDao: DrugDao) {

    val allDrugs: Flow<List<Drug>> = drugDao.getAllDrugs()

    suspend fun ensureInitialDataSeeded() {
        val currentList = drugDao.getAllDrugs().first()
        val defaults = DrugDataParser.getDefaultSeedDrugs()
        if (currentList.isEmpty()) {
            drugDao.insertAll(defaults)
        } else {
            val existingNames = currentList.map { it.drugName.trim().lowercase() }.toSet()
            val existingEn = currentList.mapNotNull { it.genericNameEn?.trim()?.lowercase() }.filter { it.isNotBlank() }.toSet()
            val missing = defaults.filter {
                val faMatch = it.drugName.trim().lowercase() in existingNames
                val enMatch = !it.genericNameEn.isNullOrBlank() && it.genericNameEn.trim().lowercase() in existingEn
                !faMatch && !enMatch
            }
            if (missing.isNotEmpty()) {
                drugDao.insertAll(missing)
            }
        }
    }

    suspend fun insertDrug(drug: Drug): Long {
        return drugDao.insertDrug(drug)
    }

    suspend fun updateDrug(drug: Drug) {
        drugDao.updateDrug(drug)
    }

    suspend fun deleteDrug(id: Long) {
        drugDao.deleteDrugById(id)
    }

    suspend fun importDrugs(drugs: List<Drug>, replaceExisting: Boolean) {
        if (replaceExisting) {
            drugDao.deleteAll()
        }
        drugDao.insertAll(drugs)
    }

    suspend fun resetToDefaults() {
        drugDao.deleteAll()
        val defaults = DrugDataParser.getDefaultSeedDrugs()
        drugDao.insertAll(defaults)
    }
}
