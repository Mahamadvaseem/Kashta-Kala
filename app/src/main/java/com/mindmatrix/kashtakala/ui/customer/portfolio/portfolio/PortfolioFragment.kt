package com.mindmatrix.kashtakala.ui.customer.portfolio.portfolio

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope

import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.firebase.auth.FirebaseAuth
import com.mindmatrix.kashtakala.R
import com.mindmatrix.kashtakala.adapter.PortfolioAdapter
import com.mindmatrix.kashtakala.data.model.PortfolioItem
import com.mindmatrix.kashtakala.databinding.FragmentPortfolioBinding
import com.mindmatrix.kashtakala.utils.hide
import com.mindmatrix.kashtakala.utils.show
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import com.mindmatrix.kashtakala.ui.AuthActivity
class PortfolioFragment : Fragment() {

    private var _binding: FragmentPortfolioBinding? = null
    private val binding get() = _binding!!

    private val viewModel: PortfolioViewModel by viewModels()

    private lateinit var portfolioAdapter: PortfolioAdapter
    private lateinit var auth: FirebaseAuth

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPortfolioBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        auth = FirebaseAuth.getInstance()

        val btnLogout = view.findViewById<Button>(R.id.btnLogout)

        btnLogout.setOnClickListener {

            auth.signOut()

            val intent = Intent(requireContext(), AuthActivity::class.java)
            startActivity(intent)

            requireActivity().finish()
        }

        setupRecycler()
        setupFab()
        observePortfolio()
    }

    private fun setupRecycler() {

        portfolioAdapter = PortfolioAdapter(
            onEdit = { item -> openAddPortfolio(item) },
            onDelete = { item -> confirmDelete(item) }
        )

        binding.portfolioRecycler.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = portfolioAdapter
        }
    }

    private fun setupFab() {

        binding.addPortfolioFab.setOnClickListener {
            openAddPortfolio(null)
        }
    }

    private fun openAddPortfolio(item: PortfolioItem?) {

        val intent = Intent(requireContext(), AddPortfolioActivity::class.java)

        if (item != null) {
            intent.putExtra(AddPortfolioActivity.EXTRA_ITEM_ID, item.id)
            intent.putExtra(AddPortfolioActivity.EXTRA_PROJECT_NAME, item.projectName)
            intent.putExtra(AddPortfolioActivity.EXTRA_CLIENT_NAME, item.clientName)
            intent.putExtra(AddPortfolioActivity.EXTRA_DESCRIPTION, item.description)
            intent.putExtra(AddPortfolioActivity.EXTRA_COST, item.projectCost)
            intent.putExtra(AddPortfolioActivity.EXTRA_DATE, item.completionDate)
            intent.putExtra(AddPortfolioActivity.EXTRA_PHOTO_URI, item.photoUri)
        }

        startActivity(intent)
    }

    private fun confirmDelete(item: PortfolioItem) {

        MaterialAlertDialogBuilder(requireContext())
            .setTitle(getString(R.string.delete))
            .setMessage(getString(R.string.confirm_delete))
            .setNegativeButton(getString(R.string.cancel), null)
            .setPositiveButton(getString(R.string.delete)) { _, _ ->
                viewModel.deleteItem(item)
            }
            .show()
    }

    private fun observePortfolio() {

        lifecycleScope.launch {

            viewModel.portfolioItems.collectLatest { items ->

                portfolioAdapter.submitList(items)

                if (items.isEmpty()) {
                    binding.portfolioRecycler.hide()
                    binding.emptyPortfolio.show()
                } else {
                    binding.portfolioRecycler.show()
                    binding.emptyPortfolio.hide()
                }

                binding.projectCountText.text = "${items.size} Projects"
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}