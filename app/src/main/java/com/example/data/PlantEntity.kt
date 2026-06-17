package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "plants")
data class PlantEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val typeKey: String,
    val lastWateredTime: Long,
    val addedTime: Long = System.currentTimeMillis(),
    val room: String = "Living Room",
    val lastFertilizedTime: Long = 0L,
    val lastWipedTime: Long = 0L,
    val wateringHistory: String = ""
)
