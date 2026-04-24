package com.cafecito.dashboard

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.cafecito.R
import com.cafecito.data.model.Product
import com.cafecito.databinding.ItemProductCardBinding

class ProductAdapter(
    private val onProductClick: (Product) -> Unit
) : ListAdapter<Product, ProductAdapter.ProductViewHolder>(ProductDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val binding = ItemProductCardBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ProductViewHolder(binding, onProductClick)
    }

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class ProductViewHolder(
        private val binding: ItemProductCardBinding,
        private val onProductClick: (Product) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(product: Product) {
            // Product Image
            Glide.with(binding.root.context)
                .load(product.image)
                .placeholder(R.drawable.placeholder_product)
                .error(R.drawable.placeholder_product)
                .centerCrop()
                .into(binding.ivProductImage)

            // Product Name
            binding.tvProductName.text = product.name

            // Product Price - FIXED: Use priceCents and helper method
            binding.tvProductPrice.text = product.getPriceFormatted()

            // Product Description
            binding.tvProductDescription.text = product.description ?: "No description"

            // Category Badge
            binding.tvCategoryBadge.text = product.category

            // Add to Cart Button
            binding.btnAddToCart.setOnClickListener {
                onProductClick(product)
            }

            // Add to Favorites Button
            binding.btnAddToFavorites.setOnClickListener {
                toggleFavorite()
            }

            // Product Card Click
            binding.root.setOnClickListener {
                onProductClick(product)
            }
        }

        private fun toggleFavorite() {
            // Toggle heart icon between empty and filled
            val heartIcon = if (binding.btnAddToFavorites.text == "♡") "♥" else "♡"
            binding.btnAddToFavorites.text = heartIcon
        }
    }

    class ProductDiffCallback : DiffUtil.ItemCallback<Product>() {
        override fun areItemsTheSame(oldItem: Product, newItem: Product) =
            oldItem.id == newItem.id

        override fun areContentsTheSame(oldItem: Product, newItem: Product) =
            oldItem == newItem
    }
}