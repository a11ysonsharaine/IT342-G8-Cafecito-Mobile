package com.cafecito.auth.register

import com.cafecito.data.api.RetrofitClient
import com.cafecito.data.models.RegisterRequest
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class RegisterModel {

    suspend fun register(
        email: String,
        password: String,
        name: String,
        phoneNumber: String? = null
    ): Result<Map<String, Any>> =
        withContext(Dispatchers.IO) {
            try {
                val request = RegisterRequest(email, password, name, phoneNumber)
                val response = RetrofitClient.authApi.register(request)

                if (response.isSuccessful && response.body() != null) {
                    Result.success(response.body()!!)
                } else {
                    Result.failure(Exception("Registration failed: ${response.message()}"))
                }
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
}