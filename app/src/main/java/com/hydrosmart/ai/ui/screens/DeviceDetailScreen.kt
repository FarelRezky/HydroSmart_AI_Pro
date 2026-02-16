package com.hydrosmart.ai.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape // <--- INI IMPORT YANG HILANG TADI
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.outlined.ElectricBolt
import androidx.compose.material.icons.outlined.Speed
import androidx.compose.material.icons.outlined.Thermostat
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.hydrosmart.ai.ui.MainBackground
import com.hydrosmart.ai.ui.MetricItem
import com.hydrosmart.ai.ui.WhitePanelCard
import com.hydrosmart.ai.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DeviceDetailScreen(navController: NavController, deviceId: String) {
    // Menggunakan MainBackground agar tema konsisten (Gradasi Ungu-Biru)
    MainBackground {
        Scaffold(
            containerColor = Color.Transparent, // Transparan agar background terlihat
            topBar = {
                TopAppBar(
                    title = { Text(deviceId, color = PureWhite, fontWeight = FontWeight.Bold) },
                    navigationIcon = {
                        IconButton(onClick = { navController.popBackStack() }) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = PureWhite)
                        }
                    },
                    actions = {
                        IconButton(onClick = { /* Refresh Action */ }) {
                            Icon(Icons.Default.Refresh, contentDescription = "Refresh", tint = PureWhite)
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
                )
            }
        ) { padding ->
            Column(
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize()
            ) {
                // 1. Chart Section (Grafik di atas background gradasi)
                Column(modifier = Modifier.padding(24.dp)) {
                    Text("Efficiency Trend", color = PureWhite.copy(alpha = 0.8f), style = MaterialTheme.typography.labelMedium)
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(180.dp)
                            .background(Color.White.copy(alpha = 0.1f), RoundedCornerShape(24.dp))
                            .padding(16.dp)
                    ) {
                        SoftLineChart()
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                // 2. Detail Section (Panel Putih Melengkung di Bawah)
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    shape = RoundedCornerShape(topStart = 40.dp, topEnd = 40.dp), // Lengkungan Halus
                    color = SoftSurface
                ) {
                    Column(
                        modifier = Modifier
                            .padding(24.dp)
                            .verticalScroll(rememberScrollState())
                    ) {
                        // Indikator garis kecil
                        Box(
                            modifier = Modifier
                                .width(40.dp)
                                .height(4.dp)
                                .background(SoftGray.copy(alpha = 0.3f), RoundedCornerShape(2.dp))
                                .align(Alignment.CenterHorizontally)
                        )
                        Spacer(modifier = Modifier.height(24.dp))
                        
                        Text("Realtime Parameters", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = DarkText)
                        Spacer(modifier = Modifier.height(16.dp))

                        // List Sensor (Menggunakan WhitePanelCard agar rapi)
                        WhitePanelCard {
                            MetricItem(Icons.Filled.Bolt, "Voltage Stability", "12.5", "V", SoftPurple)
                        }
                        Spacer(modifier = Modifier.height(12.dp))
                        
                        WhitePanelCard {
                            MetricItem(Icons.Outlined.ElectricBolt, "Current Flow", "2.1", "A", SoftBlue)
                        }
                        Spacer(modifier = Modifier.height(12.dp))
                        
                        WhitePanelCard {
                            MetricItem(Icons.Outlined.Speed, "Turbine Speed", "1240", "RPM", SuccessGreen)
                        }
                        Spacer(modifier = Modifier.height(12.dp))
                        
                        WhitePanelCard {
                            MetricItem(Icons.Outlined.Thermostat, "System Temperature", "32.0", "°C", WarningOrange)
                        }

                        Spacer(modifier = Modifier.height(24.dp))

                        // Tombol AI Analysis (Warna Soft)
                        Button(
                            onClick = { /* Trigger AI */ },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(56.dp),
                            shape = RoundedCornerShape(16.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = SoftPurple)
                        ) {
                            Text("Run AI Health Check", color = Color.White, fontWeight = FontWeight.Bold)
                        }
                        
                        // Jarak aman agar tidak tertutup navigasi bawah (jika ada)
                        Spacer(modifier = Modifier.height(40.dp))
                    }
                }
            }
        }
    }
}

// Grafik Garis Putih Lembut (Soft Style)
@Composable
fun SoftLineChart() {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val path = Path()
        val width = size.width
        val height = size.height
        
        // Data Dummy
        val points = listOf(0.3f, 0.5f, 0.4f, 0.8f, 0.6f, 0.9f, 0.7f)
        val stepX = width / (points.size - 1)
        
        points.forEachIndexed { index, value ->
            val x = index * stepX
            val y = height - (value * height) // Balik koordinat Y
            if (index == 0) path.moveTo(x, y) else path.lineTo(x, y)
        }
        
        // Gambar Garis Putih Tebal
        drawPath(
            path = path,
            color = Color.White,
            style = Stroke(width = 3.dp.toPx())
        )
        
        // Gambar Titik-titik (Dots)
        points.forEachIndexed { index, value ->
            val x = index * stepX
            val y = height - (value * height)
            drawCircle(
                color = Color.White,
                radius = 4.dp.toPx(),
                center = androidx.compose.ui.geometry.Offset(x, y)
            )
        }
    }
}