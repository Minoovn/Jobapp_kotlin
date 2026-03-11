package com.example.jobapp.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun AppNavGraph(modifier: Modifier = Modifier) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "login",
        modifier = modifier
    ) {
        composable("login") {
            LoginScreen(navController)
        }

        composable("register") {
            RegisterScreen(navController)
        }

        composable("jobs") {
            JobScreen(navController)
        }

        composable("detail/{jobId}") { backStackEntry ->
            JobDetailScreen(
                jobId = backStackEntry.arguments?.getString("jobId")
            )
        }

        composable("info") {
            InfoScreen(navController)
        }
    }
}