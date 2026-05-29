package com.android.mobile.games.app.games.fruitninja.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.android.mobile.games.app.games.fruitninja.model.FruitNinjaDifficulty
import com.android.mobile.games.app.ui.components.GameOverPanel

@Composable
fun FruitNinjaGameOverPanel(
    score: Int,
    bestScore: Int,
    difficulty: FruitNinjaDifficulty,
    onRestartClick: () -> Unit,
    onBackToMenuClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    GameOverPanel(
        score = score,
        bestScore = bestScore,
        onRestartClick = onRestartClick,
        onBackToMenuClick = onBackToMenuClick,
        modifier = modifier,
        subtitle = "Difficulty: ${difficulty.label}",
        menuButtonText = "Back to menu"
    )
}
