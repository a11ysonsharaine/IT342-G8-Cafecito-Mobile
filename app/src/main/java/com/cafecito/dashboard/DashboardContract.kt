package com.cafecito.dashboard

import com.cafecito.data.model.Product

interface DashboardContract {

    interface View {
        fun showLoading()
        fun hideLoading()
        fun showFeaturedProducts(products: List<Product>)
        fun showAllProducts(products: List<Product>)
        fun showEmptyState()
        fun hideEmptyState()
        fun showError(message: String)
        fun updateUserName(name: String)
        fun updateGreeting(greeting: String)
    }

    interface Presenter {
        fun loadDashboard()
        fun loadProductsByCategory(categoryName: String)
        fun searchProducts(query: String)
        fun onDestroy()
    }
}