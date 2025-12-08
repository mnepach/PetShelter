package com.example.petshelter.data

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [AdoptionRequestEntity::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun adoptionRequestDao(): AdoptionRequestDao
}