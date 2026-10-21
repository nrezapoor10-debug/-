package com.example

import android.app.Application
import androidx.test.core.app.ApplicationProvider
import com.example.data.local.AppDatabase
import com.example.data.model.ClinicalTimer
import com.example.data.model.TimerCategory
import com.example.ui.timers.TimerViewModel
import com.example.ui.timers.formatTotalDurationPersian
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class TimerFeatureTest {

    @Test
    fun testFormatTotalDurationPersian() {
        assertEquals("۴۵ دقیقه", formatTotalDurationPersian(45))
        assertEquals("۱ ساعت", formatTotalDurationPersian(60))
        assertEquals("۱ ساعت و ۳۰ دقیقه", formatTotalDurationPersian(90))
        assertEquals("۲ ساعت", formatTotalDurationPersian(120))
        assertEquals("۳ ساعت و ۱۵ دقیقه", formatTotalDurationPersian(195))
    }

    @Test
    fun testViewModelStateBinding() = runTest {
        val app = ApplicationProvider.getApplicationContext<Application>()
        val vm = TimerViewModel(app)

        // Initial default is 0 hours and 0 minutes
        assertEquals(0, vm.selectedHours.value)
        assertEquals(0, vm.selectedMinutes.value)

        // Set to 2 hours and 30 minutes
        vm.setHours(2)
        vm.setMinutes(30)
        assertEquals(2, vm.selectedHours.value)
        assertEquals(30, vm.selectedMinutes.value)

        // Quick presets
        vm.setQuickMinutes(45)
        assertEquals(0, vm.selectedHours.value)
        assertEquals(45, vm.selectedMinutes.value)

        vm.setQuickMinutes(120)
        assertEquals(2, vm.selectedHours.value)
        assertEquals(0, vm.selectedMinutes.value)

        // Category change
        vm.selectCategory(TimerCategory.VITAL_SIGNS)
        assertEquals(TimerCategory.VITAL_SIGNS, vm.selectedCategory.value)

        // Label update
        vm.updateLabel("تخت شماره ۵")
        assertEquals("تخت شماره ۵", vm.timerLabel.value)
    }

    @Test
    fun testAlarmPersistenceInDatabase() = runTest {
        val context = ApplicationProvider.getApplicationContext<Application>()
        val db = AppDatabase.getDatabase(context)
        val dao = db.timerDao()

        val timer = ClinicalTimer(
            category = TimerCategory.MEDICATION.key,
            label = "تخت ۴ - ونکومایسین",
            durationMinutes = 45,
            startTimeMillis = System.currentTimeMillis(),
            endTimeMillis = System.currentTimeMillis() + 45 * 60 * 1000L,
            isCompleted = false,
            isCancelled = false,
            isAlarming = false
        )

        val id = dao.insertTimer(timer)
        assertTrue(id > 0)

        // Alarm fires
        dao.setAlarming(id, true)
        val alarmingTimer = dao.getTimerById(id)
        assertNotNull(alarmingTimer)
        assertTrue(alarmingTimer!!.isAlarming)
        assertFalse(alarmingTimer.isCompleted)

        // Active timers includes alarming timer
        val active = dao.getActiveTimers().first()
        assertTrue(active.any { it.id == id && it.isAlarming })

        // Dismiss alarm
        dao.dismissAlarm(id)
        val dismissedTimer = dao.getTimerById(id)
        assertNotNull(dismissedTimer)
        assertFalse(dismissedTimer!!.isAlarming)
        assertTrue(dismissedTimer.isCompleted)
    }

    @Test
    fun testStartTimerValidationAndExecution() = runTest {
        val app = ApplicationProvider.getApplicationContext<Application>()
        val vm = TimerViewModel(app)

        // With 0 duration, startTimer should fail
        assertFalse(vm.startTimer())

        // Set duration via quick preset
        vm.setQuickMinutes(30)
        vm.updateLabel("سرم شستشو")
        vm.selectCategory(TimerCategory.LAB_TEST)

        // Starting timer should succeed and reset label
        assertTrue(vm.startTimer())
        assertEquals("", vm.timerLabel.value)
    }
}
