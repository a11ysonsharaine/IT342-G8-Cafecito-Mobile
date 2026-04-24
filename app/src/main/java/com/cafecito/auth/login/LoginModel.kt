package com.cafecito.auth.login

import android.util.Log
import com.cafecito.data.api.RetrofitClient
import com.cafecito.data.models.LoginRequest
import com.cafecito.data.models.TokenResponse
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class LoginModel {

    suspend fun login(email: String, password: String): Result<TokenResponse> =
        withContext(Dispatchers.IO) {
            try {
                Log.d("LoginModel", "Attempting login with email: $email")

                val request = LoginRequest(email, password)
                val response = RetrofitClient.authApi.login(request)

                Log.d("LoginModel", "Response code: ${response.code()}")
                Log.d("LoginModel", "Response body: ${response.body()}")
                Log.d("LoginModel", "Response error: ${response.errorBody()?.string()}")

                if (response.isSuccessful && response.body() != null) {
                    Log.d("LoginModel", "Login successful")
                    Result.success(response.body()!!)
                } else {
                    val errorMsg = "Login failed: ${response.message()}"
                    Log.e("LoginModel", errorMsg)
                    Result.failure(Exception(errorMsg))
                }
            } catch (e: Exception) {
                Log.e("LoginModel", "Exception during login", e)
                Result.failure(e)
            }
        }
}