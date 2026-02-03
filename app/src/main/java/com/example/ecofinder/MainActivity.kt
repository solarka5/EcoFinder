package com.example.ecofinder

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.ecofinder.data.model.RecyclomatPoint
import com.example.ecofinder.ui.detail.PointDetailSheet
import com.example.ecofinder.ui.location.rememberLocationPermissionState
import com.example.ecofinder.ui.map.MapScreen
import com.example.ecofinder.ui.theme.EcoFinderTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EcoFinderTheme {
                var selectedPoint by remember { mutableStateOf<RecyclomatPoint?>(null) }
                val locationPermission = rememberLocationPermissionState()
                LaunchedEffect(Unit) {
                    if (!locationPermission.hasPermission) {
                        locationPermission.requestPermission()
                    }
                }
                Box(modifier = Modifier.fillMaxSize()) {
                    MapScreen(
                        isMyLocationEnabled = locationPermission.hasPermission,
                        onPointClick = { selectedPoint = it },
                        modifier = Modifier.fillMaxSize()
                    )
                    selectedPoint?.let { point ->
                        Box(
                            modifier = Modifier
                                .align(Alignment.BottomCenter)
                                .padding(16.dp)
                        ) {
                            PointDetailSheet(
                                point = point,
                                onDismiss = { selectedPoint = null }
                            )
                        }
                    }
                }
            }
        }
    }
}