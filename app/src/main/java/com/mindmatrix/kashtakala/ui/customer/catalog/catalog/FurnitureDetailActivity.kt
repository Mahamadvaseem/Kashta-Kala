package com.mindmatrix.kashtakala.ui.customer.catalog.catalog

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import coil.load
import com.mindmatrix.kashtakala.databinding.ActivityFurnitureDetailBinding

class FurnitureDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityFurnitureDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityFurnitureDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Get Data
        val title = intent.getStringExtra("title")
        val price = intent.getStringExtra("price")
        val description = intent.getStringExtra("description")
        val image = intent.getStringExtra("image")

        // Set Data
        binding.productName.text = title
        binding.productPrice.text = price
        binding.productDescription.text = description

        // Load Image
        binding.productImage.load(image) {

            crossfade(true)

            placeholder(android.R.drawable.ic_menu_gallery)

            error(android.R.drawable.ic_delete)
        }

        // Add To Cart
        binding.addToCartBtn.setOnClickListener {

            val message =
                "$title added to cart"

            android.widget.Toast.makeText(
                this,
                message,
                android.widget.Toast.LENGTH_SHORT
            ).show()
        }

        // WhatsApp
        binding.whatsappBtn.setOnClickListener {

            val whatsappMessage =
                "Hello, I am interested in $title.\nPrice: $price"

            val uri = Uri.parse(
                "https://wa.me/?text=" +
                        Uri.encode(whatsappMessage)
            )

            val intent = Intent(Intent.ACTION_VIEW, uri)

            startActivity(intent)
        }
    }
}