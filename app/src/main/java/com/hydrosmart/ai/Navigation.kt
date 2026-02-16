package com.hydrosmart.ai

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.*
import com.hydrosmart.ai.ui.screens.*
import com.hydrosmart.ai.ui.theme.*
import com.hydrosmart.ai.viewmodel.MainViewModel

@Composable
fun AppNavigation(viewModel: MainViewModel) {
    val navController = rememberNavController()

    // GUNAKAN BOX, BUKAN SCAFFOLD AGAR FULL SCREEN
    Box(modifier = Modifier.fillMaxSize()) {
        
        // 1. LAYER KONTEN (Di Belakang)
        NavHost(
            navController = navController, 
            startDestination = "dashboard", 
            modifier = Modifier.fillMaxSize()
        ) {
            composable("dashboard") { DashboardScreen(navController, viewModel) }
            // Hapus padding bottom di MapScreen agar map full sampai bawah
            composable("map") { MapScreen() }
            composable("ai_chat") { AiChatScreen(viewModel) }
            composable("education") { EducationScreen() }
            composable("settings") { SettingsScreen() }
            composable("device_detail/{id}") { backStackEntry ->
                val id = backStackEntry.arguments?.getString("id") ?: "Unknown"
                DeviceDetailScreen(navController, id)
            }
        }

        // 2. LAYER BOTTOM BAR (Melayang di Depan)
        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .navigationBarsPadding() // Agar tidak tertutup gesture bar HP
        ) {
            HydroBottomBar(navController)
        }
    }
}

@Composable
fun HydroBottomBar(navController: NavHostController) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    // Container agar Bottom Bar melayang & punya bayangan (Sesuai Screenshot)
    Surface(
        modifier = Modifier
            .padding(20.dp) // Jarak dari pinggir & bawah layar
            .shadow(16.dp, RoundedCornerShape(32.dp)), // Bayangan halus
        color = Color.White,
        shape = RoundedCornerShape(32.dp)
    ) {
        NavigationBar(
            containerColor = Color.White,
            tonalElevation = 0.dp,
            modifier = Modifier.height(70.dp) // Tinggi bar
        ) {
            val items = listOf(
                NavigationItem("dashboard", Icons.Default.Home),
                NavigationItem("map", Icons.Default.Map),
                NavigationItem("ai_chat", Icons.Default.SmartToy),
                NavigationItem("settings", Icons.Default.Settings)
            )

            items.forEach { item ->
                val isSelected = currentRoute == item.route
                
                NavigationBarItem(
                    selected = isSelected,
                    onClick = {
                        if (currentRoute != item.route) {
                            navController.navigate(item.route) {
                                popUpTo(navController.graph.startDestinationId) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    },
                    icon = {
                        // Icon tetap terlihat jelas
                        Icon(
                            imageVector = item.icon,
                            contentDescription = item.route,
                            modifier = Modifier.size(26.dp)
                        )
                    },
                    // --- INI BAGIAN PENTINGNYA (PERBAIKAN WARNA) ---
                    colors = NavigationBarItemDefaults.colors(
                        // Warna Background (Pil) saat aktif: Biru
                        indicatorColor = SoftBlue, 
                        
                        // Warna Icon saat aktif: WAJIB PUTIH biar kontras
                        selectedIconColor = Color.White, 
                        
                        // Warna Icon saat tidak aktif: Abu-abu
                        unselectedIconColor = Color.Gray.copy(alpha = 0.6f),
                        
                        // Hilangkan warna background saat ditekan (splash) biar bersih
                        disabledIconColor = Color.Gray,
                        disabledTextColor = Color.Gray
                    ),
                    alwaysShowLabel = false // Sembunyikan teks label biar mirip screenshot
                )
            }
        }
    }
}

// Data Class sederhana buat list item
data class NavigationItem(val route: String, val icon: ImageVector)
