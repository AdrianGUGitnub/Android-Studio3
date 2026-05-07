package com.example.news.data

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
private val Context.dataStore by preferencesDataStore(name = "user_preferences")

class DataStoreManager(private val context: Context) {
    companion object {
        private val UNSELECTED_INTERESTS_KEY = stringSetPreferencesKey("unselected_interests")
    }
    val unselectedInterestsIds: Flow<Set<Int>> = context.dataStore.data
        .map { preferences ->
            preferences[UNSELECTED_INTERESTS_KEY]?.map { it.toInt() }?.toSet() ?: emptySet()
        }
    suspend fun saveInterestPreference(interestId: Int, isSelected: Boolean) {
        context.dataStore.edit { preferences ->
            val currentUnselected = preferences[UNSELECTED_INTERESTS_KEY]?.toMutableSet() ?: mutableSetOf()
            if (isSelected) {
                currentUnselected.remove(interestId.toString())
            } else {
                currentUnselected.add(interestId.toString())
            }
            preferences[UNSELECTED_INTERESTS_KEY] = currentUnselected
        }
    }
}