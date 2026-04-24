package com.cafecito.data.service

import android.content.Context
import android.content.SharedPreferences
import com.cafecito.data.api.AuthApi
import com.cafecito.data.api.RetrofitClient
import com.cafecito.data.models.LoginRequest
import com.cafecito.data.models.RegisterRequest
import com.cafecito.data.models.TokenResponse
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class AuthService(context: Context) {

    private val authApi: AuthApi = RetrofitClient.authApi
    private val sharedPreferences: SharedPreferences =
        context.getSharedPreferences("cafecito_auth", Context.MODE_PRIVATE)

    companion object {
        private const val TOKEN_KEY = "auth_token"
        private const val USER_ID_KEY = "user_id"
        private const val USER_EMAIL_KEY = "user_email"
        private const val USER_NAME_KEY = "user_name"
    }

    suspend fun login(email: String, password: String): Result<TokenResponse> =
        withContext(Dispatchers.IO) {
            try {
                val request = LoginRequest(email, password)
                val response = authApi.login(request)

                if (response.isSuccessful && response.body() != null) {
                    val tokenResponse = response.body()!!
                    saveToken(tokenResponse)
                    Result.success(tokenResponse)
                } else {
                    Result.failure(Exception("Login failed: ${response.message()}"))
                }
            } catch (e: Exception) {
                Result.failure(e)
            }
        }

    suspend fun register(
        email: String,
        password: String,
        name: String,
        phoneNumber: String? = null
    ): Result<Map<String, String>> =
        withContext(Dispatchers.IO) {
            try {
                val request = RegisterRequest(email, password, name, phoneNumber)
                val response = authApi.register(request)

                if (response.isSuccessful && response.body() != null) {
                    val apiResponse = response.body()!!
                    if (apiResponse.containsKey("success") && apiResponse["success"] == true) {
                        @Suppress("UNCHECKED_CAST")
                        Result.success(apiResponse["data"] as? Map<String, String> ?: emptyMap())
                    } else {
                        Result.failure(Exception(apiResponse["message"]?.toString() ?: "Registration failed"))
                    }
                } else {
                    Result.failure(Exception("Registration failed: ${response.message()}"))
                }
            } catch (e: Exception) {
                Result.failure(e)
            }
        }

    private fun saveToken(tokenResponse: TokenResponse) {
        sharedPreferences.edit().apply {
            putString(TOKEN_KEY, tokenResponse.token)
            putString(USER_ID_KEY, tokenResponse.id ?: "")  // ✅ Already a String now
            putString(USER_EMAIL_KEY, tokenResponse.email)
            putString(USER_NAME_KEY, tokenResponse.name)
            apply()
        }
    }

    fun getToken(): String? = sharedPreferences.getString(TOKEN_KEY, null)

    fun getUserId(): String? = sharedPreferences.getString(USER_ID_KEY, null)

    fun getUserEmail(): String? = sharedPreferences.getString(USER_EMAIL_KEY, null)

    fun getUserName(): String? = sharedPreferences.getString(USER_NAME_KEY, null)

    fun isLoggedIn(): Boolean = getToken() != null

    fun logout() {
        sharedPreferences.edit().clear().apply()
    }
}