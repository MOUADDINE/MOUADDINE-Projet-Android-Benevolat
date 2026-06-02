package com.example.benevolat.ui.auth.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.benevolat.ui.auth.AuthViewModel
import com.example.benevolat.ui.components.AppButton
import com.example.benevolat.ui.components.AppTextField

@Composable
fun ForgotPasswordScreen(navController: NavController, viewModel: AuthViewModel) {
    var email by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text("Réinitialisation", style = MaterialTheme.typography.headlineLarge)
        Spacer(modifier = Modifier.height(16.dp))
        AppTextField(value = email, onValueChange = { email = it }, label = "Votre Email", leadingIcon = Icons.Default.Email)
        Spacer(modifier = Modifier.height(24.dp))
        AppButton(text = "Envoyer le lien", onClick = {
            viewModel.resetPassword(email)
            navController.popBackStack()
        })
    }
}