package com.cafecito.product

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.graphics.drawable.DrawableCompat
import com.bumptech.glide.Glide
import com.cafecito.R
import com.cafecito.data.model.Product
import com.cafecito.databinding.ActivityProductBinding
import com.google.android.material.snackbar.Snackbar

class ProductActivity : AppCompatActivity(), ProductContract.View {

    private lateinit var binding: ActivityProductBinding
    private lateinit var presenter: ProductPresenter
    private var currentQuantity = 1

    companion object {
        const val PRODUCT_ID = "product_id"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProductBinding.inflate(layoutInflater)
        setContentView(binding.root)

        presenter = ProductPresenter(this, ProductModel())

        setupToolbar()
        setupClickListeners()

        val productId = intent.getIntExtra(PRODUCT_ID, 0)
        if (productId > 0) {
            presenter.loadProduct(productId)
        } else {
            showError("Invalid product ID")
        }
    }

    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.apply {
            title = ""
            setDisplayHomeAsUpEnabled(true)
            setDisplayShowHomeEnabled(true)
        }

        binding.toolbar.setBackgroundColor(ContextCompat.getColor(this, R.color.cream))

        // Tint navigation icon using DrawableCompat
        binding.toolbar.navigationIcon?.let {
            DrawableCompat.setTint(it, ContextCompat.getColor(this, R.color.deep_brown))
        }

        binding.toolbar.setNavigationOnClickListener {
            finish()
        }
    }

    private fun setupClickListeners() {
        // Increase Quantity
        binding.btnIncreaseQuantity.setOnClickListener {
            if (currentQuantity < 99) {
                currentQuantity++
                updateQuantityDisplay()
            }
        }

        // Decrease Quantity
        binding.btnDecreaseQuantity.setOnClickListener {
            if (currentQuantity > 1) {
                currentQuantity--
                updateQuantityDisplay()
            }
        }

        // Add to Cart
        binding.btnAddToCart.setOnClickListener {
            val productId = intent.getIntExtra(PRODUCT_ID, 0)
            presenter.addToCart(productId, currentQuantity)
        }

        // Add to Favorites
        binding.btnAddToFavorites.setOnClickListener {
            toggleFavorite()
        }
    }

    private fun updateQuantityDisplay() {
        binding.tvQuantity.text = currentQuantity.toString()
    }

    private fun toggleFavorite() {
        val heartIcon = if (binding.btnAddToFavorites.text == "♡") "♥" else "♡"
        binding.btnAddToFavorites.text = heartIcon
    }

    override fun showLoading() {
        binding.progressBar.visibility = View.VISIBLE
        binding.scrollView.visibility = View.GONE
    }

    override fun hideLoading() {
        binding.progressBar.visibility = View.GONE
        binding.scrollView.visibility = View.VISIBLE
    }

    override fun showProduct(product: Product) {
        // Product Image
        Glide.with(this)
            .load(product.image)
            .placeholder(R.drawable.placeholder_product)
            .error(R.drawable.placeholder_product)
            .centerCrop()
            .into(binding.ivProductImage)

        // Product Name
        binding.tvProductName.text = product.name

        // Product Category
        binding.tvCategory.text = product.category

        // Product Price
        binding.tvPrice.text = product.getPriceFormatted()

        // Product Description
        binding.tvDescription.text = product.description ?: "No description available"

        // Reset quantity
        currentQuantity = 1
        updateQuantityDisplay()
    }

    override fun showError(message: String) {
        hideLoading()
        Snackbar.make(binding.root, message, Snackbar.LENGTH_LONG)
            .setBackgroundTint(ContextCompat.getColor(this, R.color.error_red))
            .show()
    }

    override fun showAddToCartSuccess() {
        Snackbar.make(binding.root, "Added to cart!", Snackbar.LENGTH_SHORT)
            .setBackgroundTint(ContextCompat.getColor(this, R.color.success_green))
            .show()
    }

    override fun closeActivity() {
        finish()
    }

    override fun onDestroy() {
        super.onDestroy()
        presenter.onDestroy()
    }
}