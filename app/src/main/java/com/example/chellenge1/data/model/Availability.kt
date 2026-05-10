package com.example.chellenge1.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.serialization.Serializable

@Serializable
@Entity(tableName = "availability")
data class Availability(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val dayOfWeek: Int, // 1 (Sunday) to 7 (Saturday)
    val startTime: String, // e.g., "09:00"
    val endTime: String, // e.g., "17:00"
    val isAvailable: Boolean = true
)
