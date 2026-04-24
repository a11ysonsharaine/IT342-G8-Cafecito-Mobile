package com.cafecito.dashboard

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.Menu
import android.view.MenuItem
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.cafecito.R
import com.cafecito.data.model.Product
import com.cafecito.databinding.ActivityDashboardBinding
import com.cafecito.product.ProductActivity
import com.google.android.material.chip.Chip
import com.google.android.material.snackbar.Snackbar

class DashboardActivity : AppCompatActivity(), DashboardContract.View {

    private lateinit var binding: ActivityDashboardBinding
    private lateinit var presenter: DashboardPresenter

    private lateinit var featuredAdapter: ProductAdapter
    private lateinit var productsAdapter: ProductAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)

        presenter = DashboardPresenter(this, DashboardModel())

        setupToolbar()
        setupRecyclerViews()
        setupChipGroup()
        setupSearch()
        setupClickListeners()

        presenter.loadDashboard()
        loadUserData()
    }

    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.apply {
            title = ""
            setDisplayShowTitleEnabled(false)
        }

        // Fix toolbar background and text colors
        binding.toolbar.setBackgroundColor(ContextCompat.getColor(this, R.color.cream))
        binding.appBarLayout.setBackgroundColor(ContextCompat.getColor(this, R.color.cream))
        binding.appBarLayout.elevation = 0f

        // Set collapsing toolbar colors
        binding.collapsingToolbar.apply {
            setContentScrimColor(ContextCompat.getColor(this@DashboardActivity, R.color.cream))
            setStatusBarScrimColor(ContextCompat.getColor(this@DashboardActivity, R.color.cream))
        }
    }

    private fun setupRecyclerViews() {
        // Featured Products - Horizontal Scroll
        featuredAdapter = ProductAdapter { product ->
            navigateToProduct(product.id)
        }
        binding.rvFeaturedProducts.apply {
            layoutManager = LinearLayoutManager(
                this@DashboardActivity,
                LinearLayoutManager.HORIZONTAL,
                false
            )
            adapter = featuredAdapter
        }

        // All Products - Grid (2 columns)
        productsAdapter = ProductAdapter { product ->
            navigateToProduct(product.id)
        }
        binding.rvProducts.apply {
            layoutManager = GridLayoutManager(this@DashboardActivity, 2)
            adapter = productsAdapter
        }
    }

    private fun setupChipGroup() {
        binding.chipGroupCategories.setOnCheckedStateChangeListener { group, checkedIds ->
            if (checkedIds.isNotEmpty()) {
                val chip = group.findViewById<Chip>(checkedIds[0])
                val categoryName = chip?.text?.toString() ?: "All"
                presenter.loadProductsByCategory(categoryName)
            }
        }
    }

    private fun setupSearch() {
        binding.etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                presenter.searchProducts(s.toString().trim())
            }
        })
    }

    private fun setupClickListeners() {
        // View Cart Button
        binding.btnViewCart.setOnClickListener {
            navigateToCart()
        }

        // View All Featured Button
        binding.btnViewAllFeatured.setOnClickListener {
            binding.chipAll.isChecked = true
            presenter.loadDashboard()
        }

        // Hot Coffee Category Card
        binding.cardHotCoffee.setOnClickListener {
            binding.chipHotCoffee.isChecked = true
            presenter.loadProductsByCategory("Hot Coffee")
        }

        // Iced Coffee Category Card
        binding.cardIcedCoffee.setOnClickListener {
            binding.chipIcedCoffee.isChecked = true
            presenter.loadProductsByCategory("Iced Coffee")
        }
    }

    private fun loadUserData() {
        val prefs = getSharedPreferences("CafecitoPrefs", MODE_PRIVATE)
        val userName = prefs.getString("user_name", "Guest") ?: "Guest"
        val firstName = userName.split(" ").firstOrNull() ?: "Guest"
        updateUserName(firstName)
    }

    override fun showLoading() {
        binding.rvFeaturedProducts.visibility = View.GONE
        binding.rvProducts.visibility = View.GONE
    }

    override fun hideLoading() {
        binding.rvFeaturedProducts.visibility = View.VISIBLE
        binding.rvProducts.visibility = View.VISIBLE
    }

    override fun showFeaturedProducts(products: List<Product>) {
        featuredAdapter.submitList(products)
    }

    override fun showAllProducts(products: List<Product>) {
        productsAdapter.submitList(products)
    }

    override fun showEmptyState() {
        binding.layoutEmptyState.visibility = View.VISIBLE
        binding.rvProducts.visibility = View.GONE
    }

    override fun hideEmptyState() {
        binding.layoutEmptyState.visibility = View.GONE
        binding.rvProducts.visibility = View.VISIBLE
    }

    override fun showError(message: String) {
        Snackbar.make(binding.root, message, Snackbar.LENGTH_LONG)
            .setBackgroundTint(ContextCompat.getColor(this, R.color.error_red))
            .show()
    }

    override fun updateUserName(name: String) {
        binding.tvBannerTitle.text = "Welcome Back,\n$name!"
    }

    override fun updateGreeting(greeting: String) {
        binding.tvBannerEyebrow.text = greeting
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_toolbar, menu)

        // Tint menu icons to deep brown
        menu?.let {
            val cartItem = it.findItem(R.id.action_cart)
            val profileItem = it.findItem(R.id.menu_profile)

            cartItem?.icon?.setTint(ContextCompat.getColor(this, R.color.deep_brown))
            profileItem?.icon?.setTint(ContextCompat.getColor(this, R.color.deep_brown))
        }

        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_cart -> {
                navigateToCart()
                true
            }
            R.id.menu_profile -> {
                navigateToProfile()
                true
            }
            R.id.menu_logout -> {
                logout()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    private fun navigateToProduct(productId: Int) {
        val intent = Intent(this, ProductActivity::class.java)
        intent.putExtra(ProductActivity.PRODUCT_ID, productId)
        startActivity(intent)
    }

    private fun navigateToCart() {
        showMessage("Navigate to Cart")
        // TODO: startActivity(Intent(this, CartActivity::class.java))
    }

    private fun navigateToProfile() {
        showMessage("Navigate to Profile")
        // TODO: startActivity(Intent(this, ProfileActivity::class.java))
    }

    private fun logout() {
        val prefs = getSharedPreferences("CafecitoPrefs", MODE_PRIVATE)
        prefs.edit().clear().apply()

        val intent = Intent(this, com.cafecito.auth.login.LoginActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        finish()
    }

    private fun showMessage(message: String) {
        Snackbar.make(binding.root, message, Snackbar.LENGTH_SHORT).show()
    }

    override fun onDestroy() {
        super.onDestroy()
        presenter.onDestroy()
    }
}