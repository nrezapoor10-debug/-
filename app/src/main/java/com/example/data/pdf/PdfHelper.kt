package com.example.data.pdf

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Color
import android.graphics.Paint
import android.graphics.pdf.PdfDocument
import android.graphics.pdf.PdfRenderer
import android.net.Uri
import android.os.ParcelFileDescriptor
import android.util.Log
import com.example.data.model.ReferenceDocument
import java.io.File
import java.io.FileOutputStream
import java.io.InputStream
import java.util.zip.InflaterInputStream

object PdfHelper {

    private const val TAG = "PdfHelper"

    fun getDocsDir(context: Context): File {
        val dir = File(context.filesDir, "reference_docs")
        if (!dir.exists()) {
            dir.mkdirs()
        }
        return dir
    }

    fun savePdfFromUri(context: Context, uri: Uri, originalName: String): File? {
        return try {
            val docsDir = getDocsDir(context)
            val cleanName = originalName.replace("[^a-zA-Z0-9._-]".toRegex(), "_")
            val targetFile = File(docsDir, "doc_${System.currentTimeMillis()}_$cleanName")
            
            context.contentResolver.openInputStream(uri)?.use { inputStream ->
                FileOutputStream(targetFile).use { outputStream ->
                    inputStream.copyTo(outputStream)
                }
            }
            if (targetFile.exists() && targetFile.length() > 0) targetFile else null
        } catch (e: Exception) {
            Log.e(TAG, "Error saving PDF from URI", e)
            null
        }
    }

    fun createSampleReferencePdf(context: Context): ReferenceDocument? {
        return try {
            val docsDir = getDocsDir(context)
            val targetFile = File(docsDir, "sample_clinical_guidelines_icu.pdf")

            if (!targetFile.exists()) {
                val document = PdfDocument()
                val pageInfo = PdfDocument.PageInfo.Builder(595, 842, 1).create() // A4
                val page = document.startPage(pageInfo)
                val canvas = page.canvas

                val titlePaint = Paint().apply {
                    color = Color.rgb(30, 64, 175) // Primary Dark Blue
                    textSize = 18f
                    isFakeBoldText = true
                    textAlign = Paint.Align.CENTER
                }

                val headerPaint = Paint().apply {
                    color = Color.rgb(15, 118, 110)
                    textSize = 14f
                    isFakeBoldText = true
                }

                val bodyPaint = Paint().apply {
                    color = Color.rgb(30, 41, 59)
                    textSize = 11f
                }

                val boxPaint = Paint().apply {
                    color = Color.rgb(241, 245, 249)
                    style = Paint.Style.FILL
                }

                var y = 60f
                canvas.drawText("دستورالعمل بالینی دوزینگ داروها و استانداردهای تجویز مراقبت ویژه", 297f, y, titlePaint)

                y += 40f
                canvas.drawRect(30f, y, 565f, y + 120f, boxPaint)
                canvas.drawText("راهنمای سریع دوزینگ داروهای بخش ICU و اورژانس (نسخه ۱۴۰۵)", 45f, y + 25f, headerPaint)
                canvas.drawText("۱. سفتریاکسون (Ceftriaxone): ۵۰ میلی‌گرم به ازای هر کیلوگرم روزانه IV (حداکثر ۲ گرم)", 45f, y + 50f, bodyPaint)
                canvas.drawText("۲. دوپامین (Dopamine): ۵ میکروگرم/کیلوگرم/دقیقه به صورت انفوزیون مداوم (تنظیم بین ۲ تا ۲۰)", 45f, y + 70f, bodyPaint)
                canvas.drawText("۳. نوراپینفرین (Norepinephrine): ۰.۰۵ تا ۰.۵ میکروگرم/کیلوگرم/دقیقه در شوک سپتیک", 45f, y + 90f, bodyPaint)
                canvas.drawText("۴. استامینوفن ورودی (Paracetamol IV): ۱۰ core mg/kg یا ۱۰۰۰ میلی‌گرم هر ۶ ساعت", 45f, y + 110f, bodyPaint)

                y += 150f
                canvas.drawText("نکات ایمنی و بالینی هنگام محاسبه و تجویز:", 45f, y, headerPaint)
                y += 25f
                canvas.drawText("- همواره دوز محاسبه‌شده با حداکثر دوز ایمن (Max Safe Dose) تطبیق داده شود.", 45f, y, bodyPaint)
                y += 20f
                canvas.drawText("- در صورت تجاوز از دوز سقف، هشدار قرمز سیستم فعال گردیده و تأیید مجدد لازم است.", 45f, y, bodyPaint)
                y += 20f
                canvas.drawText("- سرعت تزریق قطره‌ای (gtt/min) باید متناسب با فاکتور ست سرم (۱۰، ۱۵، ۲۰ یا میکروست ۶۰) تنظیم شود.", 45f, y, bodyPaint)

                y += 40f
                canvas.drawText("این سند صرفاً جهت راهنمایی بالینی است و داده‌های آن خودکار وارد جدول پروتکل‌ها نمی‌شود.", 45f, y, bodyPaint)

                document.finishPage(page)

                FileOutputStream(targetFile).use { out ->
                    document.writeTo(out)
                }
                document.close()
            }

            val pageCount = getPageCount(targetFile)
            val extractedText = extractTextFromPdf(targetFile)

            ReferenceDocument(
                title = "دستورالعمل بالینی دوزینگ داروها و استانداردهای تجویز.pdf",
                filePath = targetFile.absolutePath,
                fileSizeBytes = targetFile.length(),
                uploadedAt = "1405/05/20",
                pageCount = pageCount,
                extractedText = extractedText
            )
        } catch (e: Exception) {
            Log.e(TAG, "Error creating sample PDF", e)
            null
        }
    }

