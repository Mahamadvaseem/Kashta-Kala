package com.mindmatrix.kashtakala.adapter

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.mindmatrix.kashtakala.data.model.FurnitureDesign
import com.mindmatrix.kashtakala.databinding.ItemFurnitureCardBinding
import coil.load
import android.widget.ImageView
class FurnitureAdapter(
    private val onClick: (FurnitureDesign) -> Unit
) : ListAdapter<FurnitureDesign, FurnitureAdapter.ViewHolder>(DIFF) {

    companion object {
        private val DIFF = object : DiffUtil.ItemCallback<FurnitureDesign>() {
            override fun areItemsTheSame(a: FurnitureDesign, b: FurnitureDesign) = a.id == b.id
            override fun areContentsTheSame(a: FurnitureDesign, b: FurnitureDesign) = a == b
        }
    }

    inner class ViewHolder(val binding: ItemFurnitureCardBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(design: FurnitureDesign) {
            binding.furnitureName.text = design.name
            binding.furnitureStyle.text = design.style
            binding.categoryTag.text = design.category

            (binding.furnitureImage as ImageView).load(design.imageUrl)

            binding.priceRange.text = design.priceRange.substringBefore("–").trim()
            binding.buildTime.text = "⏱ ${design.buildTimeDays}d"

            try {
                binding.cardColorBg.setBackgroundColor(Color.parseColor(design.bgColorHex))
            } catch (e: Exception) { }

            binding.root.setOnClickListener { onClick(design) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) = ViewHolder(
        ItemFurnitureCardBinding.inflate(LayoutInflater.from(parent.context), parent, false)
    )

    override fun onBindViewHolder(holder: ViewHolder, position: Int) =
        holder.bind(getItem(position))
}
