package com.example.petshelter.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.petshelter.data.AdoptionRequestEntity
import com.example.petshelter.data.Pet
import com.example.petshelter.data.PetRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PetViewModel @Inject constructor(
    private val repository: PetRepository
) : ViewModel() {

    private val _pets = MutableStateFlow<List<Pet>>(emptyList())
    val pets: StateFlow<List<Pet>> = _pets.asStateFlow()

    private val _adoptionRequests = MutableStateFlow<List<AdoptionRequestEntity>>(emptyList())
    val adoptionRequests: StateFlow<List<AdoptionRequestEntity>> = _adoptionRequests.asStateFlow()

    private val _selectedPet = MutableStateFlow<Pet?>(null)
    val selectedPet: StateFlow<Pet?> = _selectedPet.asStateFlow()

    init {
        loadPets()
        loadAdoptionRequests()
    }

    private fun loadPets() {
        viewModelScope.launch {
            _pets.value = repository.getPets()
        }
    }

    private fun loadAdoptionRequests() {
        viewModelScope.launch {
            repository.getAdoptionRequests().collect { requests ->
                _adoptionRequests.value = requests
            }
        }
    }

    fun selectPet(petId: Int) {
        viewModelScope.launch {
            _selectedPet.value = repository.getPetById(petId)
        }
    }

    fun submitAdoptionRequest(petId: Int, petName: String, userName: String, userPhone: String) {
        viewModelScope.launch {
            repository.submitAdoptionRequest(petId, petName, userName, userPhone)
        }
    }

    suspend fun isPetReserved(petId: Int): Boolean {
        return repository.isAdoptionRequestExists(petId)
    }

    fun cancelAdoptionRequest(petId: Int) {
        viewModelScope.launch {
            repository.cancelAdoptionRequest(petId)
        }
    }
}