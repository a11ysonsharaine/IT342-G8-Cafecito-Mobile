package com.cafecito.data.api

import com.cafecito.data.models.LoginRequest
import com.cafecito.data.models.RegisterRequest
import com.cafecito.data.models.TokenResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthApi {
    @POST("/api/auth/login")
    suspend fun login(@Body request: LoginRequest): Response<TokenResponse>

    @POST("/api/auth/register")
    suspend fun register(@Body request: RegisterRequest): Response<Map<String, Any>>
}