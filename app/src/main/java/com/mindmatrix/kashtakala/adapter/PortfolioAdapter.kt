package com.mindmatrix.kashtakala.adapter

import android.net.Uri
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.mindmatrix.kashtakala.data.model.PortfolioItem
import com.mindmatrix.kashtakala.databinding.ItemPortfolioCardBinding
import com.mindmatrix.kashtakala.utils.hide
import com.mindmatrix.kashtakala.utils.show
import com.mindmatrix.kashtakala.utils.toRupees

class PortfolioAdapter(
    private val onEdit: (PortfolioItem) -> Unit,
    private val onDelete: (PortfolioItem) -> Unit
) : ListAdapter<PortfolioItem, PortfolioAdapter.ViewHolder>(DIFF) {

    companion object {
        private val DIFF = object : DiffUtil.ItemCallback<PortfolioItem>() {
            override fun areItemsTheSame(a: PortfolioItem, b: PortfolioItem) = a.id == b.id
            override fun areContentsTheSame(a: PortfolioItem, b: PortfolioItem) = a == b
        }
    }

    inner class ViewHolder(val binding: ItemPortfolioCardBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(item: PortfolioItem) {
            binding.projectName.text = item.projectName
            binding.clientName.text = "👤  ${item.clientName}"
            binding.projectDescription.text = item.description
            binding.projectCost.text = item.projectCost.toRupees()
            binding.dateText.text = item.completionDate

            if (!item.photoUri.isNullOrBlank()) {
                binding.portfolioPhoto.show()
                binding.photoPlaceholder.hide()
                try {
                    binding.portfolioPhoto.setImageURI(Uri.parse(item.photoUri))
                } catch (e: Exception) {
                    binding.portfolioPhoto.hide()
                    binding.photoPlaceholder.show()
                }
            } else {
                binding.portfolioPhoto.hide()
                binding.photoPlaceholder.show()
            }

            binding.editProject.setOnClickListener { onEdit(item) }
            binding.deleteProject.setOnClickListener { onDelete(item) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) = ViewHolder(
        ItemPortfolioCardBinding.inflate(LayoutInflater.from(parent.context), parent, false)
    )

    override fun onBindViewHolder(holder: ViewHolder, position: Int) =
        holder.bind(getItem(position))
}
