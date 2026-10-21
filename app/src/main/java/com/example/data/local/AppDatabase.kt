package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.data.model.ClinicalReport
import com.example.data.model.ClinicalTimer
import com.example.data.model.Drug
import com.example.data.model.ReferenceDocument

@Database(
    entities = [Drug::class, ClinicalTimer::class, ClinicalReport::class, ReferenceDocument::class],
    version = 10,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun drugDao(): DrugDao
    abstract fun timerDao(): TimerDao
    abstract fun reportDao(): ReportDao
    abstract fun referenceDocDao(): ReferenceDocDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "med_dose_database"
                )
                .fallbackToDestructiveMigration()
                .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
