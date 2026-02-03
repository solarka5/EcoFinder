package com.example.ecofinder.data.model

import com.google.android.gms.maps.model.LatLng

data class RecyclomatPoint(
    val id: String,
    val latitude: Double,
    val longitude: Double,
    val name: String,
    val address: String,
    val postalCode: String,
    val acceptedTypes: List<String> = emptyList()
) {
    val position: LatLng get() = LatLng(latitude, longitude)
}
