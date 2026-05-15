package com.mindmatrix.kashtakala.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.navigation.findNavController
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.mindmatrix.kashtakala.R
import com.mindmatrix.kashtakala.data.model.Product
import com.mindmatrix.kashtakala.databinding.ItemProductBinding

class ProductAdapter(
    private val productList: List<Product>
) : RecyclerView.Adapter<ProductAdapter.ProductViewHolder>() {

    inner class ProductViewHolder(
        val binding: ItemProductBinding
    ) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ProductViewHolder {

        val binding = ItemProductBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )

        return ProductViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: ProductViewHolder,
        position: Int
    ) {

        val product = productList[position]

        holder.binding.tvProductName.text = product.name
        holder.binding.tvProductPrice.text = product.price
        holder.binding.tvProductDescription.text = product.description

        Glide.with(holder.itemView.context)
            .load(product.imageUrl)
            .into(holder.binding.ivProduct)

        // OPEN DETAILS SCREEN
        holder.itemView.setOnClickListener {

            val bundle = android.os.Bundle()

            bundle.putString("name", product.name)
            bundle.putString("price", product.price)
            bundle.putString("description", product.description)
            bundle.putString("imageUrl", product.imageUrl)

            holder.itemView.findNavController().navigate(
                R.id.productDetailsFragment,
                bundle
            )
        }
    }

    override fun getItemCount(): Int {
        return productList.size
    }
}