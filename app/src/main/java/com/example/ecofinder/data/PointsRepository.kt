package com.example.ecofinder.data

import com.example.ecofinder.data.model.RecyclomatPoint

object PointsRepository {

    private val points = listOf(
        RecyclomatPoint(
            id = "1",
            latitude = 52.2297,
            longitude = 21.0122,
            name = "Recyklomat Centrum",
            address = "ul. Marszałkowska 1",
            postalCode = "00-590",
            acceptedTypes = listOf("plastik", "szkło", "metal")
        ),
        RecyclomatPoint(
            id = "2",
            latitude = 52.2319,
            longitude = 21.0062,
            name = "Recyklomat Śródmieście",
            address = "ul. Nowy Świat 45",
            postalCode = "00-042",
            acceptedTypes = listOf("plastik", "papier")
        ),
        RecyclomatPoint(
            id = "3",
            latitude = 52.2405,
            longitude = 21.0187,
            name = "Recyklomat Muranów",
            address = "ul. Andersa 15",
            postalCode = "00-201",
            acceptedTypes = listOf("plastik", "szkło", "metal", "papier")
        ),
        RecyclomatPoint(
            id = "4",
            latitude = 52.2195,
            longitude = 21.0123,
            name = "Recyklomat Powiśle",
            address = "ul. Tamka 30",
            postalCode = "00-355",
            acceptedTypes = listOf("plastik", "szkło")
        ),
        RecyclomatPoint(
            id = "5",
            latitude = 52.2572,
            longitude = 20.9901,
            name = "Recyklomat Żoliborz",
            address = "ul. Krasińskiego 10",
            postalCode = "01-755",
            acceptedTypes = listOf("plastik", "metal", "papier")
        )
    )

    fun getAllPoints(): List<RecyclomatPoint> = points

    fun getPointById(id: String): RecyclomatPoint? = points.find { it.id == id }

    fun getPointsByPostalCode(postalCode: String): List<RecyclomatPoint> =
        points.filter { it.postalCode == postalCode }

    fun getPointsByAddressQuery(query: String): List<RecyclomatPoint> {
        val lower = query.lowercase()
        return points.filter {
            it.address.lowercase().contains(lower) ||
                it.name.lowercase().contains(lower) ||
                it.postalCode.contains(query)
        }
    }
}
