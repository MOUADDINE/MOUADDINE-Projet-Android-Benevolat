package com.example.benevolat.ui.auth.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.benevolat.data.repository.Resource
import com.example.benevolat.navigation.Screen
import com.example.benevolat.ui.auth.AuthViewModel
import com.example.benevolat.ui.components.AppButton
import com.example.benevolat.ui.components.AppTextField

@Composable
fun RegisterScreen(navController: NavController, viewModel: AuthViewModel) {
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    val authState = viewModel.authState.value

    LaunchedEffect(authState) {
        if (authState is Resource.Success) {
            navController.navigate(Screen.Home.route)
        }
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text("Créer votre compte", style = MaterialTheme.typography.headlineLarge)
        Text("Rôle : ${viewModel.roleSelected.value}", color = MaterialTheme.colorScheme.primary)
        Spacer(modifier = Modifier.height(24.dp))

        AppTextField(value = name, onValueChange = { name = it }, label = "Nom complet", leadingIcon = Icons.Default.Person)
        Spacer(modifier = Modifier.height(16.dp))
        AppTextField(value = email, onValueChange = { email = it }, label = "Email", leadingIcon = Icons.Default.Email)
        Spacer(modifier = Modifier.height(16.dp))
        AppTextField(value = password, onValueChange = { password = it }, label = "Mot de passe", leadingIcon = Icons.Default.Lock, isPassword = true)

        Spacer(modifier = Modifier.height(32.dp))
        AppButton(
            text = "S'inscrire",
            isLoading = authState is Resource.Loading,
            onClick = { viewModel.register(email, password, name) }
        )
    }
}