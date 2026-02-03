package com.example.ecofinder.ui.location

import android.Manifest
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.PermissionChecker

@Composable
fun rememberLocationPermissionState(): LocationPermissionState {
    var hasLocationPermission by mutableStateOf(false)
    val context = LocalContext.current

    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions ->
        hasLocationPermission = permissions.entries.all { it.value }
    }

    val checkAndRequest = remember {
        {
            val fine = PermissionChecker.checkSelfPermission(
                context,
                Manifest.permission.ACCESS_FINE_LOCATION
            ) == PermissionChecker.PERMISSION_GRANTED
            val coarse = PermissionChecker.checkSelfPermission(
                context,
                Manifest.permission.ACCESS_COARSE_LOCATION
            ) == PermissionChecker.PERMISSION_GRANTED
            if (fine && coarse) {
                hasLocationPermission = true
            } else {
                launcher.launch(
                    arrayOf(
                        Manifest.permission.ACCESS_FINE_LOCATION,
                        Manifest.permission.ACCESS_COARSE_LOCATION
                    )
                )
            }
        }
    }

    return remember {
        object : LocationPermissionState {
            override val hasPermission: Boolean get() = hasLocationPermission
            override fun requestPermission() = checkAndRequest()
        }
    }
}

interface LocationPermissionState {
    val hasPermission: Boolean
    fun requestPermission()
}
