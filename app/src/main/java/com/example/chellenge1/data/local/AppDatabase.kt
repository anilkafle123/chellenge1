package com.example.chellenge1.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.chellenge1.data.model.Appointment
import com.example.chellenge1.data.model.Availability

@Database(entities = [Appointment::class, Availability::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun appDao(): AppDao
}
