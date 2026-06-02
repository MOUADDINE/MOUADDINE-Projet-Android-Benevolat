package com.example.benevolat.navigation

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.benevolat.ui.auth.AuthViewModel
import com.example.benevolat.ui.auth.screens.*
import com.example.benevolat.ui.main.screens.*

@Composable
fun NavGraph(navController: NavHostController) {
    val authViewModel: AuthViewModel = hiltViewModel()

    NavHost(navController = navController, startDestination = Screen.Splash.route) {
        composable(Screen.Splash.route) { SplashScreen(navController) }
        composable(Screen.Welcome.route) { WelcomeScreen(navController) }
        composable(Screen.RoleSelection.route) { RoleSelectionScreen(navController, authViewModel) }
        composable(Screen.Login.route) { LoginScreen(navController, authViewModel) }
        composable(Screen.Register.route) { RegisterScreen(navController, authViewModel) }
        composable(Screen.ForgotPassword.route) { ForgotPasswordScreen(navController, authViewModel) }

        // Main Screens App (Mocked data)
        composable(Screen.Home.route) { HomeScreen(navController) }
        composable(Screen.MissionDetails.route) { MissionDetailsScreen(navController) }
        composable(Screen.AddMission.route) { AddMissionScreen(navController) }
        composable(Screen.Profile.route) { ProfileScreen(navController, authViewModel) }
        composable(Screen.Notifications.route) { NotificationsScreen(navController) }
        composable(Screen.History.route) { HistoryScreen(navController) }
        composable(Screen.Search.route) { SearchScreen(navController) }
    }
}