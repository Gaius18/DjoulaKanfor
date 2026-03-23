package com.example.dioulakanfor.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.dioulakanfor.ui.auth.LoginScreen
import com.example.dioulakanfor.ui.auth.OnboardingScreen
import com.example.dioulakanfor.ui.auth.RegisterScreen
import com.example.dioulakanfor.ui.flashcards.FlashcardsScreen
import com.example.dioulakanfor.ui.home.HomeScreen
import com.example.dioulakanfor.ui.lessons.LessonDetailScreen
import com.example.dioulakanfor.ui.lessons.LessonsScreen
import com.example.dioulakanfor.ui.podcast.PodcastScreen
import com.example.dioulakanfor.ui.progress.ProgressScreen
import com.example.dioulakanfor.ui.pronunciation.PronunciationScreen
import com.example.dioulakanfor.ui.quiz.QuizScreen

object Routes {
    const val REGISTER       = "register"
    const val LOGIN          = "login"
    const val ONBOARDING     = "onboarding"
    const val HOME           = "home"
    const val FLASHCARDS     = "flashcards"
    const val LESSONS        = "lessons"
    const val QUIZ           = "quiz"
    const val PRONUNCIATION  = "pronunciation"
    const val PODCAST        = "podcast"
    const val PROGRESS       = "progress"
}

@Composable
fun AppNavigation(navController: NavHostController) {
    NavHost(navController = navController, startDestination = Routes.REGISTER) {
        composable(Routes.REGISTER)      { RegisterScreen(navController) }
        composable(Routes.LOGIN)         { LoginScreen(navController) }
        composable(Routes.ONBOARDING)    { OnboardingScreen(navController) }
        composable(Routes.HOME)          { HomeScreen(navController) }
        composable(Routes.LESSONS)       { LessonsScreen(navController) }
        composable(Routes.FLASHCARDS)    { FlashcardsScreen(navController) }
        composable(Routes.QUIZ)          { QuizScreen(navController) }
        composable(Routes.PRONUNCIATION) { PronunciationScreen(navController) }
        composable(Routes.PODCAST)       { PodcastScreen(navController) }
        composable(Routes.PROGRESS)      { ProgressScreen(navController) }
        composable("lesson_detail/{lessonId}") { backStackEntry ->
            val lessonId = backStackEntry.arguments?.getString("lessonId") ?: ""
            LessonDetailScreen(navController, lessonId)
        }
    }
}