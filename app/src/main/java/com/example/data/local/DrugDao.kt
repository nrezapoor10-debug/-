package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.data.model.Drug
import kotlinx.coroutines.flow.Flow

@Dao
interface DrugDao {
    @Query("SELECT * FROM drugs ORDER BY drugName ASC")
    fun getAllDrugs(): Flow<List<Drug>>

    @Query("SELECT * FROM drugs ORDER BY drugName ASC")
    suspend fun getAllDrugsList(): List<Drug>

    @Query("SELECT * FROM drugs WHERE id = :id")
    suspend fun getDrugById(id: Long): Drug?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDrug(drug: Drug): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(drugs: List<Drug>)

    @Update
    suspend fun updateDrug(drug: Drug)

    @Query("DELETE FROM drugs WHERE id = :id")
    suspend fun deleteDrugById(id: Long)

    @Query("DELETE FROM drugs")
    suspend fun deleteAll()
}
