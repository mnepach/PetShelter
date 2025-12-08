package com.example.petshelter.data

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import javax.inject.Inject

class PetRepository @Inject constructor(
    private val adoptionRequestDao: AdoptionRequestDao
) {
    suspend fun getPets(): List<Pet> = withContext(Dispatchers.Default) {
        pets
    }

    suspend fun getPetById(id: Int): Pet? = withContext(Dispatchers.Default) {
        pets.find { it.id == id }
    }

    suspend fun submitAdoptionRequest(petId: Int, petName: String, userName: String, userPhone: String) {
        val request = AdoptionRequestEntity(
            petId = petId,
            petName = petName,
            userName = userName,
            userPhone = userPhone
        )
        adoptionRequestDao.insert(request)
    }

    fun getAdoptionRequests(): Flow<List<AdoptionRequestEntity>> {
        return adoptionRequestDao.getAllRequests()
    }

    suspend fun isAdoptionRequestExists(petId: Int): Boolean {
        return adoptionRequestDao.getRequestByPetId(petId) != null
    }

    suspend fun cancelAdoptionRequest(petId: Int) {
        adoptionRequestDao.deleteByPetId(petId)
    }
}