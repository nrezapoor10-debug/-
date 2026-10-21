package com.example.data.model

import androidx.compose.ui.graphics.Color
import androidx.room.Entity
import androidx.room.PrimaryKey

enum class TimerCategory(
    val key: String,
    val persianName: String,
    val colorHex: Long
) {
    MEDICATION("MEDICATION", "دارو", 0xFF1976D2),      // Blue
    VITAL_SIGNS("VITAL_SIGNS", "علائم حیاتی", 0xFF2E7D32),  // Green
    LAB_TEST("LAB_TEST", "آزمایشگاه", 0xFFE65100);        // Orange

    val color: Color
        get() = Color(colorHex)

    companion object {
        fun fromKey(key: String): TimerCategory {
            return entries.firstOrNull { it.key.equals(key, ignoreCase = true) } ?: MEDICATION
        }
    }
}

@Entity(tableName = "clinical_timers")
data class ClinicalTimer(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val category: String, // "MEDICATION", "VITAL_SIGNS", "LAB_TEST"
    val label: String,    // e.g., "تخت ۳ - فوروزماید"
    val durationMinutes: Int,
    val startTimeMillis: Long,
    val endTimeMillis: Long,
    val isCompleted: Boolean = false,
    val isCancelled: Boolean = false,
    val isAlarming: Boolean = false
) {
    fun getCategoryEnum(): TimerCategory = TimerCategory.fromKey(category)
}
