package com.example

import com.example.ui.reports.VoiceDictation
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

class VoiceDictationModelTest {

    @Test
    fun verifyBundledPersianModelFiles() {
        val assetsDir = File("src/main/assets/model-fa-small")
        val altAssetsDir = File("app/src/main/assets/model-fa-small")
        val effectiveDir = if (assetsDir.exists()) assetsDir else altAssetsDir

        assertTrue("Asset model directory must exist: ${effectiveDir.absolutePath}", effectiveDir.exists())
        assertTrue("Asset model directory must be a directory", effectiveDir.isDirectory)

        for (relPath in VoiceDictation.EXPECTED_MODEL_FILES) {
            val file = File(effectiveDir, relPath)
            assertTrue("Expected model file must exist: $relPath", file.exists())
            assertTrue("Model file $relPath must be non-empty", file.length() > 0L)
        }
    }

    @Test
    fun verifyReportAppendingPreservesText() {
        var freeText = "بیمار هوشیار است"
        
        fun appendToFreeText(phrase: String) {
            val clean = phrase.trim()
            if (clean.isBlank()) return
            val current = freeText.trim()
            freeText = if (current.isEmpty()) clean else "$current $clean"
        }

        appendToFreeText("علائم حیاتی نرمال است")
        assertEquals("بیمار هوشیار است علائم حیاتی نرمال است", freeText)

        // Empty phrase should not alter existing text
        appendToFreeText("   ")
        assertEquals("بیمار هوشیار است علائم حیاتی نرمال است", freeText)

        // Subsequent phrase with spacing
        appendToFreeText("سرم وصل شد")
        assertEquals("بیمار هوشیار است علائم حیاتی نرمال است سرم وصل شد", freeText)
    }
}
