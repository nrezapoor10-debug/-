package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.data.model.ReferenceDocument
import kotlinx.coroutines.flow.Flow

@Dao
interface ReferenceDocDao {
    @Query("SELECT * FROM reference_documents ORDER BY id DESC")
    fun getAllDocs(): Flow<List<ReferenceDocument>>

    @Query("SELECT * FROM reference_documents ORDER BY id DESC")
    suspend fun getAllDocsList(): List<ReferenceDocument>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDoc(doc: ReferenceDocument): Long

    @Update
    suspend fun updateDoc(doc: ReferenceDocument)

    @Query("DELETE FROM reference_documents WHERE id = :id")
    suspend fun deleteDocById(id: Long)

    @Query("SELECT * FROM reference_documents WHERE id = :id")
    suspend fun getDocById(id: Long): ReferenceDocument?
}
