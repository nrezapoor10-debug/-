package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.data.model.ClinicalTimer
import kotlinx.coroutines.flow.Flow

@Dao
interface TimerDao {
    @Query("SELECT * FROM clinical_timers WHERE isCancelled = 0 AND (isCompleted = 0 OR isAlarming = 1) ORDER BY isAlarming DESC, endTimeMillis ASC")
    fun getActiveTimers(): Flow<List<ClinicalTimer>>

    @Query("SELECT * FROM clinical_timers WHERE id = :timerId LIMIT 1")
    suspend fun getTimerById(timerId: Long): ClinicalTimer?

    @Query("SELECT * FROM clinical_timers WHERE isAlarming = 1 AND isCancelled = 0")
    fun getAlarmingTimers(): Flow<List<ClinicalTimer>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTimer(timer: ClinicalTimer): Long

    @Update
    suspend fun updateTimer(timer: ClinicalTimer)

    @Query("UPDATE clinical_timers SET isCancelled = 1, isAlarming = 0 WHERE id = :timerId")
    suspend fun cancelTimer(timerId: Long)

    @Query("UPDATE clinical_timers SET isAlarming = :isAlarming WHERE id = :timerId")
    suspend fun setAlarming(timerId: Long, isAlarming: Boolean)

    @Query("UPDATE clinical_timers SET isAlarming = 0, isCompleted = 1 WHERE id = :timerId")
    suspend fun dismissAlarm(timerId: Long)

    @Query("UPDATE clinical_timers SET isCompleted = 1 WHERE id = :timerId")
    suspend fun markCompleted(timerId: Long)
}
