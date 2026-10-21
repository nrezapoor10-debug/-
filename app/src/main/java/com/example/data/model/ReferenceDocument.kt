package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "reference_documents")
data class ReferenceDocument(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val title: String,
    val filePath: String,
    val fileSizeBytes: Long,
    val uploadedAt: String,
    val pageCount: Int = 1,
    val extractedText: String = ""
)
