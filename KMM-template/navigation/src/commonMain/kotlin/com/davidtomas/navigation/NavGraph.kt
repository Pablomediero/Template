package com.davidtomas.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.davidtomas.common.navigation.Screen
import com.davidtomas.feature.auth.presentation.AuthRoot

@Composable
fun SetupNavGraph(startDestination: Screen = Screen.Auth) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable<Screen.Auth> {
            AuthRoot(
                navigateToList = {
                    navController.navigate(Screen.Auth)
                }
            )
        }
    }
}