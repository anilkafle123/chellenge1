package com.example.chellenge1.data.remote

import com.example.chellenge1.data.model.Appointment
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface ApiService {
    @GET("appointments")
    suspend fun getAppointments(): List<Appointment>

    @POST("appointments")
    suspend fun createAppointment(@Body appointment: Appointment): Appointment
}
