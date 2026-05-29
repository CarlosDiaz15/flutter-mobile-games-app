package com.android.mobile.games.app.games.fruitninja.data

import android.content.Context
import androidx.datastore.preferences.preferencesDataStore
import com.android.mobile.games.app.data.BestScoreStore
import com.android.mobile.games.app.games.fruitninja.model.FruitNinjaDifficulty
import kotlinx.coroutines.flow.Flow

private const val FRUIT_NINJA_SCORE_DATASTORE_NAME = "fruit_ninja_scores"

private val Context.fruitNinjaScoreDataStore by preferencesDataStore(
    name = FRUIT_NINJA_SCORE_DATASTORE_NAME
)

class FruitNinjaScoreRepository(
    context: Context
) {

    private val bestScoreStore = BestScoreStore(
        dataStore = context.fruitNinjaScoreDataStore
    )

    fun getBestScore(
        difficulty: FruitNinjaDifficulty
    ): Flow<Int> {
        return bestScoreStore.getBestScore(
            keyName = getBestScoreKey(difficulty)
        )
    }

    suspend fun saveBestScoreIfNeeded(
        difficulty: FruitNinjaDifficulty,
        score: Int
    ) {
        bestScoreStore.saveBestScoreIfNeeded(
            score = score,
            keyName = getBestScoreKey(difficulty)
        )
    }

    private fun getBestScoreKey(
        difficulty: FruitNinjaDifficulty
    ) = "best_score_${difficulty.name.lowercase()}"
}
