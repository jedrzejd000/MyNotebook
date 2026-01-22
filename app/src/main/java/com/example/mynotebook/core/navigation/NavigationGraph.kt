package com.example.mynotebook.core.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.mynotebook.core.screen.NoteScreen
import com.example.mynotebook.core.screen.StartScreen
import org.koin.compose.koinInject


@Composable
fun NavigationGraph(
    navigator: Navigator = koinInject()
) {

    val navController = navigator.getNavController()

    if (navController != null) {
        NavHost(
            navController = navController,
            startDestination = NavigationScreenList.StartScreen.route
        ) {
            composable(NavigationScreenList.StartScreen.route) {
                StartScreen()
            }
            composable(
                route = "note/{noteId}",
                arguments = listOf(navArgument("noteId") {
                    type = NavType.IntType
                })
            ) { backStackEntry ->
                val noteId = backStackEntry.arguments?.getInt("noteId")
                if (noteId != null) {
                    NoteScreen(noteId = noteId)
                }
            }
        }
    }
}

enum class NavigationScreenList(
    val route: String
) {
    StartScreen("start"),
    NoteScreen("note");

    companion object {
//        fun fromRoute(route: String?): ShopNavigationScreens = when (route?.split("/", "?")?.first()) {
//            StartScreen.route -> StartScreen
//            null -> StartScreen
//            else -> throw IllegalArgumentException("Niepoprawna ścieżka nawigacji sklepu: $route")
//        }

    }
}