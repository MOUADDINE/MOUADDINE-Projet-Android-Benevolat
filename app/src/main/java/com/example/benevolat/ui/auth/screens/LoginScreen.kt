package com.example.benevolat.ui.auth.screens

import android.app.Activity
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.benevolat.data.repository.Resource
import com.example.benevolat.di.AppModuleEntryPoint
import com.example.benevolat.navigation.Screen
import com.example.benevolat.ui.auth.AuthViewModel
import com.example.benevolat.ui.components.AppButton
import com.example.benevolat.ui.components.AppTextField
import com.facebook.CallbackManager
import com.facebook.FacebookCallback
import com.facebook.FacebookException
import com.facebook.login.LoginManager
import com.facebook.login.LoginResult
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.common.api.ApiException
import dagger.hilt.android.EntryPointAccessors

@Composable
fun LoginScreen(
    navController: NavController,
    viewModel: AuthViewModel = hiltViewModel()
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    val authState = viewModel.authState.value
    val context = LocalContext.current

    // Injection sécurisée du client Google via Hilt
    val entryPoint = EntryPointAccessors.fromApplication(
        context.applicationContext,
        AppModuleEntryPoint::class.java
    )
    val googleSignInClient = entryPoint.getGoogleSignInClient()

    // --- LOGIQUE GOOGLE ---
    val googleLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult()
    ) { result ->
        val task = GoogleSignIn.getSignedInAccountFromIntent(result.data)
        try {
            val account = task.getResult(ApiException::class.java)
            account?.idToken?.let { viewModel.loginWithGoogle(it) }
        } catch (e: ApiException) {
            Toast.makeText(context, "Erreur Google: ${e.statusCode}", Toast.LENGTH_SHORT).show()
        }
    }

    // --- LOGIQUE FACEBOOK ---
    val callbackManager = remember { CallbackManager.Factory.create() }

    DisposableEffect(Unit) {
        LoginManager.getInstance().registerCallback(callbackManager, object : FacebookCallback<LoginResult> {
            override fun onSuccess(result: LoginResult) {
                viewModel.loginWithFacebook(result.accessToken.token)
            }
            override fun onCancel() {}
            override fun onError(error: FacebookException) {
                Toast.makeText(context, "Erreur Facebook: ${error.message}", Toast.LENGTH_SHORT).show()
            }
        })
        onDispose { }
    }

    LaunchedEffect(authState) {
        if (authState is Resource.Success) {
            navController.navigate(Screen.Home.route) {
                popUpTo(Screen.Login.route) { inclusive = true }
            }
        }
    }

    Column(modifier = Modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.Center) {
        Text("Ravi de vous revoir", style = MaterialTheme.typography.headlineLarge)
        Spacer(modifier = Modifier.height(32.dp))

        AppTextField(value = email, onValueChange = { email = it }, label = "Email", leadingIcon = Icons.Default.Email)
        Spacer(modifier = Modifier.height(16.dp))
        AppTextField(value = password, onValueChange = { password = it }, label = "Mot de passe", leadingIcon = Icons.Default.Lock, isPassword = true)

        Spacer(modifier = Modifier.height(24.dp))
        AppButton(text = "Connexion", isLoading = authState is Resource.Loading, onClick = { viewModel.login(email, password) })

        Spacer(modifier = Modifier.height(16.dp))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
            Button(onClick = { googleLauncher.launch(googleSignInClient.signInIntent) }) { Text("Google") }
            // Nouvelle ligne corrigée
            Button(onClick = {
                LoginManager.getInstance().logInWithReadPermissions(context as Activity, listOf("public_profile"))
            }) { Text("Facebook") }
        }
    }
}