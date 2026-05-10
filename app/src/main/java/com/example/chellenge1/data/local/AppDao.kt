package com.example.chellenge1.data.local

import androidx.room.*
import com.example.chellenge1.data.model.Appointment
import com.example.chellenge1.data.model.Availability
import kotlinx.coroutines.flow.Flow

@Dao
interface AppDao {
    @Query("SELECT * FROM appointments ORDER BY startTime ASC")
    fun getAllAppointments(): Flow<List<Appointment>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAppointment(appointment: Appointment)

    @Delete
    suspend fun deleteAppointment(appointment: Appointment)

    @Query("SELECT * FROM availability")
    fun getAllAvailability(): Flow<List<Availability>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAvailability(availability: Availability)

    @Update
    suspend fun updateAvailability(availability: Availability)
}
