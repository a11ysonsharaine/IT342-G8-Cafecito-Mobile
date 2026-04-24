package com.cafecito.data.api

import com.cafecito.data.model.Product
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiService {
    @GET("/api/products/featured")
    suspend fun getFeaturedProducts(): Response<List<Product>>

    @GET("/api/products")
    suspend fun getAllProducts(): Response<List<Product>>

    @GET("/api/products/category/{categoryName}")
    suspend fun getProductsByCategory(@Path("categoryName") categoryName: String): Response<List<Product>>

    @GET("/api/products/{productId}")
    suspend fun getProductById(@Path("productId") productId: Int): Response<Product>

    @POST("/api/cart/add")
    suspend fun addToCart(
        @Query("productId") productId: Int,
        @Query("quantity") quantity: Int
    ): Response<String>
}