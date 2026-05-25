package com.sqlingo.presentation.navigation

import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.sp
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.sqlingo.R
import com.sqlingo.presentation.ui.engines.EnginesScreen
import com.sqlingo.presentation.ui.examples.SqlExamplesScreen
import com.sqlingo.presentation.ui.home.HomeScreen
import com.sqlingo.presentation.ui.lesson.LessonScreen
import com.sqlingo.presentation.ui.lessons.LessonsScreen
import com.sqlingo.presentation.ui.playground.PlaygroundScreen
import com.sqlingo.presentation.ui.practice.PracticeScreen
import com.sqlingo.presentation.ui.profile.ProfileScreen

@Composable
fun NavGraph() {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    val showBottomBar = currentRoute in listOf(
        Screen.Home.route, Screen.Lessons.route,
        Screen.Engines.route, Screen.Profile.route
    )

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                SqlingoBottomBar(
                    currentRoute = currentRoute,
                    onNavigate = { screen ->
                        navController.navigate(screen.route) {
                            popUpTo(navController.graph.findStartDestination().id) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                )
            }
        }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Home.route,
            modifier = Modifier.padding(padding)
        ) {
            composable(Screen.Home.route) {
                HomeScreen(
                    onLessonClick = { lessonId ->
                        navController.navigate(Screen.LessonDetail.createRoute(lessonId))
                    },
                    onContinueLearning = {
                        navController.navigate(Screen.Lessons.route) {
                            popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    },
                    onOpenPlayground = {
                        navController.navigate(Screen.Playground.createRoute())
                    },
                    onOpenExamples = {
                        navController.navigate(Screen.Examples.route)
                    }
                )
            }
            composable(Screen.Lessons.route) {
                LessonsScreen(
                    onLessonClick = { lessonId ->
                        navController.navigate(Screen.LessonDetail.createRoute(lessonId))
                    }
                )
            }
            composable(Screen.Engines.route) { EnginesScreen() }
            composable(Screen.Profile.route) { ProfileScreen() }
            composable(
                route = Screen.LessonDetail.route,
                arguments = listOf(navArgument("lessonId") { type = NavType.IntType })
            ) { back ->
                val lessonId = back.arguments?.getInt("lessonId") ?: return@composable
                LessonScreen(
                    lessonId = lessonId,
                    onStartPractice = { navController.navigate(Screen.Practice.createRoute(lessonId)) },
                    onBack = { navController.popBackStack() }
                )
            }
            composable(
                route = Screen.Practice.route,
                arguments = listOf(navArgument("lessonId") { type = NavType.IntType })
            ) { back ->
                val lessonId = back.arguments?.getInt("lessonId") ?: return@composable
                PracticeScreen(
                    lessonId = lessonId,
                    onBack = { navController.popBackStack() },
                    onCompleted = { navController.popBackStack(Screen.Home.route, inclusive = false) }
                )
            }
            composable(
                route = Screen.Playground.route,
                arguments = listOf(navArgument("query") {
                    type = NavType.StringType
                    defaultValue = ""
                    nullable = true
                })
            ) {
                PlaygroundScreen(onBack = { navController.popBackStack() })
            }
            composable(Screen.Examples.route) {
                SqlExamplesScreen(
                    onRunExample = { query ->
                        navController.navigate(Screen.Playground.createRoute(query))
                    },
                    onBack = { navController.popBackStack() }
                )
            }
        }
    }
}

@Composable
private fun SqlingoBottomBar(
    currentRoute: String?,
    onNavigate: (Screen) -> Unit
) {
    NavigationBar {
        NavBarItem(
            screen = Screen.Home,
            label = "Inicio",
            iconRes = R.drawable.ic_nav_home,
            selected = currentRoute == Screen.Home.route,
            onClick = { onNavigate(Screen.Home) }
        )
        NavBarItem(
            screen = Screen.Lessons,
            label = "Aprender",
            iconRes = R.drawable.ic_nav_lessons,
            selected = currentRoute == Screen.Lessons.route,
            onClick = { onNavigate(Screen.Lessons) }
        )
        NavBarItem(
            screen = Screen.Engines,
            label = "Motores",
            iconRes = R.drawable.ic_nav_engines,
            selected = currentRoute == Screen.Engines.route,
            onClick = { onNavigate(Screen.Engines) }
        )
        NavBarItem(
            screen = Screen.Profile,
            label = "Yo",
            iconRes = R.drawable.ic_nav_profile,
            selected = currentRoute == Screen.Profile.route,
            onClick = { onNavigate(Screen.Profile) }
        )
    }
}

@Composable
private fun RowScope.NavBarItem(
    screen: Screen,
    label: String,
    iconRes: Int,
    selected: Boolean,
    onClick: () -> Unit
) {
    NavigationBarItem(
        selected = selected,
        onClick = onClick,
        icon = { Icon(painterResource(iconRes), contentDescription = label) },
        label = { Text(label, fontSize = 10.sp) }
    )
}
