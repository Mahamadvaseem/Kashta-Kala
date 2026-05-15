package com.mindmatrix.kashtakala.ui.customer.estimator.estimator

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.mindmatrix.kashtakala.R
import com.mindmatrix.kashtakala.databinding.FragmentEstimatorBinding
import com.mindmatrix.kashtakala.utils.formatCft
import com.mindmatrix.kashtakala.utils.hide
import com.mindmatrix.kashtakala.utils.show
import com.mindmatrix.kashtakala.utils.snack
import com.mindmatrix.kashtakala.utils.toast
import com.mindmatrix.kashtakala.utils.toRupees

class EstimatorFragment : Fragment() {

    private var _binding: FragmentEstimatorBinding? = null
    private val binding get() = _binding!!
    private val viewModel: EstimatorViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentEstimatorBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupDropdowns()
        setupCalculate()
        observeViewModel()
    }

    private fun setupDropdowns() {
        val furnitureTypes = resources.getStringArray(R.array.furniture_types)
        val woodTypes = resources.getStringArray(R.array.wood_types)

        val ftAdapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_dropdown_item_1line,
            furnitureTypes
        )
        binding.furnitureTypeDropdown.setAdapter(ftAdapter)

        val wtAdapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_dropdown_item_1line,
            woodTypes
        )
        binding.woodTypeDropdown.setAdapter(wtAdapter)
    }

    private fun setupCalculate() {
        binding.calculateButton.setOnClickListener {
            val furnitureType = binding.furnitureTypeDropdown.text.toString().trim()
            val woodType = binding.woodTypeDropdown.text.toString().trim()
            val lengthStr = binding.lengthInput.text.toString().trim()
            val widthStr = binding.widthInput.text.toString().trim()
            val heightStr = binding.heightInput.text.toString().trim()
            val laborDaysStr = binding.laborDaysInput.text.toString().trim()
            val laborRateStr = binding.laborRateInput.text.toString().trim()

            if (furnitureType.isEmpty() || woodType.isEmpty() ||
                lengthStr.isEmpty() || widthStr.isEmpty() || heightStr.isEmpty() ||
                laborDaysStr.isEmpty() || laborRateStr.isEmpty()
            ) {
                requireContext().toast(getString(R.string.fill_all_fields))
                return@setOnClickListener
            }

            val length = lengthStr.toDoubleOrNull() ?: run {
                requireContext().toast("Invalid length"); return@setOnClickListener
            }
            val width = widthStr.toDoubleOrNull() ?: run {
                requireContext().toast("Invalid width"); return@setOnClickListener
            }
            val height = heightStr.toDoubleOrNull() ?: run {
                requireContext().toast("Invalid height"); return@setOnClickListener
            }
            val laborDays = laborDaysStr.toIntOrNull() ?: run {
                requireContext().toast("Invalid labor days"); return@setOnClickListener
            }
            val laborRate = laborRateStr.toIntOrNull() ?: run {
                requireContext().toast("Invalid labor rate"); return@setOnClickListener
            }

            viewModel.calculate(
                furnitureType, length, width, height,
                woodType, laborDays, laborRate
            )
        }

        binding.saveEstimateButton.setOnClickListener {
            val furnitureType = binding.furnitureTypeDropdown.text.toString().trim()
            val woodType = binding.woodTypeDropdown.text.toString().trim()
            val length = binding.lengthInput.text.toString().toDoubleOrNull() ?: 0.0
            val width = binding.widthInput.text.toString().toDoubleOrNull() ?: 0.0
            val height = binding.heightInput.text.toString().toDoubleOrNull() ?: 0.0
            val laborDays = binding.laborDaysInput.text.toString().toIntOrNull() ?: 0
            val laborRate = binding.laborRateInput.text.toString().toIntOrNull() ?: 0

            viewModel.saveEstimate(furnitureType, woodType, length, width, height, laborDays, laborRate)
        }
    }

    private fun observeViewModel() {
        viewModel.estimateResult.observe(viewLifecycleOwner) { result ->
            if (result != null) {
                binding.resultCard.show()
                binding.woodResultText.text = result.woodCft.formatCft()
                binding.materialCostText.text = result.materialCost.toRupees()
                binding.laborCostText.text = result.laborCost.toRupees()
                binding.totalCostText.text = result.totalCost.toRupees()
            } else {
                binding.resultCard.hide()
            }
        }

        viewModel.saveSuccess.observe(viewLifecycleOwner) { success ->
            if (success) {
                binding.root.snack(getString(R.string.estimate_saved))
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
