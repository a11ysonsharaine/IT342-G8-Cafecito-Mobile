package com.cafecito.product

import com.cafecito.data.api.RetrofitClient
import com.cafecito.data.model.Product

class ProductModel {

    suspend fun getProductById(productId: Int): Result<Product> {
        return try {
            val response = RetrofitClient.api.getProductById(productId)
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception("Product not found"))
            }
        } catch (e: Exception) {
            Result.failure(Exception("Network error: ${e.message}"))
        }
    }

    suspend fun addToCart(productId: Int, quantity: Int): Result<String> {
        return try {
            val response = RetrofitClient.api.addToCart(productId, quantity)
            if (response.isSuccessful) {
                Result.success("Product added to cart successfully")
            } else {
                Result.failure(Exception("Failed to add to cart"))
            }
        } catch (e: Exception) {
            Result.failure(Exception("Network error: ${e.message}"))
        }
    }
}