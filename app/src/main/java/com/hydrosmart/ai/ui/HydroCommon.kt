package com.hydrosmart.ai.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import com.hydrosmart.ai.ui.theme.SoftBlue

@Composable
fun HydroBackground(content: @Composable () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(SoftBlue, Color(0xFFE3F2FD), Color(0xFFF5F9FF))
                )
            )
    ) {
        // --- TEXTURE: GELOMBANG AIR & LISTRIK ---
        Canvas(modifier = Modifier.fillMaxSize()) {
            val width = size.width
            val height = size.height

            // 1. Gelombang Air Halus (Atas)
            val pathWater = Path().apply {
                moveTo(0f, height * 0.2f)
                cubicTo(width * 0.5f, height * 0.1f, width * 0.5f, height * 0.3f, width, height * 0.2f)
                lineTo(width, 0f)
                lineTo(0f, 0f)
                close()
            }
            drawPath(pathWater, Color(0xFF42A5F5).copy(alpha = 0.1f))

            // 2. Garis Aliran Listrik (Hiasan Abstrak)
            val pathElectric = Path().apply {
                moveTo(0f, height * 0.8f)
                cubicTo(width * 0.2f, height * 0.7f, width * 0.8f, height * 0.9f, width, height * 0.7f)
            }
            drawPath(
                pathElectric, 
                Color(0xFF2979FF).copy(alpha = 0.05f), 
                style = Stroke(width = 4f)
            )

            // 3. Partikel Bubbles
            drawCircle(Color.White.copy(alpha = 0.4f), radius = 20f, center = Offset(width * 0.8f, height * 0.15f))
            drawCircle(Color.White.copy(alpha = 0.2f), radius = 10f, center = Offset(width * 0.2f, height * 0.25f))
        }

        // Konten Layar
        content()
    }
}