package com.masirelm.app.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.masirelm.app.ui.about.AboutScreen
import com.masirelm.app.ui.consult.ConsultFormScreen
import com.masirelm.app.ui.home.HomeScreen
import com.masirelm.app.ui.obstacles.ObstaclesScreen
import com.masirelm.app.ui.quiz.QuizScreen

object Routes {
    const val HOME = "home"
    const val QUIZ = "quiz"
    const val OBSTACLES = "obstacles"
    const val CONSULT = "consult"
    const val ABOUT = "about"
}

@Composable
fun AppNavGraph() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.HOME
    ) {
        composable(Routes.HOME) {
            HomeScreen(navController)
        }

        composable(Routes.QUIZ) {
            QuizScreen(navController)
        }

        composable(Routes.OBSTACLES) {
            ObstaclesScreen(navController)
        }

        composable(Routes.CONSULT) {
            ConsultFormScreen(navController)
        }

        composable(Routes.ABOUT) {
            AboutScreen(navController)
        }
    }
}
