package com.example.benevolat.ui.auth.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Business
import androidx.compose.material.icons.filled.Group
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.benevolat.navigation.Screen
import com.example.benevolat.ui.auth.AuthViewModel
import com.example.benevolat.ui.components.AppButton

@Composable
fun RoleSelectionScreen(navController: NavController, viewModel: AuthViewModel) {
    val currentRole = viewModel.roleSelected.value

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Choisissez votre rôle", style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(32.dp))

        OutlinedButton(
            onClick = { viewModel.setRole("BENEVOLE") },
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier.fillMaxWidth().height(100.dp),
            border = BorderStroke(2.dp, if(currentRole == "BENEVOLE") MaterialTheme.colorScheme.primary else Color.LightGray)
        ) {
            Icon(Icons.Default.Group, contentDescription = null)
            Spacer(modifier = Modifier.width(16.dp))
            Text("Je suis un Bénévole")
        }

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedButton(
            onClick = { viewModel.setRole("ORGANISATEUR") },
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier.fillMaxWidth().height(100.dp),
            border = BorderStroke(2.dp, if(currentRole == "ORGANISATEUR") MaterialTheme.colorScheme.primary else Color.LightGray)
        ) {
            Icon(Icons.Default.Business, contentDescription = null)
            Spacer(modifier = Modifier.width(16.dp))
            Text("Je suis un Organisateur")
        }

        Spacer(modifier = Modifier.height(48.dp))
        AppButton(text = "Continuer", onClick = { navController.navigate(Screen.Register.route) })
    }
}