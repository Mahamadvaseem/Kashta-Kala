package com.mindmatrix.kashtakala.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.mindmatrix.kashtakala.data.model.Estimate
import com.mindmatrix.kashtakala.databinding.ItemEstimateCardBinding
import com.mindmatrix.kashtakala.utils.toReadableDate
import com.mindmatrix.kashtakala.utils.toRelativeDate
import com.mindmatrix.kashtakala.utils.toRupees

class EstimateAdapter(
    private val onDelete: (Estimate) -> Unit
) : ListAdapter<Estimate, EstimateAdapter.ViewHolder>(DIFF) {

    companion object {
        private val DIFF = object : DiffUtil.ItemCallback<Estimate>() {
            override fun areItemsTheSame(a: Estimate, b: Estimate) = a.id == b.id
            override fun areContentsTheSame(a: Estimate, b: Estimate) = a == b
        }
    }

    inner class ViewHolder(val binding: ItemEstimateCardBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(estimate: Estimate) {
            binding.estimateFurnitureType.text = estimate.furnitureType
            binding.estimateWoodType.text = "${estimate.woodType} • ${estimate.laborDays} days"
            binding.estimateTotal.text = estimate.totalCost.toRupees()
            binding.estimateDate.text = estimate.createdAt.toRelativeDate()
            binding.deleteEstimate.setOnClickListener { onDelete(estimate) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) = ViewHolder(
        ItemEstimateCardBinding.inflate(LayoutInflater.from(parent.context), parent, false)
    )

    override fun onBindViewHolder(holder: ViewHolder, position: Int) =
        holder.bind(getItem(position))
}
