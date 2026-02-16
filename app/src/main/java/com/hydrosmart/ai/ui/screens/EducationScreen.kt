package com.hydrosmart.ai.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.School
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.hydrosmart.ai.ui.MainBackground
import com.hydrosmart.ai.ui.WhitePanelCard
import com.hydrosmart.ai.ui.theme.*

@Composable
fun EducationScreen() {
    MainBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding() // Agar tidak tertutup status bar
        ) {
            
            // Header
            Row(modifier = Modifier.padding(24.dp)) {
                Icon(Icons.Default.School, contentDescription = null, tint = PureWhite, modifier = Modifier.size(32.dp))
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = "Knowledge Base",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    color = PureWhite
                )
            }

            // Content Area (Panel Putih Melengkung)
            Surface(
                modifier = Modifier.fillMaxSize(),
                shape = RoundedCornerShape(topStart = 40.dp, topEnd = 40.dp),
                color = SoftSurface
            ) {
                Column(
                    modifier = Modifier
                        .padding(24.dp)
                        .verticalScroll(rememberScrollState())
                ) {
                    // Section 1
                    Text("Micro-Hydro Systems", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = SoftPurple)
                    Spacer(modifier = Modifier.height(12.dp))
                    
                    WhitePanelCard {
                        Row {
                            Icon(Icons.Default.Lightbulb, contentDescription = null, tint = WarningOrange)
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text("What is it?", fontWeight = FontWeight.Bold, color = DarkText)
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    "Technology that converts the flow of water in urban drainage channels (selokan) into electrical energy using small-scale turbines.",
                                    color = SoftGray,
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(24.dp))
                    
                    // Section 2
                    Text("Sustainable Goals (SDGs)", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = SoftBlue)
                    Spacer(modifier = Modifier.height(12.dp))

                    WhitePanelCard {
                         Text("• SDG 7: Affordable and Clean Energy", color = DarkText, modifier = Modifier.padding(bottom=8.dp))
                         Text("• SDG 9: Industry, Innovation and Infrastructure", color = DarkText, modifier = Modifier.padding(bottom=8.dp))
                         Text("• SDG 11: Sustainable Cities and Communities", color = DarkText, modifier = Modifier.padding(bottom=8.dp))
                    }
                    
                    // Spacer agar konten paling bawah tidak tertutup navigasi
                    Spacer(modifier = Modifier.height(100.dp)) 
                }
            }
        }
    }
}
