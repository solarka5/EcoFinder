package com.example.ecofinder

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import com.example.ecofinder.ui.location.rememberLocationPermissionState
import com.example.ecofinder.ui.map.MapScreen
import com.example.ecofinder.ui.theme.EcoFinderTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EcoFinderTheme {
                val locationPermission = rememberLocationPermissionState()
                LaunchedEffect(Unit) {
                    if (!locationPermission.hasPermission) {
                        locationPermission.requestPermission()
                    }
                }
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MapScreen(
                        isMyLocationEnabled = locationPermission.hasPermission,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}