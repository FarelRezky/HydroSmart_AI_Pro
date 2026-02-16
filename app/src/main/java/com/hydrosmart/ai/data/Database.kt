package com.hydrosmart.ai.data

import android.content.Context
import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface DeviceDao {
    @Query("SELECT * FROM device_readings WHERE deviceId = :devId ORDER BY timestamp DESC LIMIT 1")
    fun getLatestReading(devId: String): Flow<DeviceReading?>

    @Query("SELECT * FROM device_readings ORDER BY timestamp DESC LIMIT 20")
    fun getHistory(): Flow<List<DeviceReading>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertReading(reading: DeviceReading)
}

@Database(entities = [DeviceReading::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun deviceDao(): DeviceDao

    companion object {
        @Volatile private var INSTANCE: AppDatabase? = null
        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(context, AppDatabase::class.java, "hydro_db").build().also { INSTANCE = it }
            }
        }
    }
}