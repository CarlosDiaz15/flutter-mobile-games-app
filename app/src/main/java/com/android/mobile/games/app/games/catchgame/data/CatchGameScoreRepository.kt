package com.android.mobile.games.app.games.catchgame.data

import android.content.Context
import androidx.datastore.preferences.preferencesDataStore
import com.android.mobile.games.app.data.BestScoreStore
import com.android.mobile.games.app.games.catchgame.model.CatchGameDifficulty
import kotlinx.coroutines.flow.Flow

private const val CATCH_GAME_SCORE_DATASTORE_NAME = "catch_game_scores"

private val Context.catchGameScoreDataStore by preferencesDataStore(
    name = CATCH_GAME_SCORE_DATASTORE_NAME
)

class CatchGameScoreRepository(
    context: Context
) {

    private val bestScoreStore = BestScoreStore(
        dataStore = context.catchGameScoreDataStore
    )

    fun getBestScore(
        difficulty: CatchGameDifficulty
    ): Flow<Int> {
        return bestScoreStore.getBestScore(
            keyName = bestScoreKey(difficulty)
        )
    }

    suspend fun saveBestScoreIfNeeded(
        difficulty: CatchGameDifficulty,
        score: Int
    ) {
        bestScoreStore.saveBestScoreIfNeeded(
            score = score,
            keyName = bestScoreKey(difficulty)
        )
    }

    private fun bestScoreKey(
        difficulty: CatchGameDifficulty
    ) = "best_score_${difficulty.name.lowercase()}"
}
