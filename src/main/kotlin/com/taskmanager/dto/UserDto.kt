package com.taskmanager.dto

data class UserRegistrationRequest(
    val email: String,
    val password: String,
    val name: String
)

data class UserLoginRequest(
    val email: String,
    val password: String
)

data class UserResponse(
    val id: Long,
    val email: String,
    val name: String
)

data class AuthResponse(
    val token: String,
    val user: UserResponse
) 