package com.example.chellenge1

import android.app.Application
import androidx.room.Room
import com.example.chellenge1.data.local.AppDatabase
import com.example.chellenge1.data.remote.RetrofitClient
import com.example.chellenge1.data.repository.AppRepository

class Chellenge1Application : Application() {
    val database by lazy {
        Room.databaseBuilder(this, AppDatabase::class.java, "chellenge1_db").build()
    }
    val repository by lazy {
        AppRepository(database.appDao(), RetrofitClient.apiService)
    }
}
