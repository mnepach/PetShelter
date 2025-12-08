package com.example.petshelter.data

import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertTrue

@ExperimentalCoroutinesApi
class PetRepositoryTest {

    private lateinit var repository: PetRepository
    private val mockDao: AdoptionRequestDao = mock()

    @Before
    fun setup() {
        repository = PetRepository(mockDao)
    }

    @Test
    fun `getPets returns all pets`() = runTest {
        val pets = repository.getPets()

        assertEquals(6, pets.size)
        assertTrue(pets.any { it.name == "Барсик" })
        assertTrue(pets.any { it.name == "Рекс" })
        assertTrue(pets.any { it.name == "Мурка" })
    }

    @Test
    fun `getPetById returns correct pet`() = runTest {
        val pet = repository.getPetById(1)

        assertNotNull(pet)
        assertEquals("Барсик", pet.name)
        assertEquals(3, pet.age)
        assertEquals("Кот", pet.type)
    }

    @Test
    fun `getPetById returns null for non-existing id`() = runTest {
        val pet = repository.getPetById(999)

        assertEquals(null, pet)
    }

    @Test
    fun `submitAdoptionRequest saves entity to dao`() = runTest {
        repository.submitAdoptionRequest(1, "Барсик", "Иван", "+7999111222")

        verify(mockDao).insert(
            org.mockito.kotlin.argThat { entity ->
                entity.petId == 1 &&
                        entity.petName == "Барсик" &&
                        entity.userName == "Иван" &&
                        entity.userPhone == "+7999111222"
            }
        )
    }

    @Test
    fun `getAdoptionRequests returns flow from dao`() = runTest {
        val mockRequests = listOf(
            AdoptionRequestEntity(1, 1, "Барсик", "Иван", "+7999111222")
        )
        whenever(mockDao.getAllRequests()).thenReturn(flowOf(mockRequests))

        val requests = repository.getAdoptionRequests().first()

        assertEquals(1, requests.size)
        assertEquals("Барсик", requests[0].petName)
    }

    @Test
    fun `isAdoptionRequestExists returns true when request exists`() = runTest {
        val mockRequest = AdoptionRequestEntity(1, 1, "Барсик", "Иван", "+7999111222")
        whenever(mockDao.getRequestByPetId(1)).thenReturn(mockRequest)

        val exists = repository.isAdoptionRequestExists(1)

        assertTrue(exists)
    }

    @Test
    fun `isAdoptionRequestExists returns false when request does not exist`() = runTest {
        whenever(mockDao.getRequestByPetId(2)).thenReturn(null)

        val exists = repository.isAdoptionRequestExists(2)

        assertEquals(false, exists)
    }

    @Test
    fun `cancelAdoptionRequest calls dao deleteByPetId`() = runTest {
        repository.cancelAdoptionRequest(1)

        verify(mockDao).deleteByPetId(1)
    }
}