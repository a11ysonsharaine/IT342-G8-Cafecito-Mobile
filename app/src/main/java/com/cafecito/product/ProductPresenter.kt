package com.cafecito.product

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.cancel
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class ProductPresenter(
    private val view: ProductContract.View,
    private val model: ProductModel
) : ProductContract.Presenter {

    private val scope = CoroutineScope(Dispatchers.Main)

    override fun loadProduct(productId: Int) {
        view.showLoading()

        scope.launch {
            val result = withContext(Dispatchers.IO) {
                model.getProductById(productId)
            }

            view.hideLoading()

            result
                .onSuccess { product ->
                    view.showProduct(product)
                }
                .onFailure { error ->
                    view.showError(error.message ?: "Failed to load product")
                }
        }
    }

    override fun addToCart(productId: Int, quantity: Int) {
        view.showLoading()

        scope.launch {
            val result = withContext(Dispatchers.IO) {
                model.addToCart(productId, quantity)
            }

            view.hideLoading()

            result
                .onSuccess { _ ->
                    view.showAddToCartSuccess()
                    // Close after 1.5 seconds
                    scope.launch {
                        kotlinx.coroutines.delay(1500)
                        view.closeActivity()
                    }
                }
                .onFailure { error ->
                    view.showError(error.message ?: "Failed to add to cart")
                }
        }
    }

    override fun onDestroy() {
        scope.cancel()
    }
}