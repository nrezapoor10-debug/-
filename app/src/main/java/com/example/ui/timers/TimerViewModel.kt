package com.example.ui.timers

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.AppDatabase
import com.example.data.model.ClinicalTimer
import com.example.data.model.TimerCategory
import com.example.data.repository.TimerRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class TimerViewModel(application: Application) : AndroidViewModel(application) {

    private val timerRepository: TimerRepository

    init {
        val timerDao = AppDatabase.getDatabase(application).timerDao()
        timerRepository = TimerRepository(application, timerDao)
    }

    val activeTimers: StateFlow<List<ClinicalTimer>> = timerRepository.activeTimers
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    private val _selectedCategory = MutableStateFlow(TimerCategory.MEDICATION)
    val selectedCategory: StateFlow<TimerCategory> = _selectedCategory.asStateFlow()

    private val _selectedHours = MutableStateFlow(0)
    val selectedHours: StateFlow<Int> = _selectedHours.asStateFlow()

    private val _selectedMinutes = MutableStateFlow(0)
    val selectedMinutes: StateFlow<Int> = _selectedMinutes.asStateFlow()

    private val _timerLabel = MutableStateFlow("")
    val timerLabel: StateFlow<String> = _timerLabel.asStateFlow()

    // Live clock ticker driving active countdown timers smoothly
    private val _nowMillis = MutableStateFlow(System.currentTimeMillis())
    val nowMillis: StateFlow<Long> = _nowMillis.asStateFlow()

    init {
        viewModelScope.launch {
            while (true) {
                _nowMillis.value = System.currentTimeMillis()
                delay(500)
            }
        }
    }

    fun selectCategory(category: TimerCategory) {
        _selectedCategory.value = category
    }

    fun setHours(hours: Int) {
        _selectedHours.value = hours.coerceIn(0, 12)
    }

    fun setMinutes(minutes: Int) {
        _selectedMinutes.value = minutes.coerceIn(0, 59)
    }

    fun setDuration(hours: Int, minutes: Int) {
        _selectedHours.value = hours.coerceIn(0, 12)
        _selectedMinutes.value = minutes.coerceIn(0, 59)
    }

    fun setQuickMinutes(minutes: Int) {
        val h = minutes / 60
        val m = minutes % 60
        _selectedHours.value = h.coerceIn(0, 12)
        _selectedMinutes.value = m.coerceIn(0, 59)
    }

    fun updateLabel(label: String) {
        _timerLabel.value = label
    }

    fun startTimer(): Boolean {
        val hours = _selectedHours.value
        val minutes = _selectedMinutes.value
        val totalMinutes = hours * 60 + minutes
        if (totalMinutes <= 0) return false

        val category = _selectedCategory.value
        val label = _timerLabel.value

        viewModelScope.launch {
            timerRepository.startTimer(category, totalMinutes, label)
        }

        // Reset label for next timer
        _timerLabel.value = ""
        return true
    }

    fun cancelTimer(timerId: Long) {
        viewModelScope.launch {
            timerRepository.cancelTimer(timerId)
        }
    }

    fun dismissAlarm(timerId: Long) {
        viewModelScope.launch {
            timerRepository.dismissAlarm(timerId)
        }
    }
}
