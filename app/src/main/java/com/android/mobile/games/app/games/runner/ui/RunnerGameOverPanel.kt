package com.android.mobile.games.app.games.runner.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.android.mobile.games.app.ui.components.GameOverPanel

@Composable
fun RunnerGameOverPanel(
    score: Int,
    bestScore: Int,
    onRestartClick: () -> Unit,
    onBackToMenuClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    GameOverPanel(
        score = score,
        bestScore = bestScore,
        onRestartClick = onRestartClick,
        onBackToMenuClick = onBackToMenuClick,
        modifier = modifier
    )
}
