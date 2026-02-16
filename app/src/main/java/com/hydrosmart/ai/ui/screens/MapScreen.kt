package com.hydrosmart.ai.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Directions
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.MyLocation
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource // Import wajib untuk gambar lokal
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.rememberAsyncImagePainter
import com.hydrosmart.ai.R // Import wajib untuk membaca R.drawable
import com.hydrosmart.ai.ui.theme.SoftBlue

// Data Dummy
data class LocationItem(
    val id: Int,
    val name: String,
    val type: String,
    val rating: Double,
    val imageUrl: String
)

val sampleLocations = listOf(
    LocationItem(1, "Pos Pantau Cibinong", "Monitoring Station", 4.8, "https://upload.wikimedia.org/wikipedia/commons/thumb/1/1e/Saguling_Dam.jpg/640px-Saguling_Dam.jpg"),
    LocationItem(2, "Pintu Air Cikeas", "Water Gate", 4.5, "https://via.placeholder.com/150"),
    LocationItem(3, "Waduk Setu Cikaret", "Reservoir", 4.2, "https://via.placeholder.com/150")
)

@Composable
fun MapScreen() {
    var selectedLocation by remember { mutableStateOf<LocationItem?>(null) }

    Box(modifier = Modifier.fillMaxSize()) {

        // --- 1. BACKGROUND PETA (MENGGUNAKAN FILE LOKAL) ---
        // Pastikan nama file di folder drawable adalah "map_background"
        Image(
            painter = painterResource(id = R.drawable.map_background),
            contentDescription = "Map Background",
            contentScale = ContentScale.Crop, // Agar gambar memenuhi layar penuh
            modifier = Modifier.fillMaxSize()
        )

        // Lapisan transparan biru muda (biar estetik)
        Box(modifier = Modifier.fillMaxSize().background(SoftBlue.copy(alpha = 0.05f)))

        // --- 2. MARKER ALAT ---
        // Marker 1 (Utama)
        Box(modifier = Modifier.align(Alignment.Center).offset(x = (-20).dp, y = (-30).dp)) {
            PulsingMarker(isSelected = selectedLocation?.id == 1) {
                selectedLocation = sampleLocations[0]
            }
        }

        // Marker 2
        Box(modifier = Modifier.align(Alignment.Center).offset(x = 90.dp, y = (-140).dp)) {
            PulsingMarker(isSelected = selectedLocation?.id == 2) {
                selectedLocation = sampleLocations[1]
            }
        }

        // Marker 3
        Box(modifier = Modifier.align(Alignment.Center).offset(x = (-80).dp, y = 70.dp)) {
            PulsingMarker(isSelected = selectedLocation?.id == 3) {
                selectedLocation = sampleLocations[2]
            }
        }

        // --- 3. SEARCH BAR ---
        Column(modifier = Modifier.align(Alignment.TopCenter).padding(top = 56.dp, start = 20.dp, end = 20.dp)) {
            FloatingSearchBar()
        }

        // --- 4. TOMBOL KANAN ---
        Column(
            modifier = Modifier.align(Alignment.CenterEnd).padding(end = 20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            FloatingCircleButton(Icons.Default.FilterList) {}
            FloatingCircleButton(Icons.Default.MyLocation) { selectedLocation = null }
        }

        // --- 5. KARTU DETAIL (Bawah) ---
        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 150.dp)
        ) {
            if (selectedLocation != null) {
                LocationDetailCard(
                    location = selectedLocation!!,
                    modifier = Modifier.padding(horizontal = 20.dp)
                )
            } else {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    items(sampleLocations) { loc ->
                        MiniLocationCard(loc) { selectedLocation = loc }
                    }
                }
            }
        }
    }
}

// --- KOMPONEN UI ---

@Composable
fun PulsingMarker(isSelected: Boolean, onClick: () -> Unit) {
    val size = if (isSelected) 60.dp else 45.dp
    val shadowSize = if (isSelected) 10.dp else 4.dp

    IconButton(onClick = onClick, modifier = Modifier.size(size)) {
        Icon(
            imageVector = Icons.Default.LocationOn,
            contentDescription = "Marker",
            tint = if(isSelected) Color(0xFFE91E63) else SoftBlue,
            modifier = Modifier
                .size(size)
                .shadow(shadowSize, CircleShape)
        )
    }
}

@Composable
fun FloatingSearchBar() {
    Surface(
        modifier = Modifier.fillMaxWidth().height(52.dp).shadow(10.dp, RoundedCornerShape(26.dp)),
        shape = RoundedCornerShape(26.dp), color = Color.White
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(horizontal = 16.dp)) {
            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null, tint = Color.Gray)
            Spacer(modifier = Modifier.width(12.dp))
            Text("Cari lokasi alat...", style = MaterialTheme.typography.bodyMedium, color = Color.Gray, modifier = Modifier.weight(1f))
            Icon(Icons.Default.Search, contentDescription = null, tint = SoftBlue)
        }
    }
}

@Composable
fun FloatingCircleButton(icon: androidx.compose.ui.graphics.vector.ImageVector, onClick: () -> Unit) {
    Surface(
        onClick = onClick, shape = CircleShape, color = Color.White, shadowElevation = 8.dp, modifier = Modifier.size(50.dp)
    ) {
        Box(contentAlignment = Alignment.Center) {
            Icon(icon, contentDescription = null, tint = SoftBlue, modifier = Modifier.size(26.dp))
        }
    }
}

@Composable
fun LocationDetailCard(location: LocationItem, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.fillMaxWidth().shadow(16.dp, RoundedCornerShape(28.dp)),
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Image(
                painter = rememberAsyncImagePainter(location.imageUrl),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.size(76.dp).clip(RoundedCornerShape(20.dp)).background(Color.LightGray)
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(location.name, fontWeight = FontWeight.Bold, fontSize = 17.sp, color = Color.Black, maxLines = 1)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Star, null, tint = Color(0xFFFFC107), modifier = Modifier.size(16.dp))
                    Text(" ${location.rating} • ${location.type}", fontSize = 13.sp, color = Color.Gray)
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text("Status: Aktif • Normal", fontSize = 13.sp, color = SoftBlue, fontWeight = FontWeight.Bold)
            }
            Surface(onClick = {}, shape = CircleShape, color = SoftBlue, modifier = Modifier.size(48.dp)) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(Icons.Default.Directions, null, tint = Color.White, modifier = Modifier.size(24.dp))
                }
            }
        }
    }
}

@Composable
fun MiniLocationCard(location: LocationItem, onClick: () -> Unit) {
    Surface(
        onClick = onClick, shape = RoundedCornerShape(18.dp), color = Color.White, shadowElevation = 6.dp,
        modifier = Modifier.width(160.dp).height(68.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(12.dp)) {
            Surface(shape = CircleShape, color = SoftBlue.copy(alpha = 0.1f), modifier = Modifier.size(36.dp)) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(Icons.Default.LocationOn, null, tint = SoftBlue, modifier = Modifier.size(20.dp))
                }
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column {
                Text(location.name, fontWeight = FontWeight.Bold, fontSize = 14.sp, maxLines = 1)
                Text(location.type, fontSize = 11.sp, color = Color.Gray)
            }
        }
    }
}