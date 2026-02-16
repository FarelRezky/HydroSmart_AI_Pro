package com.hydrosmart.ai.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.google.ai.client.generativeai.GenerativeModel
import com.hydrosmart.ai.data.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MainViewModel(app: Application) : AndroidViewModel(app) {

    // --- PERBAIKAN: TEMPEL KEY LANGSUNG DI SINI ---
    // Kita tidak pakai BuildConfig biar tidak error merah lagi.
    private val generativeModel = GenerativeModel(
        modelName = "gemini-1.5-flash",
        apiKey = "AIzaSyCavOFlPazHQzEs-ouvu00QSS4NR_uXeSk"
    )

    private val _devices = MutableStateFlow(listOf(
        DeviceConfig("ESP-GEN2-001", "Pos Pantau Bendungan Hilir", -6.2, 106.8, DeviceStatus.NORMAL)
    ))
    val devices = _devices.asStateFlow()

    private val _currentReading = MutableStateFlow(
        DeviceReading(
            id = 1,
            deviceId = "ESP-GEN2-001",
            timestamp = System.currentTimeMillis(),
            voltage = 220.5,
            current = 5.2,
            power = 1146.0,
            rpm = 1450,
            temperature = 32.1,
            filterStatus = "Aman",
            deviceHealth = 94,
            waterAnalysis = "Air keruh ringan, terdeteksi partikel organik."
        )
    )
    val currentReading = _currentReading.asStateFlow()

    private val _weather = MutableStateFlow(WeatherData(29, "Cerah Berawan", 75))
    val weather = _weather.asStateFlow()

    private val _chatMessages = MutableStateFlow<List<ChatMessage>>(emptyList())
    val chatMessages = _chatMessages.asStateFlow()

    fun sendAiPrompt(prompt: String) {
        if (prompt.isBlank()) return

        _chatMessages.value += ChatMessage("user", prompt)

        viewModelScope.launch {
            try {
                val d = _currentReading.value

                val contextPrompt = """
                    Kamu adalah Asisten HydroSmart.
                    Data sensor saat ini:
                    - Daya: ${d.power} Watt
                    - Tegangan: ${d.voltage} Volt
                    - Arus: ${d.current} Ampere
                    - Suhu: ${d.temperature} °C
                    - Kesehatan perangkat: ${d.deviceHealth}%
                    - Analisis air: ${d.waterAnalysis}

                    Jawab pertanyaan pengguna secara singkat dan jelas:
                    $prompt
                """.trimIndent()

                val response = generativeModel.generateContent(contextPrompt)
                val answer = response.text

                if (!answer.isNullOrBlank()) {
                    _chatMessages.value += ChatMessage("model", answer.trim())
                } else {
                    _chatMessages.value += ChatMessage("model", "Maaf, saya tidak bisa memberikan jawaban.")
                }

            } catch (e: Exception) {
                e.printStackTrace()
                // Menampilkan pesan error ke chat bubble agar mudah didiagnosa
                _chatMessages.value += ChatMessage("model", "Terjadi error: ${e.message}")
            }
        }
    }
}