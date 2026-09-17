package com.stanleymesa.chirp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import com.stanleymesa.auth.presentation.navigation.AuthGraphRoutes
import com.stanleymesa.auth.presentation.navigation.authGraph
import com.stanleymesa.chat.presentation.navigation.ChatGraphRoutes
import com.stanleymesa.chat.presentation.navigation.chatGraph

@Composable
fun NavigationRoot(
    navController: NavHostController,
    startDestination: Any,
) {
    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        authGraph(
            navController = navController,
            onLoginSuccess = {
                navController.navigate(ChatGraphRoutes.ChatList) {
                    popUpTo<AuthGraphRoutes.Graph> {
                        inclusive = true
                    }
                }
            }
        )

        chatGraph(
            navController = navController
        )
    }
}