package com.example.ecofinder.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

private val Context.favoritesDataStore: DataStore<Preferences> by preferencesDataStore(name = "favorites")
private val FAVORITES_KEY = stringSetPreferencesKey("favorite_point_ids")

object FavoritesRepository {

    private var dataStore: DataStore<Preferences>? = null

    fun init(context: Context) {
        if (dataStore == null) {
            dataStore = context.favoritesDataStore
        }
    }

    fun favoriteIdsFlow(): Flow<Set<String>> =
        dataStore?.data?.map { prefs -> prefs[FAVORITES_KEY] ?: emptySet() }
            ?: kotlinx.coroutines.flow.flowOf(emptySet())

    suspend fun addFavorite(pointId: String) {
        dataStore?.edit { prefs ->
            val current = prefs[FAVORITES_KEY] ?: emptySet()
            prefs[FAVORITES_KEY] = current + pointId
        }
    }

    suspend fun removeFavorite(pointId: String) {
        dataStore?.edit { prefs ->
            val current = prefs[FAVORITES_KEY] ?: emptySet()
            prefs[FAVORITES_KEY] = current - pointId
        }
    }

    suspend fun isFavorite(pointId: String): Boolean {
        return dataStore?.data?.map { it[FAVORITES_KEY]?.contains(pointId) ?: false }?.first() ?: false
    }
}
