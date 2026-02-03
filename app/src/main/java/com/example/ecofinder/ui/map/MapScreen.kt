package com.example.ecofinder.ui.map

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import com.example.ecofinder.data.PointsRepository
import com.example.ecofinder.data.model.RecyclomatPoint
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.MapProperties
import com.google.maps.android.compose.MapUiSettings
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.MarkerState
import com.google.maps.android.compose.rememberCameraPositionState

private val DEFAULT_CENTER = LatLng(52.2297, 21.0122) // Warszawa

@Composable
fun MapScreen(
    points: List<RecyclomatPoint> = remember { PointsRepository.getAllPoints() },
    isMyLocationEnabled: Boolean = false,
    onPointClick: (RecyclomatPoint) -> Unit = {},
    modifier: Modifier = Modifier
) {
    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(DEFAULT_CENTER, 10f)
    }

    GoogleMap(
        modifier = modifier.fillMaxSize(),
        cameraPositionState = cameraPositionState,
        properties = MapProperties(isMyLocationEnabled = isMyLocationEnabled),
        uiSettings = MapUiSettings(
            myLocationButtonEnabled = isMyLocationEnabled
        )
    ) {
        points.forEach { point ->
            Marker(
                state = MarkerState(position = point.position),
                title = point.name,
                snippet = point.address,
                onClick = {
                    onPointClick(point)
                    true
                }
            )
        }
    }
}
