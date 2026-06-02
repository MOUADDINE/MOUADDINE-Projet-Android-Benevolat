package com.example.benevolat.data.model

data class User(
    val uid: String = "",
    val email: String = "",
    val name: String = "",
    val role: String = "" // "BENEVOLE" ou "ORGANISATEUR"
)