package com.example.benevolat.data.repository

import com.example.benevolat.data.model.User
import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    val currentUser: User?
    fun loginWithEmail(email: String, password: String): Flow<Resource<User>>
    fun registerWithEmail(email: String, password: String, name: String, role: String): Flow<Resource<User>>
    fun loginWithGoogle(idToken: String): Flow<Resource<User>>
    fun loginWithFacebook(token: String): Flow<Resource<User>>
    fun sendPasswordResetEmail(email: String): Flow<Resource<Unit>>
    fun logout()
}

sealed class Resource<out T> {
    object Loading : Resource<Nothing>()
    data class Success<out T>(val data: T) : Resource<T>()
    data class Failure(val exception: Exception) : Resource<Nothing>()
}