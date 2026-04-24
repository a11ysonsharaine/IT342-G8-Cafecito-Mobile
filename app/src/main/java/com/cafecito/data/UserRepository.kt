package com.cafecito.data

class UserRepository {

    fun login(email: String, password: String): Boolean {
        // Temporary placeholder - not used anymore
        // Real login is handled via RetrofitClient
        return email == "admin@gmail.com" && password == "123456"
    }
}