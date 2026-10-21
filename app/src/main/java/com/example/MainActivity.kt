package com.example

import android.content.Context
import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import com.example.ui.MainTabScreen
import com.example.ui.medications.MedicationsViewModel
import com.example.ui.reports.ReportViewModel
import com.example.ui.theme.DoseCalculatorTheme
import com.example.ui.timers.TimerViewModel
import java.util.Locale

class MainActivity : ComponentActivity() {
    private val medicationsViewModel: MedicationsViewModel by viewModels()
    private val timerViewModel: TimerViewModel by viewModels()
    private val reportViewModel: ReportViewModel by viewModels()

    override fun attachBaseContext(newBase: Context) {
        val persianLocale = Locale("fa")
        Locale.setDefault(persianLocale)
        val config = Configuration(newBase.resources.configuration)
        config.setLocale(persianLocale)
        config.setLayoutDirection(persianLocale)
        val context = newBase.createConfigurationContext(config)
        super.attachBaseContext(context)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Force Persian locale for resources
        val persianLocale = Locale("fa")
        Locale.setDefault(persianLocale)
        val config = resources.configuration
        config.setLocale(persianLocale)
        config.setLayoutDirection(persianLocale)
        @Suppress("DEPRECATION")
        resources.updateConfiguration(config, resources.displayMetrics)

        enableEdgeToEdge()
        setContent {
            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                DoseCalculatorTheme {
                    MainTabScreen(
                        medicationsViewModel = medicationsViewModel,
                        timerViewModel = timerViewModel,
                        reportViewModel = reportViewModel
                    )
                }
            }
        }
    }
}
