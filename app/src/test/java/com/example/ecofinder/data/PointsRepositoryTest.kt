package com.example.ecofinder.data

import com.example.ecofinder.data.model.RecyclomatPoint
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * INF123-11: Testy funkcjonalne i weryfikacja poprawności wyświetlania – warstwa danych punktów.
 */
class PointsRepositoryTest {

    @Test
    fun getAllPoints_returnsNonEmptyList() {
        val points = PointsRepository.getAllPoints()
        assertTrue(points.isNotEmpty())
        assertTrue(points.size >= 5)
    }

    @Test
    fun getPointById_returnsCorrectPoint() {
        val point = PointsRepository.getPointById("1")
        assertNotNull(point)
        assertEquals("1", point?.id)
        assertEquals("Recyklomat Centrum", point?.name)
        assertEquals("ul. Marszałkowska 1", point?.address)
        assertEquals("00-590", point?.postalCode)
    }

    @Test
    fun getPointById_returnsNullForUnknownId() {
        val point = PointsRepository.getPointById("unknown")
        assertEquals(null, point)
    }

    @Test
    fun getPointsByPostalCode_returnsMatchingPoints() {
        val points = PointsRepository.getPointsByPostalCode("00-590")
        assertTrue(points.isNotEmpty())
        assertTrue(points.all { it.postalCode == "00-590" })
    }

    @Test
    fun getPointsByAddressQuery_filtersByStreet() {
        val points = PointsRepository.getPointsByAddressQuery("Marszałkowska")
        assertTrue(points.any { it.address.contains("Marszałkowska", ignoreCase = true) })
    }

    @Test
    fun getPointsByAddressQuery_filtersByName() {
        val points = PointsRepository.getPointsByAddressQuery("Muranów")
        assertTrue(points.any { it.name.contains("Muranów", ignoreCase = true) })
    }
}
