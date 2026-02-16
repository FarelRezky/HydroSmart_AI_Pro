package com.hydrosmart.ai.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.ArrowForwardIos
import androidx.compose.material.icons.filled.Cloud
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.Help
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Key
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Save
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.hydrosmart.ai.ui.HydroBackground
import com.hydrosmart.ai.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen() {
    // State Variables
    var brokerUrl by remember { mutableStateOf("tcp://broker.hivemq.com:1883") }
    var apiKey by remember { mutableStateOf("") }
    var isApiKeyVisible by remember { mutableStateOf(false) }
    var refreshRate by remember { mutableStateOf("5 Detik") }
    var isDarkTheme by remember { mutableStateOf(false) }
    var notificationEnabled by remember { mutableStateOf(true) }

    HydroBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
        ) {
            // --- HEADER ---
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp)
            ) {
                Text(
                    text = "Pengaturan",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    color = DarkText // Sudah Hitam
                )
                Text(
                    text = "Kelola akun & preferensi sistem",
                    style = MaterialTheme.typography.bodyMedium,
                    color = PureWhite // DIUBAH: Dari Putih ke Abu-abu Gelap agar terbaca
                )
            }

            // --- SCROLLABLE CONTENT ---
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 24.dp)
            ) {
                // 1. PROFIL PENGGUNA
                ProfileCardSection()

                Spacer(modifier = Modifier.height(24.dp))

                // 2. KONEKTIVITAS & AI
                SectionHeader("Sistem & AI") // Header ini akan berwarna hitam sekarang
                SettingsInputCard(
                    label = "MQTT Broker URL",
                    value = brokerUrl,
                    onValueChange = { brokerUrl = it },
                    icon = Icons.Default.Cloud,
                    iconColor = SoftBlue // DIUBAH: Memperbaiki error blackholeSink()
                )
                Spacer(modifier = Modifier.height(12.dp))
                SettingsInputCard(
                    label = "Gemini API Key",
                    value = apiKey,
                    onValueChange = { apiKey = it },
                    icon = Icons.Default.Key,
                    iconColor = SoftPurple,
                    isPassword = true,
                    isVisible = isApiKeyVisible,
                    onToggleVisibility = { isApiKeyVisible = !isApiKeyVisible }
                )

                Spacer(modifier = Modifier.height(24.dp))

                // 3. PERANGKAT & MONITORING
                SectionHeader("Perangkat & Monitoring") // Header ini akan berwarna hitam sekarang
                SettingsToggleCard(
                    label = "Notifikasi Bahaya",
                    subLabel = "Peringatan tegangan/suhu tinggi",
                    icon = Icons.Default.NotificationsActive,
                    iconColor = Color(0xFFE91E63),
                    checked = notificationEnabled,
                    onCheckedChange = { notificationEnabled = it }
                )
                Spacer(modifier = Modifier.height(12.dp))
                SettingsDetailCard(
                    label = "Interval Update Sensor",
                    value = refreshRate,
                    icon = Icons.Default.Speed,
                    iconColor = Color(0xFF009688),
                    onClick = { /* Buka Dialog Pilihan */ }
                )

                Spacer(modifier = Modifier.height(24.dp))

                // 4. TAMPILAN
                SectionHeader("Tampilan") // Header ini akan berwarna hitam sekarang
                SettingsToggleCard(
                    label = "Mode Gelap",
                    subLabel = "Tema gelap hemat baterai",
                    icon = Icons.Default.DarkMode,
                    iconColor = DarkText,
                    checked = isDarkTheme,
                    onCheckedChange = { isDarkTheme = it }
                )

                Spacer(modifier = Modifier.height(24.dp))

                // 5. LAINNYA
                SectionHeader("Lainnya") // Header ini akan berwarna hitam sekarang
                SettingsDetailCard(
                    label = "Panduan Penggunaan",
                    value = "Buka",
                    icon = Icons.Default.Help,
                    iconColor = SoftBlue,
                    onClick = { }
                )
                Spacer(modifier = Modifier.height(12.dp))
                SettingsDetailCard(
                    label = "Versi Aplikasi",
                    value = "1.0.0 (Beta)",
                    icon = Icons.Default.Info,
                    iconColor = SoftGray,
                    onClick = { }
                )
                Spacer(modifier = Modifier.height(12.dp))
                Button(
                    onClick = { /* Logout Logic */ },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFEBEE)),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth().height(56.dp),
                    elevation = ButtonDefaults.buttonElevation(0.dp)
                ) {
                    Icon(Icons.AutoMirrored.Filled.Logout, null, tint = Color(0xFFD32F2F))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Keluar Akun", color = Color(0xFFD32F2F), fontWeight = FontWeight.Bold)
                }

                Spacer(modifier = Modifier.height(32.dp))

                // TOMBOL SIMPAN (Floating di Bawah)
                Button(
                    onClick = { /* Simpan Data */ },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp)
                        .shadow(8.dp, RoundedCornerShape(16.dp)),
                    colors = ButtonDefaults.buttonColors(containerColor = SoftBlue),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Icon(Icons.Default.Save, null, tint = PureWhite)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Simpan Semua Pengaturan", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                }

                // Spacer Extra untuk Bottom Nav
                Spacer(modifier = Modifier.height(120.dp))
            }
        }
    }
}

