package com.cafecito.dashboard

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.cancel
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.util.Calendar

class DashboardPresenter(
    private val view: DashboardContract.View,
    private val model: DashboardModel
) : DashboardContract.Presenter {

    private val scope = CoroutineScope(Dispatchers.Main)

    override fun loadDashboard() {
        view.updateGreeting(getGreeting())
        view.showLoading()

        scope.launch {
            // Load Featured Products
            val featuredResult = withContext(Dispatchers.IO) {
                model.getFeaturedProducts()
            }

            featuredResult
                .onSuccess { products ->
                    view.showFeaturedProducts(products)
                }
                .onFailure { error ->
                    view.showError(error.message ?: "Failed to load featured products")
                }

            // Load All Products
            val allProductsResult = withContext(Dispatchers.IO) {
                model.getAllProducts()
            }

            view.hideLoading()

            allProductsResult
                .onSuccess { products ->
                    if (products.isEmpty()) {
                        view.showEmptyState()
                    } else {
                        view.hideEmptyState()
                        view.showAllProducts(products)
                    }
                }
                .onFailure { error ->
                    view.showError(error.message ?: "Failed to load products")
                }
        }
    }

    override fun loadProductsByCategory(categoryName: String) {
        if (categoryName == "All") {
            loadDashboard()
            return
        }

        view.showLoading()

        scope.launch {
            val result = withContext(Dispatchers.IO) {
                model.getProductsByCategory(categoryName)
            }

            view.hideLoading()

            result
                .onSuccess { products ->
                    if (products.isEmpty()) {
                        view.showEmptyState()
                    } else {
                        view.hideEmptyState()
                        view.showAllProducts(products)
                    }
                }
                .onFailure { error ->
                    view.showError(error.message ?: "Failed to load products")
                }
        }
    }

    override fun searchProducts(query: String) {
        if (query.isBlank()) {
            loadDashboard()
            return
        }

        scope.launch {
            val result = withContext(Dispatchers.IO) {
                model.getAllProducts()
            }

            result.onSuccess { products ->
                val filtered = products.filter {
                    it.name.contains(query, ignoreCase = true) ||
                            it.description?.contains(query, ignoreCase = true) == true
                }

                if (filtered.isEmpty()) {
                    view.showEmptyState()
                } else {
                    view.hideEmptyState()
                    view.showAllProducts(filtered)
                }
            }
                .onFailure { error ->
                    view.showError(error.message ?: "Search failed")
                }
        }
    }

    private fun getGreeting(): String {
        return when (Calendar.getInstance().get(Calendar.HOUR_OF_DAY)) {
            in 0..11 -> "Good Morning ☀️"
            in 12..17 -> "Good Afternoon ☕"
            else -> "Good Evening 🌙"
        }
    }

    override fun onDestroy() {
        scope.cancel()
    }
}