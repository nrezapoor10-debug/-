package com.example.data.repository

import android.content.Context
import android.net.Uri
import android.provider.OpenableColumns
import com.example.data.local.ReferenceDocDao
import com.example.data.model.ReferenceDocument
import com.example.data.pdf.PdfHelper
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class ReferenceDocRepository(private val docDao: ReferenceDocDao) {

    val allDocs: Flow<List<ReferenceDocument>> = docDao.getAllDocs()

    suspend fun ensureInitialDocsSeeded(context: Context) {
        val currentDocs = docDao.getAllDocs().first()
        if (currentDocs.isEmpty()) {
            val sampleDoc = PdfHelper.createSampleReferencePdf(context)
            if (sampleDoc != null) {
                docDao.insertDoc(sampleDoc)
            }
        }
    }

    suspend fun addDocFromUri(context: Context, uri: Uri, customTitle: String? = null): ReferenceDocument? {
        var fileName = "دستورالعمل_مرجع.pdf"
        if (uri.scheme == "content") {
            val cursor = context.contentResolver.query(uri, null, null, null, null)
            cursor?.use { c ->
                if (c.moveToFirst()) {
                    val nameIndex = c.getColumnIndex(OpenableColumns.DISPLAY_NAME)
                    if (nameIndex != -1) fileName = c.getString(nameIndex)
                }
            }
        }

        val savedFile = PdfHelper.savePdfFromUri(context, uri, fileName) ?: return null
        val pageCount = PdfHelper.getPageCount(savedFile)
        val extractedText = PdfHelper.extractTextFromPdf(savedFile)
        val today = SimpleDateFormat("1405/MM/dd", Locale.getDefault()).format(Date())

        val doc = ReferenceDocument(
            title = customTitle ?: fileName,
            filePath = savedFile.absolutePath,
            fileSizeBytes = savedFile.length(),
            uploadedAt = today,
            pageCount = pageCount,
            extractedText = extractedText
        )

        val newId = docDao.insertDoc(doc)
        return doc.copy(id = newId)
    }

    suspend fun updateDocTitle(doc: ReferenceDocument, newTitle: String) {
        val updated = doc.copy(title = newTitle.trim())
        docDao.updateDoc(updated)
    }

    suspend fun deleteDoc(context: Context, doc: ReferenceDocument) {
        docDao.deleteDocById(doc.id)
        try {
            val file = File(doc.filePath)
            if (file.exists()) {
                file.delete()
            }
        } catch (_: Exception) {
            // Ignore file deletion error
        }
    }
}
