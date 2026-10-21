package com.example.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Medication
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.medications.MedicationsScreen
import com.example.ui.medications.MedicationsViewModel
import com.example.ui.reports.ReportViewModel
import com.example.ui.reports.ReportsScreen
import com.example.ui.timers.TimerViewModel
import com.example.ui.timers.TimersScreen

enum class AppTab(
    val titlePersian: String,
    val icon: ImageVector
) {
    MEDICATIONS("دارو", Icons.Default.Medication),
    TIMERS("تایمر", Icons.Default.Timer),
    REPORTS("گزارش", Icons.Default.Description)
}

@Composable
fun MainTabScreen(
    medicationsViewModel: MedicationsViewModel,
    timerViewModel: TimerViewModel,
    reportViewModel: ReportViewModel,
    modifier: Modifier = Modifier
) {
    // Medications tab opens at launch as before
    var selectedTab by remember { mutableStateOf(AppTab.MEDICATIONS) }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        bottomBar = {
            NavigationBar(
                containerColor = MaterialTheme.colorScheme.surface,
                tonalElevation = 8.dp
            ) {
                AppTab.entries.forEach { tab ->
                    val isSelected = selectedTab == tab
                    NavigationBarItem(
                        selected = isSelected,
                        onClick = { selectedTab = tab },
                        icon = {
                            Icon(
                                imageVector = tab.icon,
                                contentDescription = tab.titlePersian,
                                modifier = Modifier.size(24.dp)
                            )
                        },
                        label = {
                            Text(
                                text = tab.titlePersian,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                fontSize = 11.sp
                            )
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = MaterialTheme.colorScheme.primary,
                            selectedTextColor = MaterialTheme.colorScheme.primary,
                            indicatorColor = MaterialTheme.colorScheme.primaryContainer
                        )
                    )
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when (selectedTab) {
                AppTab.MEDICATIONS -> MedicationsScreen(viewModel = medicationsViewModel)
                AppTab.TIMERS -> TimersScreen(viewModel = timerViewModel)
                AppTab.REPORTS -> ReportsScreen(viewModel = reportViewModel)
            }
        }
    }
}
