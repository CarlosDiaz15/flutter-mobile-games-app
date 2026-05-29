package com.android.mobile.games.app.games.runner.data

import android.content.Context
import androidx.datastore.preferences.preferencesDataStore
import com.android.mobile.games.app.data.BestScoreStore
import kotlinx.coroutines.flow.Flow

private const val RUNNER_SCORE_DATASTORE_NAME = "runner_scores"

private val Context.runnerScoreDataStore by preferencesDataStore(
    name = RUNNER_SCORE_DATASTORE_NAME
)

class RunnerScoreRepository(
    context: Context
) {

    private val bestScoreStore = BestScoreStore(
        dataStore = context.runnerScoreDataStore
    )

    fun getBestScore(): Flow<Int> {
        return bestScoreStore.getBestScore()
    }

    suspend fun saveBestScoreIfNeeded(score: Int) {
        bestScoreStore.saveBestScoreIfNeeded(score = score)
    }
}
