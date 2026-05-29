package com.android.mobile.games.app.data

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class BestScoreStore(
    private val dataStore: DataStore<Preferences>
) {

    fun getBestScore(
        keyName: String = DEFAULT_BEST_SCORE_KEY
    ): Flow<Int> {
        val key = intPreferencesKey(name = keyName)

        return dataStore.data.map { preferences ->
            preferences[key] ?: 0
        }
    }

    suspend fun saveBestScoreIfNeeded(
        score: Int,
        keyName: String = DEFAULT_BEST_SCORE_KEY
    ) {
        val key = intPreferencesKey(name = keyName)

        dataStore.edit { preferences ->
            val currentBestScore = preferences[key] ?: 0

            if (score > currentBestScore) {
                preferences[key] = score
            }
        }
    }

    companion object {
        const val DEFAULT_BEST_SCORE_KEY = "best_score"
    }
}
