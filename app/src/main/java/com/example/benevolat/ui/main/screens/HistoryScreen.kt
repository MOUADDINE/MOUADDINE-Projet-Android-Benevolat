package com.example.benevolat.ui.main.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun HistoryScreen(navController: NavController) {
    Scaffold { padding ->
        LazyColumn(modifier = Modifier.padding(padding).padding(16.dp)) {
            items(4) { index ->
                ListItem(
                    headlineContent = { Text("Mission accomplie avec succès #$index") },
                    supportingContent = { Text("Date : 2026-05-28") }
                )
                HorizontalDivider()
            }
        }
    }
}