package com.mindmatrix.kashtakala.ui.customer.home.home

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.mindmatrix.kashtakala.R
import com.mindmatrix.kashtakala.adapter.EstimateAdapter
import com.mindmatrix.kashtakala.adapter.FeaturedAdapter
import com.mindmatrix.kashtakala.databinding.FragmentHomeBinding
import com.mindmatrix.kashtakala.ui.customer.catalog.catalog.FurnitureDetailActivity
import com.mindmatrix.kashtakala.utils.FurnitureData
import com.mindmatrix.kashtakala.utils.hide
import com.mindmatrix.kashtakala.utils.show
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import java.util.Calendar

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    private val viewModel: HomeViewModel by viewModels()

    private lateinit var estimateAdapter: EstimateAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupGreeting()
        setupTip()
        setupQuickActions()
        setupRecentEstimates()
        setupFeaturedDesigns()
    }

    private fun setupGreeting() {

        val hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)

        binding.greetingText.text = when {
            hour < 12 -> "Good Morning! ☀️"
            hour < 17 -> "Good Afternoon! 🌤️"
            else -> "Good Evening! 🌙"
        }
    }

    private fun setupTip() {

        val tips = resources.getStringArray(R.array.daily_tips)

        val dayOfYear = Calendar.getInstance().get(Calendar.DAY_OF_YEAR)

        binding.tipText.text = tips[dayOfYear % tips.size]
    }

    private fun setupQuickActions() {

        binding.quickEstimateCard.setOnClickListener {
            findNavController().navigate(R.id.estimatorFragment)
        }

        binding.browseDesignsCard.setOnClickListener {
            findNavController().navigate(R.id.catalogFragment)
        }

        binding.myPortfolioCard.setOnClickListener {
            findNavController().navigate(R.id.portfolioFragment)
        }

        binding.viewAllEstimates.setOnClickListener {
            findNavController().navigate(R.id.estimatorFragment)
        }

        binding.viewAllDesigns.setOnClickListener {
            findNavController().navigate(R.id.catalogFragment)
        }
    }

    private fun setupRecentEstimates() {

        estimateAdapter = EstimateAdapter(
            onDelete = { estimate ->
                viewModel.deleteEstimate(estimate)
            }
        )

        binding.recentEstimatesRecycler.apply {

            layoutManager = LinearLayoutManager(requireContext())

            adapter = estimateAdapter
        }

        lifecycleScope.launch {

            viewModel.recentEstimates.collectLatest { estimates ->

                estimateAdapter.submitList(estimates)

                if (estimates.isEmpty()) {

                    binding.recentEstimatesRecycler.hide()
                    binding.emptyEstimatesText.show()

                } else {

                    binding.recentEstimatesRecycler.show()
                    binding.emptyEstimatesText.hide()
                }
            }
        }
    }

    private fun setupFeaturedDesigns() {

        val featured = FurnitureData.getFeatured()

        val featuredAdapter = FeaturedAdapter(featured) { design ->

            val intent = Intent(
                requireContext(),
                FurnitureDetailActivity::class.java
            )

            // Send full product details
            intent.putExtra("title", design.name)
            intent.putExtra("price", design.priceRange)
            intent.putExtra("description", design.description)
            intent.putExtra("image", design.imageUrl)

            startActivity(intent)
        }

        binding.featuredDesignsRecycler.apply {

            layoutManager = LinearLayoutManager(
                requireContext(),
                LinearLayoutManager.HORIZONTAL,
                false
            )

            adapter = featuredAdapter
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}