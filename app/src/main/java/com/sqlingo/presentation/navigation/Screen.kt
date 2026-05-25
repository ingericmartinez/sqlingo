package com.sqlingo.presentation.navigation

import android.net.Uri

sealed class Screen(val route: String) {
    data object Home : Screen("home")
    data object Lessons : Screen("lessons")
    data object Engines : Screen("engines")
    data object Profile : Screen("profile")
    data object LessonDetail : Screen("lesson/{lessonId}") {
        fun createRoute(id: Int) = "lesson/$id"
    }
    data object Practice : Screen("practice/{lessonId}") {
        fun createRoute(id: Int) = "practice/$id"
    }
    data object Playground : Screen("playground?query={query}") {
        fun createRoute(query: String = "") = "playground?query=${Uri.encode(query)}"
    }
    data object Examples : Screen("examples")
}

val bottomNavScreens = listOf(Screen.Home, Screen.Lessons, Screen.Engines, Screen.Profile)
