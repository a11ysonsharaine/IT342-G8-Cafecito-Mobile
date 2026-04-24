package com.cafecito.product

import com.cafecito.data.model.Product

interface ProductContract {

    interface View {
        fun showLoading()
        fun hideLoading()
        fun showProduct(product: Product)
        fun showError(message: String)
        fun showAddToCartSuccess()
        fun closeActivity()
    }

    interface Presenter {
        fun loadProduct(productId: Int)
        fun addToCart(productId: Int, quantity: Int)
        fun onDestroy()
    }
}