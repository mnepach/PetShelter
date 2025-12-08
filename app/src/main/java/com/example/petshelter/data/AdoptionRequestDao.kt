package com.example.petshelter.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface AdoptionRequestDao {
    @Insert
    suspend fun insert(request: AdoptionRequestEntity)

    @Query("SELECT * FROM adoption_requests ORDER BY timestamp DESC")
    fun getAllRequests(): Flow<List<AdoptionRequestEntity>>

    @Query("SELECT * FROM adoption_requests WHERE petId = :petId LIMIT 1")
    suspend fun getRequestByPetId(petId: Int): AdoptionRequestEntity?

    @Query("DELETE FROM adoption_requests WHERE petId = :petId")
    suspend fun deleteByPetId(petId: Int)
}