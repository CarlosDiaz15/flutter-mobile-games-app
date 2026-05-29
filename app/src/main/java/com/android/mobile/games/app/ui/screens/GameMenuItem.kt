package com.android.mobile.games.app.ui.screens

data class GameMenuItem(
    val title: String,
    val description: String,
    val onClick: () -> Unit
)
