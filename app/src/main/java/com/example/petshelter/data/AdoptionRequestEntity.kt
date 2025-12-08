package com.example.petshelter.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "adoption_requests")
data class AdoptionRequestEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val petId: Int,
    val petName: String,
    val userName: String,
    val userPhone: String,
    val timestamp: Long = System.currentTimeMillis()
)