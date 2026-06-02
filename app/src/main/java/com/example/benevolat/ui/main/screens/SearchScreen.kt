package com.example.benevolat.ui.main.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.benevolat.ui.components.AppTextField

@Composable
fun SearchScreen(navController: NavController) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        AppTextField(value = "", onValueChange = {}, label = "Rechercher une cause, ville...", leadingIcon = Icons.Default.Search)
        Spacer(modifier = Modifier.height(16.dp))
        Text("Résultats récents", style = MaterialTheme.typography.titleLarge)
    }
}