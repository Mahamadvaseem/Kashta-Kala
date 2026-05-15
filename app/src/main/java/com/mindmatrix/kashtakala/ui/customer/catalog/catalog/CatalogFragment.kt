package com.mindmatrix.kashtakala.ui.customer.catalog.catalog

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.GridLayoutManager
import com.mindmatrix.kashtakala.R
import com.mindmatrix.kashtakala.adapter.FurnitureAdapter
import com.mindmatrix.kashtakala.databinding.FragmentCatalogBinding
import com.mindmatrix.kashtakala.utils.FurnitureData
import com.mindmatrix.kashtakala.utils.hide
import com.mindmatrix.kashtakala.utils.show
import com.mindmatrix.kashtakala.ui.customer.catalog.catalog.FurnitureDetailActivity
class CatalogFragment : Fragment() {

    private var _binding: FragmentCatalogBinding? = null
    private val binding get() = _binding!!

    private val viewModel: CatalogViewModel by viewModels()

    private lateinit var furnitureAdapter: FurnitureAdapter

    private val chipViews = mutableListOf<TextView>()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentCatalogBinding.inflate(inflater, container, false)

        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecycler()
        setupCategoryChips()
        setupSearch()
        observeDesigns()
    }

    private fun setupRecycler() {

        furnitureAdapter = FurnitureAdapter { design ->

            val intent =
                Intent(requireContext(), FurnitureDetailActivity::class.java)

            // Send data to detail screen
            intent.putExtra("title", design.name)
            intent.putExtra("price", design.priceRange)
            intent.putExtra("description", design.description)
            intent.putExtra("imageUrl", design.imageUrl)
            intent.putExtra("image", design.imageUrl)

            startActivity(intent)
        }

        binding.catalogRecycler.apply {

            layoutManager = GridLayoutManager(requireContext(), 2)

            adapter = furnitureAdapter
        }
    }

    private fun setupCategoryChips() {

        val categories = FurnitureData.categories

        categories.forEach { category ->

            val chip = TextView(requireContext()).apply {

                text = category

                textSize = 12f

                setPadding(36, 18, 36, 18)

                setTextColor(
                    ContextCompat.getColor(
                        requireContext(),
                        R.color.text_secondary
                    )
                )

                background = ContextCompat.getDrawable(
                    requireContext(),
                    R.drawable.bg_chip_unselected
                )

                setOnClickListener {

                    viewModel.setCategory(category)
                }

                val lp = ViewGroup.MarginLayoutParams(
                    ViewGroup.LayoutParams.WRAP_CONTENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT
                )

                lp.marginEnd = 10

                layoutParams = lp
            }

            binding.chipGroup.addView(chip)

            chipViews.add(chip)
        }

        updateChipSelection("All")
    }

    private fun updateChipSelection(selected: String) {

        val categories = FurnitureData.categories

        chipViews.forEachIndexed { index, chip ->

            if (categories.getOrNull(index) == selected) {

                chip.background = ContextCompat.getDrawable(
                    requireContext(),
                    R.drawable.bg_chip_selected
                )

                chip.setTextColor(
                    ContextCompat.getColor(
                        requireContext(),
                        android.R.color.white
                    )
                )

            } else {

                chip.background = ContextCompat.getDrawable(
                    requireContext(),
                    R.drawable.bg_chip_unselected
                )

                chip.setTextColor(
                    ContextCompat.getColor(
                        requireContext(),
                        R.color.text_secondary
                    )
                )
            }
        }
    }

    private fun setupSearch() {

        binding.searchEditText.addTextChangedListener(object : TextWatcher {

            override fun beforeTextChanged(
                s: CharSequence?,
                start: Int,
                count: Int,
                after: Int
            ) {
            }

            override fun onTextChanged(
                s: CharSequence?,
                start: Int,
                before: Int,
                count: Int
            ) {

                viewModel.setSearchQuery(s?.toString() ?: "")
            }

            override fun afterTextChanged(s: Editable?) {}
        })
    }

    private fun observeDesigns() {

        viewModel.designs.observe(viewLifecycleOwner) { designs ->

            furnitureAdapter.submitList(designs)

            if (designs.isEmpty()) {

                binding.catalogRecycler.hide()

                binding.emptyState.show()

            } else {

                binding.catalogRecycler.show()

                binding.emptyState.hide()
            }
        }

        viewModel.selectedCategory.observe(viewLifecycleOwner) { category ->

            updateChipSelection(category)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()

        _binding = null
    }
}