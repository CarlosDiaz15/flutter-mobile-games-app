package com.android.mobile.games.app.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.android.mobile.games.app.games.catchgame.model.CatchGameDifficulty
import com.android.mobile.games.app.games.catchgame.ui.CatchGameMenuScreen
import com.android.mobile.games.app.games.catchgame.ui.CatchGameScreen
import com.android.mobile.games.app.games.fruitmerge.ui.FruitMergeScreen
import com.android.mobile.games.app.games.fruitninja.model.FruitNinjaDifficulty
import com.android.mobile.games.app.games.fruitninja.ui.FruitNinjaMenuScreen
import com.android.mobile.games.app.games.fruitninja.ui.FruitNinjaScreen
import com.android.mobile.games.app.games.runner.ui.RunnerScreen
import com.android.mobile.games.app.ui.screens.GameMenuItem
import com.android.mobile.games.app.ui.screens.MainMenuScreen

private const val DIFFICULTY_ARGUMENT = "difficulty"

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    var catchGameDifficulty by remember {
        mutableStateOf(CatchGameDifficulty.EASY)
    }

    NavHost(
        navController = navController,
        startDestination = AppRoute.MainMenu.route
    ) {
        composable(AppRoute.MainMenu.route) {
            MainMenuScreen(
                games = listOf(
                    GameMenuItem(
                        title = "Fruit Ninja",
                        description = "Corta frutas y evita tocar bombas.",
                        onClick = {
                            navController.navigate(AppRoute.FruitNinjaMenu.route)
                        }
                    ),
                    GameMenuItem(
                        title = "Catch Game",
                        description = "Atrapa objetos que caen del cielo.",
                        onClick = {
                            navController.navigate(AppRoute.CatchGameMenu.route)
                        }
                    ),
                    GameMenuItem(
                        title = "Runner Game",
                        description = "Salta obstáculos al estilo dinosaurio.",
                        onClick = {
                            navController.navigate(AppRoute.RunnerGame.route)
                        }
                    ),
                    GameMenuItem(
                        title = "Fruit Merge",
                        description = "Combina frutas iguales para crear frutas más grandes.",
                        onClick = {
                            navController.navigate(AppRoute.FruitMergeGame.route)
                        }
                    )
                )
            )
        }

        composable(AppRoute.CatchGameMenu.route) {
            CatchGameMenuScreen(
                selectedDifficulty = catchGameDifficulty,
                onDifficultySelected = { difficulty ->
                    catchGameDifficulty = difficulty
                },
                onStartGameClick = {
                    navController.navigate(AppRoute.CatchGame.route)
                },
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        composable(AppRoute.CatchGame.route) {
            CatchGameScreen(
                difficulty = catchGameDifficulty,
                onBackToMenuClick = {
                    navController.popBackStack()
                }
            )
        }

        composable(AppRoute.RunnerGame.route) {
            RunnerScreen(
                onBackToMenuClick = {
                    navController.popBackStack()
                }
            )
        }

        composable(AppRoute.FruitNinjaMenu.route) {
            FruitNinjaMenuScreen(
                onStartGameClick = { difficulty ->
                    navController.navigate(
                        AppRoute.FruitNinjaGame.createRoute(
                            difficulty = difficulty.name
                        )
                    )
                },
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        composable(
            route = AppRoute.FruitNinjaGame.route,
            arguments = listOf(
                navArgument(DIFFICULTY_ARGUMENT) {
                    type = NavType.StringType
                }
            )
        ) { backStackEntry ->

            val difficultyName = backStackEntry.arguments
                ?.getString(DIFFICULTY_ARGUMENT)
                ?: FruitNinjaDifficulty.EASY.name

            val difficulty = runCatching {
                FruitNinjaDifficulty.valueOf(difficultyName)
            }.getOrDefault(FruitNinjaDifficulty.EASY)

            FruitNinjaScreen(
                difficulty = difficulty,
                onBackToMenuClick = {
                    navController.popBackStack()
                }
            )
        }

        composable(AppRoute.FruitMergeGame.route) {
            FruitMergeScreen(
                onBackToMenuClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}
