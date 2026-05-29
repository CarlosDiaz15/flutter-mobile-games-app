package com.android.mobile.games.app.games.fruitmerge.data

import android.content.Context
import androidx.datastore.preferences.preferencesDataStore
import com.android.mobile.games.app.data.BestScoreStore
import kotlinx.coroutines.flow.Flow

private const val FRUIT_MERGE_SCORE_DATASTORE_NAME = "fruit_merge_scores"

private val Context.fruitMergeScoreDataStore by preferencesDataStore(
    name = FRUIT_MERGE_SCORE_DATASTORE_NAME
)

class FruitMergeScoreRepository(
    context: Context
) {

    private val bestScoreStore = BestScoreStore(
        dataStore = context.fruitMergeScoreDataStore
    )

    fun getBestScore(): Flow<Int> {
        return bestScoreStore.getBestScore()
    }

    suspend fun saveBestScoreIfNeeded(
        score: Int
    ) {
        bestScoreStore.saveBestScoreIfNeeded(score = score)
    }
}
