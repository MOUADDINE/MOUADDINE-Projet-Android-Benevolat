package com.example.benevolat.navigation

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Welcome : Screen("welcome")
    object Login : Screen("login")
    object Register : Screen("register")
    object ForgotPassword : Screen("forgot_password")
    object RoleSelection : Screen("role_selection")
    object Home : Screen("home")
    object MissionDetails : Screen("mission_details")
    object AddMission : Screen("add_mission")
    object Profile : Screen("profile")
    object Notifications : Screen("notifications")
    object History : Screen("history")
    object Search : Screen("search")
}