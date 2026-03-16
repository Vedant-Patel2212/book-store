package com.example.onlinebookstore

data class User(
    val username: String,
    val password: String,
    val isAdmin: Boolean = false
)
