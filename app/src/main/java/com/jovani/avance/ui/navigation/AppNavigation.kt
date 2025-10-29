package com.jovani.avance.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.jovani.avance.ui.screen.MainScreen
import com.jovani.avance.ui.screen.NoteDetailScreen
import com.jovani.avance.ui.viewmodel.NoteViewModel

@Composable
fun AppNavigation(viewModel: NoteViewModel) {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "main") {
        composable("main") { 
            MainScreen(viewModel = viewModel, navController = navController)
        }
        composable(
            "note_detail/{noteId}",
            arguments = listOf(navArgument("noteId") { type = NavType.LongType })
        ) { backStackEntry ->
            val noteId = backStackEntry.arguments?.getLong("noteId") ?: -1L
            NoteDetailScreen(
                noteId = noteId,
                viewModel = viewModel,
                navController = navController
            )
        }
    }
}
