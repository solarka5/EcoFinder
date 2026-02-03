package com.example.ecofinder

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import kotlinx.coroutines.launch
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.ecofinder.data.AuthRepository
import com.example.ecofinder.data.FavoritesRepository
import com.example.ecofinder.data.PointsRepository
import com.example.ecofinder.data.model.RecyclomatPoint
import com.example.ecofinder.ui.auth.AuthScreen
import com.example.ecofinder.ui.detail.PointDetailSheet
import com.example.ecofinder.ui.location.rememberLocationPermissionState
import com.example.ecofinder.ui.map.MapScreen
import com.example.ecofinder.ui.search.SearchBar
import com.example.ecofinder.ui.theme.EcoFinderTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        FavoritesRepository.init(applicationContext)
        setContent {
            EcoFinderTheme {
                var isRegistered by remember { mutableStateOf(AuthRepository.isUserRegistered()) }
                var selectedPoint by remember { mutableStateOf<RecyclomatPoint?>(null) }
                val favoriteIds by FavoritesRepository.favoriteIdsFlow().collectAsState(initial = emptySet())
                val scope = rememberCoroutineScope()
                var searchQuery by remember { mutableStateOf("") }
                var lastSearch by remember { mutableStateOf("") }
                val locationPermission = rememberLocationPermissionState()
                val points = remember(lastSearch) {
                    if (lastSearch.isBlank()) PointsRepository.getAllPoints()
                    else {
                        val normalized = lastSearch.replace(" ", "").trim()
                        if (normalized.all { it.isDigit() || it == '-' } && normalized.length in 5..6) {
                            val code = normalized.replace("-", "")
                            val postalCode = if (code.length == 5) "${code.take(2)}-${code.drop(2)}" else normalized
                            PointsRepository.getPointsByPostalCode(postalCode)
                        } else {
                            PointsRepository.getPointsByAddressQuery(lastSearch)
                        }
                    }
                }
                LaunchedEffect(Unit) {
                    if (!locationPermission.hasPermission) {
                        locationPermission.requestPermission()
                    }
                }
                if (!isRegistered) {
                    AuthScreen(onRegistered = { isRegistered = true })
                } else {
                Column(modifier = Modifier.fillMaxSize()) {
                    SearchBar(
                        query = searchQuery,
                        onQueryChange = { searchQuery = it },
                        onSearch = { lastSearch = searchQuery.trim() }
                    )
                    Box(modifier = Modifier.fillMaxSize()) {
                        MapScreen(
                            points = points,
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
                                onDismiss = { selectedPoint = null },
                                isFavorite = point.id in favoriteIds,
                                onToggleFavorite = {
                                    scope.launch {
                                        if (point.id in favoriteIds) {
                                            FavoritesRepository.removeFavorite(point.id)
                                        } else {
                                            FavoritesRepository.addFavorite(point.id)
                                        }
                                    }
                                }
                            )
                            }
                        }
                    }
                }
                }
            }
        }
    }
}