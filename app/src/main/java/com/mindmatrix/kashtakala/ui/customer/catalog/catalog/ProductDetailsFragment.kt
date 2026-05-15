package com.mindmatrix.kashtakala.ui.customer.catalog.catalog

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.bumptech.glide.Glide
import com.google.firebase.firestore.FirebaseFirestore
import com.mindmatrix.kashtakala.databinding.FragmentProductDetailsBinding

class ProductDetailsFragment : Fragment() {

    private var _binding: FragmentProductDetailsBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentProductDetailsBinding.inflate(
            inflater,
            container,
            false
        )

        return binding.root
    }

    override fun onViewCreated(
        view: View,
        savedInstanceState: Bundle?
    ) {
        super.onViewCreated(view, savedInstanceState)

        val name = arguments?.getString("name") ?: ""
        val price = arguments?.getString("price") ?: ""
        val description = arguments?.getString("description") ?: ""
        val imageUrl = arguments?.getString("imageUrl") ?: ""

        binding.tvName.text = name
        binding.tvPrice.text = price
        binding.tvDescription.text = description

        Glide.with(requireContext())
            .load(imageUrl)
            .into(binding.ivProduct)

        // ADD TO CART
        binding.btnAddToCart.setOnClickListener {

            val cartItem = hashMapOf(

                "name" to name,
                "price" to price,
                "imageUrl" to imageUrl
            )

            FirebaseFirestore.getInstance()
                .collection("cart")
                .add(cartItem)
        }

        // WHATSAPP ORDER
        binding.btnWhatsapp.setOnClickListener {

            val message =
                "Hello, I want to order: $name"

            val intent = Intent(
                Intent.ACTION_VIEW,
                Uri.parse(
                    "https://wa.me/?text=$message"
                )
            )

            startActivity(intent)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}