    fun getPageCount(file: File): Int {
        if (!file.exists()) return 0
        return try {
            val pfd = ParcelFileDescriptor.open(file, ParcelFileDescriptor.MODE_READ_ONLY)
            val renderer = PdfRenderer(pfd)
            val count = renderer.pageCount
            renderer.close()
            pfd.close()
            count
        } catch (e: Exception) {
            Log.e(TAG, "Error getting PDF page count", e)
            1
        }
    }

    fun renderPageToBitmap(file: File, pageIndex: Int): Bitmap? {
        if (!file.exists()) return null
        return try {
            val pfd = ParcelFileDescriptor.open(file, ParcelFileDescriptor.MODE_READ_ONLY)
            val renderer = PdfRenderer(pfd)
            if (pageIndex < 0 || pageIndex >= renderer.pageCount) {
                renderer.close()
                pfd.close()
                return null
            }
            val page = renderer.openPage(pageIndex)
            val width = page.width * 2 // scale for crisp high DPI
            val height = page.height * 2
            val bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888)
            
            // Fill background white
            val canvas = android.graphics.Canvas(bitmap)
            canvas.drawColor(Color.WHITE)

            page.render(bitmap, null, null, PdfRenderer.Page.RENDER_MODE_FOR_DISPLAY)
            page.close()
            renderer.close()
            pfd.close()
            bitmap
        } catch (e: Exception) {
            Log.e(TAG, "Error rendering PDF page $pageIndex", e)
            null
        }
    }

    fun extractTextFromPdf(file: File): String {
        if (!file.exists()) return ""
        val sb = StringBuilder()
        try {
            val bytes = file.readBytes()
            val textBlocks = extractStringsFromPdfBytes(bytes)
            sb.append(textBlocks)
        } catch (e: Exception) {
            Log.e(TAG, "Error extracting text from PDF file", e)
        }
        val text = sb.toString().trim()
        return if (text.isNotBlank()) text else "محتوای متنی فایل PDF آماده مطالعه است."
    }

    private fun extractStringsFromPdfBytes(bytes: ByteArray): String {
        val result = StringBuilder()
        try {
            val rawContent = String(bytes, Charsets.ISO_8859_1)
            
            // Extract text from uncompressed or decompressed streams
            val streamRegex = Regex("""stream\r?\n(.*?)\r?\nendstream""", RegexOption.DOT_MATCHES_ALL)
            val streamMatches = streamRegex.findAll(rawContent)

            for (match in streamMatches) {
                val streamData = match.groupValues[1]
                val extractedFromStream = parsePdfTextOperators(streamData)
                if (extractedFromStream.isNotBlank()) {
                    result.append(extractedFromStream).append("\n")
                } else {
                    // Try Flate inflate if binary stream
                    try {
                        val startIndex = match.groups[1]?.range?.first ?: continue
                        val endIndex = match.groups[1]?.range?.last ?: continue
                        val subBytes = bytes.copyOfRange(startIndex, endIndex + 1)
                        val inflatedStream = InflaterInputStream(subBytes.inputStream())
                        val inflatedBytes = inflatedStream.readBytes()
                        val inflatedString = String(inflatedBytes, Charsets.UTF_8)
                        val text = parsePdfTextOperators(inflatedString)
                        if (text.isNotBlank()) {
                            result.append(text).append("\n")
                        }
                    } catch (_: Exception) {
                        // Flate decode fail fallback
                    }
                }
            }

            // Fallback scan for text in parentheses (text) or TJ blocks if stream extraction was empty
            if (result.isBlank()) {
                val tjRegex = Regex("""\(([^)]+)\)\s*(?:Tj|TJ|'|")""")
                tjRegex.findAll(rawContent).forEach { m ->
                    result.append(m.groupValues[1]).append(" ")
                }
            }
        } catch (e: Exception) {
            Log.e(TAG, "Error parsing PDF bytes", e)
        }
        return result.toString()
    }

    private fun parsePdfTextOperators(streamContent: String): String {
        val sb = StringBuilder()
        val btRegex = Regex("""BT(.*?)ET""", RegexOption.DOT_MATCHES_ALL)
        val btMatches = btRegex.findAll(streamContent)

        for (bt in btMatches) {
            val block = bt.groupValues[1]
            val stringRegex = Regex("""\(([^)]+)\)""")
            stringRegex.findAll(block).forEach { strMatch ->
                val str = strMatch.groupValues[1]
                if (str.isNotBlank()) {
                    sb.append(str).append(" ")
                }
            }
            sb.append("\n")
        }
        return sb.toString()
    }
}
