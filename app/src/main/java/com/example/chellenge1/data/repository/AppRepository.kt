package com.example.chellenge1.data.repository

import com.example.chellenge1.data.local.AppDao
import com.example.chellenge1.data.model.Appointment
import com.example.chellenge1.data.model.Availability
import com.example.chellenge1.data.remote.ApiService
import kotlinx.coroutines.flow.Flow

class AppRepository(
    private val appDao: AppDao,
    private val apiService: ApiService
) {
    val allAppointments: Flow<List<Appointment>> = appDao.getAllAppointments()
    val allAvailability: Flow<List<Availability>> = appDao.getAllAvailability()

    suspend fun insertAppointment(appointment: Appointment) {
        appDao.insertAppointment(appointment)
        // Optionally sync with remote
        // apiService.createAppointment(appointment)
    }

    suspend fun deleteAppointment(appointment: Appointment) {
        appDao.deleteAppointment(appointment)
    }

    suspend fun insertAvailability(availability: Availability) {
        appDao.insertAvailability(availability)
    }

    suspend fun updateAvailability(availability: Availability) {
        appDao.updateAvailability(availability)
    }

    suspend fun syncAppointments() {
        try {
            val remoteAppointments = apiService.getAppointments()
            remoteAppointments.forEach { appDao.insertAppointment(it) }
        } catch (e: Exception) {
            // Handle error
        }
    }
}
