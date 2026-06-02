package com.example.benevolat.ui.auth

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.benevolat.data.model.User
import com.example.benevolat.data.repository.AuthRepository
import com.example.benevolat.data.repository.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val repository: AuthRepository
) : ViewModel() {

    private val _authState = mutableStateOf<Resource<User>?>(null)
    val authState: State<Resource<User>?> = _authState

    private val _roleSelected = mutableStateOf("BENEVOLE")
    val roleSelected: State<String> = _roleSelected

    fun setRole(role: String) { _roleSelected.value = role }

    fun login(email: String, password: String) {
        viewModelScope.launch {
            repository.loginWithEmail(email, password).collect { _authState.value = it }
        }
    }

    fun register(email: String, password: String, name: String) {
        viewModelScope.launch {
            repository.registerWithEmail(email, password, name, _roleSelected.value).collect { _authState.value = it }
        }
    }

    fun resetPassword(email: String) {
        viewModelScope.launch {
            repository.sendPasswordResetEmail(email).collect { /* Gérer l'état de reset si besoin */ }
        }
    }

    fun logout() {
        repository.logout()
        _authState.value = null
    }
    // Dans AuthViewModel.kt
    fun loginWithGoogle(idToken: String) {
        viewModelScope.launch {
            repository.loginWithGoogle(idToken).collect { _authState.value = it }
        }
    }

    fun loginWithFacebook(token: String) {
        viewModelScope.launch {
            repository.loginWithFacebook(token).collect { _authState.value = it }
        }
    }
}