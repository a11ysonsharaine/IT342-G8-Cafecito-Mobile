package com.cafecito.data.model

import com.google.gson.annotations.SerializedName

data class Product(
    @SerializedName("id")
    val id: Int,

    @SerializedName("name")
    val name: String,

    @SerializedName("description")
    val description: String? = null,

    @SerializedName("priceCents")
    val priceCents: Long,

    @SerializedName("image")
    val image: String,

    @SerializedName("category")
    val category: String,

    @SerializedName("featured")
    val featured: Boolean = false,

    @SerializedName("createdAt")
    val createdAt: String? = null,

    @SerializedName("updatedAt")
    val updatedAt: String? = null
) {
    fun getPriceFormatted(): String {
        val pesos = priceCents / 100
        val cents = priceCents % 100
        return "₱${pesos}.${String.format("%02d", cents)}"
    }

    fun isAvailable(): Boolean = priceCents > 0
}