// --- KOMPONEN-KOMPONEN UI ---

@Composable
fun ProfileCardSection() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = SoftBlue),
        elevation = CardDefaults.cardElevation(8.dp)
    ) {
        Row(
            modifier = Modifier.padding(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                shape = CircleShape,
                color = PureWhite.copy(alpha = 0.2f),
                modifier = Modifier.size(60.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(Icons.Default.Person, null, tint = PureWhite, modifier = Modifier.size(36.dp))
                }
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text("Smydra Admin", fontWeight = FontWeight.Bold, fontSize = 20.sp, color = PureWhite)
                Text("admin@smydrasmart.id", fontSize = 12.sp, color = PureWhite.copy(alpha = 0.8f))
                Spacer(modifier = Modifier.height(6.dp))
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = PureWhite.copy(alpha = 0.2f)
                ) {
                    Text(
                        text = "PREMIUM ACCESS",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = PureWhite,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun SectionHeader(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.labelLarge,
        fontWeight = FontWeight.Bold,
        // --- DIUBAH DI SINI ---
        color = DarkText, // Mengubah warna teks section menjadi Hitam/Gelap
        // ---------------------
        modifier = Modifier.padding(bottom = 12.dp, start = 4.dp, top = 8.dp)
    )
}

@Composable
fun SettingsInputCard(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    icon: ImageVector,
    iconColor: Color,
    isPassword: Boolean = false,
    isVisible: Boolean = true,
    onToggleVisibility: () -> Unit = {}
) {
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = PureWhite.copy(alpha = 0.95f)),
        elevation = CardDefaults.cardElevation(2.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(shape = RoundedCornerShape(12.dp), color = iconColor.copy(alpha = 0.1f), modifier = Modifier.size(48.dp)) {
                Box(contentAlignment = Alignment.Center) { Icon(icon, null, tint = iconColor, modifier = Modifier.size(24.dp)) }
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(label, fontSize = 12.sp, color = SoftGray, fontWeight = FontWeight.SemiBold)
                TextField(
                    value = value, onValueChange = onValueChange,
                    visualTransformation = if (isPassword && !isVisible) PasswordVisualTransformation() else VisualTransformation.None,
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color.Transparent, unfocusedContainerColor = Color.Transparent,
                        focusedIndicatorColor = Color.Transparent, unfocusedIndicatorColor = Color.Transparent,
                        cursorColor = iconColor
                    ),
                    textStyle = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold, color = DarkText),
                    modifier = Modifier.height(50.dp).fillMaxWidth().offset(x = (-12).dp)
                )
            }
            if (isPassword) {
                IconButton(onClick = onToggleVisibility) {
                    Icon(Icons.Default.ArrowForwardIos, null, tint = SoftGray, modifier = Modifier.size(16.dp))
                }
            }
        }
    }
}

@Composable
fun SettingsToggleCard(
    label: String,
    subLabel: String,
    icon: ImageVector,
    iconColor: Color,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = PureWhite.copy(alpha = 0.95f)),
        elevation = CardDefaults.cardElevation(2.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(shape = RoundedCornerShape(12.dp), color = iconColor.copy(alpha = 0.1f), modifier = Modifier.size(48.dp)) {
                Box(contentAlignment = Alignment.Center) { Icon(icon, null, tint = iconColor, modifier = Modifier.size(24.dp)) }
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(label, fontSize = 16.sp, fontWeight = FontWeight.Bold, color = DarkText)
                Text(subLabel, fontSize = 12.sp, color = SoftGray)
            }
            Switch(checked = checked, onCheckedChange = onCheckedChange, colors = SwitchDefaults.colors(checkedThumbColor = PureWhite, checkedTrackColor = SoftBlue))
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsDetailCard(
    label: String,
    value: String,
    icon: ImageVector,
    iconColor: Color,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = PureWhite.copy(alpha = 0.95f)),
        elevation = CardDefaults.cardElevation(2.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(shape = RoundedCornerShape(12.dp), color = iconColor.copy(alpha = 0.1f), modifier = Modifier.size(48.dp)) {
                Box(contentAlignment = Alignment.Center) { Icon(icon, null, tint = iconColor, modifier = Modifier.size(24.dp)) }
            }
            Spacer(modifier = Modifier.width(16.dp))
            Text(label, fontSize = 16.sp, fontWeight = FontWeight.Bold, color = DarkText, modifier = Modifier.weight(1f))
            Text(value, fontSize = 14.sp, color = SoftGray, fontWeight = FontWeight.Medium)
            Spacer(modifier = Modifier.width(8.dp))
            Icon(Icons.Default.ArrowForwardIos, null, tint = SoftGray.copy(0.5f), modifier = Modifier.size(14.dp))
        }
    }
}