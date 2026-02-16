package com.hydrosmart.ai.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Cloud
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.QrCode
import androidx.compose.material.icons.filled.Science
import androidx.compose.material.icons.outlined.ElectricBolt
import androidx.compose.material.icons.outlined.Speed
import androidx.compose.material.icons.outlined.Thermostat
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip // <--- IMPORT YANG HILANG SEBELUMNYA
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.hydrosmart.ai.ui.HydroBackground
import com.hydrosmart.ai.ui.theme.*
import com.hydrosmart.ai.viewmodel.MainViewModel

@Composable
fun DashboardScreen(navController: NavController, viewModel: MainViewModel) {
    val reading by viewModel.currentReading.collectAsState()
    val deviceList by viewModel.devices.collectAsState()
    val weather by viewModel.weather.collectAsState()
    val currentDevice = deviceList.firstOrNull()

    HydroBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
        ) {
            // --- HEADER ---
            Row(
                modifier = Modifier.fillMaxWidth().padding(24.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("Monitoring System", style = MaterialTheme.typography.labelMedium, color = PureWhite)
                    Text("Dashboard Pusat", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold, color = DarkText)
                }
                Surface(
                    onClick = {}, shape = CircleShape, color = PureWhite, shadowElevation = 4.dp, modifier = Modifier.size(48.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) { Icon(Icons.Default.Notifications, null, tint = SoftBlue) }
                }
            }

            // SCROLLABLE CONTENT
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 24.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                // --- HERO CARD ---
                Card(
                    shape = RoundedCornerShape(32.dp),
                    elevation = CardDefaults.cardElevation(10.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.Transparent),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Box(
                        modifier = Modifier
                            .background(Brush.linearGradient(listOf(Color(0xFF2979FF), Color(0xFF0D47A1))))
                            .padding(24.dp)
                    ) {
                        Column {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Surface(shape = RoundedCornerShape(8.dp), color = PureWhite.copy(0.2f)) {
                                    Icon(Icons.Default.QrCode, null, tint = PureWhite, modifier = Modifier.padding(6.dp).size(16.dp))
                                }
                                Spacer(modifier = Modifier.width(8.dp))
                                Column {
                                    Text(currentDevice?.id ?: "NO-ID", color = PureWhite, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                                    Text(currentDevice?.name ?: "Unknown Area", color = PureWhite.copy(0.8f), fontSize = 12.sp)
                                }
                                Spacer(modifier = Modifier.weight(1f))
                                Surface(shape = RoundedCornerShape(50), color = if (reading.power > 0) SuccessGreen else DangerRed) {
                                    Text(if (reading.power > 0) "• NORMAL" else "• GANGGUAN", color = PureWhite, fontSize = 10.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp))
                                }
                            }
                            Spacer(modifier = Modifier.height(24.dp))
                            Text("Total Energy Output", color = PureWhite.copy(0.8f), fontSize = 12.sp)
                            Row(verticalAlignment = Alignment.Bottom) {
                                Text("${reading.power}", fontSize = 42.sp, fontWeight = FontWeight.Bold, color = PureWhite)
                                Text(" Watt", fontSize = 16.sp, fontWeight = FontWeight.SemiBold, color = PureWhite.copy(0.9f), modifier = Modifier.padding(bottom = 8.dp, start = 4.dp))
                            }
                            Spacer(modifier = Modifier.height(20.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth().background(Color.Black.copy(0.2f), RoundedCornerShape(16.dp)).padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(Icons.Default.Cloud, null, tint = PureWhite)
                                Spacer(modifier = Modifier.width(12.dp))
                                Column {
                                    Text(weather.condition, color = PureWhite, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                                    Text("Suhu: ${weather.temp}°C • Lembab: ${weather.humidity}%", color = PureWhite.copy(0.8f), fontSize = 12.sp)
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                // --- SENSOR REALTIME GRID ---
                Text("Sensor Realtime", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(16.dp))

                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    GlassCard("Tegangan", "${reading.voltage} V", Icons.Default.Bolt, SoftPurple, Modifier.weight(1f))
                    GlassCard("Arus", "${reading.current} A", Icons.Outlined.ElectricBolt, SoftBlue, Modifier.weight(1f))
                }
                Spacer(modifier = Modifier.height(16.dp))
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    GlassCard("Putaran", "${reading.rpm} RPM", Icons.Outlined.Speed, SuccessGreen, Modifier.weight(1f))
                    GlassCard("Suhu", "${reading.temperature}°C", Icons.Outlined.Thermostat, WarningOrange, Modifier.weight(1f))
                }

                Spacer(modifier = Modifier.height(24.dp))

                // --- NEW SECTION: ANALISIS & KONDISI ---
                Text("Analisis Sistem", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(16.dp))

                // 1. Kondisi Perangkat Card
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = PureWhite),
                    elevation = CardDefaults.cardElevation(2.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(shape = CircleShape, color = SoftBlue.copy(0.1f), modifier = Modifier.size(48.dp)) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(Icons.Default.Build, null, tint = SoftBlue, modifier = Modifier.size(24.dp))
                            }
                        }
                        Spacer(modifier = Modifier.width(16.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Kondisi Perangkat", fontSize = 12.sp, color = SoftGray, fontWeight = FontWeight.SemiBold)
                            Spacer(modifier = Modifier.height(4.dp))
                            // Progress Bar Visual
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                LinearProgressIndicator(
                                    // PERBAIKAN: Hapus kurung kurawal {} agar menjadi Float, bukan Function
                                    progress = reading.deviceHealth / 100f,
                                    modifier = Modifier.weight(1f).height(8.dp).clip(RoundedCornerShape(4.dp)),
                                    color = if(reading.deviceHealth > 80) SuccessGreen else WarningOrange,
                                    trackColor = SoftGray.copy(0.2f),
                                )
                                Spacer(modifier = Modifier.width(12.dp))
                                Text("${reading.deviceHealth}%", fontWeight = FontWeight.Bold, color = DarkText)
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // 2. Analisis Kandungan Air Card
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFE0F7FA).copy(alpha = 0.5f)),
                    elevation = CardDefaults.cardElevation(0.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF00ACC1).copy(0.2f))
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Icon(Icons.Default.Science, null, tint = Color(0xFF0097A7), modifier = Modifier.size(24.dp))
                        Spacer(modifier = Modifier.width(16.dp))
                        Column {
                            Text("Analisis Kandungan Air", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color(0xFF006064))
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = reading.waterAnalysis,
                                fontSize = 13.sp,
                                color = DarkText.copy(alpha = 0.8f),
                                lineHeight = 20.sp
                            )
                        }
                    }
                }

                // Spacer Bottom Nav
                Spacer(modifier = Modifier.height(100.dp))
            }
        }
    }
}

@Composable
fun GlassCard(title: String, value: String, icon: ImageVector, color: Color, modifier: Modifier) {
    Card(
        modifier = modifier.height(110.dp),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = PureWhite),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp).fillMaxSize(),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(icon, null, tint = color, modifier = Modifier.size(20.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text(title, fontSize = 12.sp, color = SoftGray)
            }
            Text(value, fontSize = 20.sp, fontWeight = FontWeight.Bold, color = DarkText)
        }
    }
}