package com.hydrosmart.ai.data

import androidx.room.Entity
import androidx.room.PrimaryKey

// --- DATABASE ENTITY (INI YANG TADI HILANG) ---
// Error KSP terjadi karena Database mencari class ini tapi tidak ketemu.
@Entity(tableName = "device_readings")
data class DeviceReading(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val deviceId: String,
    val timestamp: Long,
    val voltage: Double,
    val current: Double,
    val power: Double,
    val rpm: Int,
    val temperature: Double,
    val filterStatus: String = "Clean",
    val deviceHealth: Int = 100,
    val waterAnalysis: String = "Normal"
)

// --- CONFIG PERANGKAT ---
data class DeviceConfig(
    val id: String,
    val name: String,
    val lat: Double,
    val lng: Double,
    val status: DeviceStatus = DeviceStatus.NORMAL
)

enum class DeviceStatus { NORMAL, MAINTENANCE, EMERGENCY }

// --- MODEL CHAT & CUACA ---
data class ChatMessage(val role: String, val content: String)
data class WeatherData(val temp: Int, val condition: String, val humidity: Int)