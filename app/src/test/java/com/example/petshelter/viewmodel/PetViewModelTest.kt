package com.example.petshelter.viewmodel

import com.example.petshelter.data.AdoptionRequestEntity
import com.example.petshelter.data.Pet
import com.example.petshelter.data.PetRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.*
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever
import kotlin.test.assertEquals
import kotlin.test.assertNotNull

@ExperimentalCoroutinesApi
class PetViewModelTest {

    private lateinit var viewModel: PetViewModel
    private val repository: PetRepository = mock()
    private val testDispatcher = UnconfinedTestDispatcher()

    private val mockPets = listOf(
        Pet(
            id = 1,
            name = "Барсик",
            age = 3,
            type = "Кот",
            breed = "Дворовый",
            imageRes = 1,
            story = "История про Барсика"
        ),
        Pet(
            id = 2,
            name = "Рекс",
            age = 2,
            type = "Собака",
            breed = "Лабрадор",
            imageRes = 2,
            story = "История про Рекса"
        )
    )

    private val mockAdoptionRequests = listOf(
        AdoptionRequestEntity(
            id = 1,
            petId = 1,
            petName = "Барсик",
            userName = "Иван",
            userPhone = "+7999111222",
            timestamp = System.currentTimeMillis()
        )
    )

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)

        runTest {
            whenever(repository.getPets()).thenReturn(mockPets)
            whenever(repository.getAdoptionRequests()).thenReturn(flowOf(mockAdoptionRequests))
        }

        viewModel = PetViewModel(repository)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `test pets are loaded correctly on init`() = runTest {
        advanceUntilIdle()

        val pets = viewModel.pets.value
        assertEquals(2, pets.size)
        assertEquals("Барсик", pets[0].name)
        assertEquals("Рекс", pets[1].name)
    }

    @Test
    fun `test adoption requests are loaded correctly on init`() = runTest {
        advanceUntilIdle()

        val requests = viewModel.adoptionRequests.value
        assertEquals(1, requests.size)
        assertEquals("Барсик", requests[0].petName)
        assertEquals("Иван", requests[0].userName)
    }

    @Test
    fun `test selectPet updates selectedPet state`() = runTest {
        whenever(repository.getPetById(1)).thenReturn(mockPets[0])

        viewModel.selectPet(1)
        advanceUntilIdle()

        val selectedPet = viewModel.selectedPet.value
        assertNotNull(selectedPet)
        assertEquals("Барсик", selectedPet.name)
        assertEquals(3, selectedPet.age)
    }

    @Test
    fun `test submitAdoptionRequest calls repository`() = runTest {
        viewModel.submitAdoptionRequest(
            petId = 1,
            petName = "Барсик",
            userName = "Петр",
            userPhone = "+7999333444"
        )
        advanceUntilIdle()

        verify(repository).submitAdoptionRequest(1, "Барсик", "Петр", "+7999333444")
    }

    @Test
    fun `test isPetReserved returns true when request exists`() = runTest {
        whenever(repository.isAdoptionRequestExists(1)).thenReturn(true)

        val isReserved = viewModel.isPetReserved(1)
        assertEquals(true, isReserved)
    }

    @Test
    fun `test isPetReserved returns false when request does not exist`() = runTest {
        whenever(repository.isAdoptionRequestExists(2)).thenReturn(false)

        val isReserved = viewModel.isPetReserved(2)
        assertEquals(false, isReserved)
    }

    @Test
    fun `test cancelAdoptionRequest calls repository`() = runTest {
        viewModel.cancelAdoptionRequest(1)
        advanceUntilIdle()

        verify(repository).cancelAdoptionRequest(1)
    }
}