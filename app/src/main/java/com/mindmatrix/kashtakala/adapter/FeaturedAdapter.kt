package com.mindmatrix.kashtakala.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.mindmatrix.kashtakala.data.model.FurnitureDesign
import com.mindmatrix.kashtakala.databinding.ItemFeaturedCardBinding

class FeaturedAdapter(
    private val items: List<FurnitureDesign>,
    private val onClick: (FurnitureDesign) -> Unit
) : RecyclerView.Adapter<FeaturedAdapter.ViewHolder>() {

    inner class ViewHolder(
        val binding: ItemFeaturedCardBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(design: FurnitureDesign) {

            binding.featuredName.text = design.name

            binding.featuredPrice.text = design.priceRange

            // Load Image
            binding.featuredImage.load(design.imageUrl) {

                crossfade(true)

                placeholder(android.R.drawable.ic_menu_gallery)

                error(android.R.drawable.ic_delete)
            }

            // Click Event
            binding.root.setOnClickListener {
                onClick(design)
            }
        }
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {

        val binding = ItemFeaturedCardBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )

        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size
}