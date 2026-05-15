package com.mindmatrix.kashtakala.ui.customer.catalog.catalog

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import com.google.firebase.firestore.FirebaseFirestore
import com.mindmatrix.kashtakala.adapter.ProductAdapter
import com.mindmatrix.kashtakala.data.model.Product
import com.mindmatrix.kashtakala.databinding.FragmentProductsBinding

class ProductsFragment : Fragment() {

    private var _binding: FragmentProductsBinding? = null
    private val binding get() = _binding!!

    private lateinit var adapter: ProductAdapter

    private val productList = mutableListOf<Product>()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentProductsBinding.inflate(
            inflater,
            container,
            false
        )

        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecycler()

        loadProducts()
    }

    private fun setupRecycler() {

        adapter = ProductAdapter(productList)

        binding.recyclerProducts.layoutManager =
            GridLayoutManager(requireContext(), 2)

        binding.recyclerProducts.adapter = adapter
    }

    private fun loadProducts() {

        FirebaseFirestore.getInstance()
            .collection("products")
            .get()
            .addOnSuccessListener { documents ->

                productList.clear()

                for (document in documents) {

                    val product =
                        document.toObject(Product::class.java)

                    productList.add(product)
                }

                adapter.notifyDataSetChanged()
            }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}