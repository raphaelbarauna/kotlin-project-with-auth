package com.taskmanager.controller

import com.taskmanager.dto.AuthResponse
import com.taskmanager.dto.UserLoginRequest
import com.taskmanager.dto.UserRegistrationRequest
import com.taskmanager.dto.UserResponse
import com.taskmanager.security.JwtTokenProvider
import com.taskmanager.security.UserPrincipal
import com.taskmanager.service.UserService
import org.springframework.http.ResponseEntity
import org.springframework.security.authentication.AuthenticationManager
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/auth")
class AuthController(
    private val authenticationManager: AuthenticationManager,
    private val userService: UserService,
    private val tokenProvider: JwtTokenProvider
) {

    @PostMapping("/register")
    fun registerUser(@RequestBody request: UserRegistrationRequest): ResponseEntity<UserResponse> {
        val user = userService.registerUser(request)
        return ResponseEntity.ok(user)
    }

    @PostMapping("/login")
    fun authenticateUser(@RequestBody request: UserLoginRequest): ResponseEntity<AuthResponse> {
        val authentication = authenticationManager.authenticate(
            UsernamePasswordAuthenticationToken(request.email, request.password)
        )

        SecurityContextHolder.getContext().authentication = authentication

        val jwt = tokenProvider.generateToken(authentication)
        val userPrincipal = authentication.principal as UserPrincipal

        val response = AuthResponse(
            token = jwt,
            user = UserResponse(
                id = userPrincipal.id,
                email = userPrincipal.username,
                name = userService.getUserById(userPrincipal.id).name
            )
        )

        return ResponseEntity.ok(response)
    }
} 