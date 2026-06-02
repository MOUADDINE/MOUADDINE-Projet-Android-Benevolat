package com.example.benevolat.ui.main.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Title
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.benevolat.ui.components.AppButton
import com.example.benevolat.ui.components.AppTextField

@Composable
fun AddMissionScreen(navController: NavController) {
    Scaffold { padding ->
        Column(modifier = Modifier.padding(padding).padding(24.dp)) {
            Text("Publier une Mission", style = MaterialTheme.typography.headlineLarge)
            Spacer(modifier = Modifier.height(24.dp))
            AppTextField(value = "", onValueChange = {}, label = "Titre de la mission", leadingIcon = Icons.Default.Title)
            Spacer(modifier = Modifier.height(16.dp))
            OutlinedTextField(value = "", onValueChange = {}, label = { Text("Description") }, modifier = Modifier.fillMaxWidth().height(150.dp))
            Spacer(modifier = Modifier.height(24.dp))
            AppButton(text = "Publier", onClick = { navController.popBackStack() })
        }
    }
}