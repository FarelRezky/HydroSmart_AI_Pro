package com.hydrosmart.ai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge // Pastikan ini di-import
import androidx.core.view.WindowCompat
import com.hydrosmart.ai.ui.theme.HydroSmartAITheme
import com.hydrosmart.ai.viewmodel.MainViewModel
import androidx.lifecycle.viewmodel.compose.viewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // 1. AKTIFKAN FULL SCREEN (Edge-to-Edge)
        enableEdgeToEdge()
        
        // Mencegah konten bergeser otomatis saat keyboard muncul (opsional, agar UI stabil)
        WindowCompat.setDecorFitsSystemWindows(window, false)

        setContent {
            HydroSmartAITheme {
                val viewModel: MainViewModel = viewModel()
                // Panggil navigasi
                AppNavigation(viewModel)
            }
        }
    }
}