package com.cafecito.dashboard

import com.cafecito.data.api.RetrofitClient
import com.cafecito.data.model.Product

class DashboardModel {

    suspend fun getFeaturedProducts(): Result<List<Product>> {
        return try {
            val response = RetrofitClient.api.getFeaturedProducts()
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body() ?: emptyList())
            } else {
                Result.failure(Exception("Failed to load featured products"))
            }
        } catch (e: Exception) {
            Result.failure(Exception("Network error: ${e.message}"))
        }
    }

    suspend fun getAllProducts(): Result<List<Product>> {
        return try {
            val response = RetrofitClient.api.getAllProducts()
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body() ?: emptyList())
            } else {
                Result.failure(Exception("Failed to load products"))
            }
        } catch (e: Exception) {
            Result.failure(Exception("Network error: ${e.message}"))
        }
    }

    suspend fun getProductsByCategory(categoryName: String): Result<List<Product>> {
        return try {
            val response = RetrofitClient.api.getProductsByCategory(categoryName)
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body() ?: emptyList())
            } else {
                Result.failure(Exception("No products found in this category"))
            }
        } catch (e: Exception) {
            Result.failure(Exception("Network error: ${e.message}"))
        }
    }
}