package com.example.benevolat.ui.main.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.benevolat.ui.components.AppButton

@Composable
fun MissionDetailsScreen(navController: NavController) {
    Scaffold { padding ->
        Column(modifier = Modifier.padding(padding).padding(24.dp)) {
            Text("Distribution de Repas", style = MaterialTheme.typography.headlineLarge)
            Spacer(modifier = Modifier.height(8.dp))
            Text("Organisé par : Association Solidarité", color = MaterialTheme.colorScheme.secondary)
            Spacer(modifier = Modifier.height(16.dp))
            Text("Description détaillée de la mission de bénévolat. Cette section contient toutes les informations statiques demandées pour la maquette.")
            Spacer(modifier = Modifier.weight(1f))
            AppButton(text = "Rejoindre la mission", onClick = { /* Logique à venir */ })
        }
    }
}