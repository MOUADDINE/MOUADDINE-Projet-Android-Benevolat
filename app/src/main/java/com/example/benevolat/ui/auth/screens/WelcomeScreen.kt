package com.example.benevolat.ui.auth.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.benevolat.navigation.Screen
import com.example.benevolat.ui.components.AppButton

@Composable
fun WelcomeScreen(navController: NavController) {
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Changez le monde,", style = MaterialTheme.typography.headlineLarge)
        Text("un geste à la fois.", style = MaterialTheme.typography.headlineLarge, color = MaterialTheme.colorScheme.primary)
        Spacer(modifier = Modifier.height(48.dp))

        AppButton(text = "Se Connecter", onClick = { navController.navigate(Screen.Login.route) })
        Spacer(modifier = Modifier.height(16.dp))
        AppButton(
            text = "Créer un compte",
            onClick = { navController.navigate(Screen.RoleSelection.route) },
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary)
        )
    }
}