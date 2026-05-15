package com.mindmatrix.kashtakala.ui.vendor

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.mindmatrix.kashtakala.R

class VendorDashboardActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_vendor_dashboard)

        val btnAddProduct =
            findViewById<Button>(R.id.btnAddProduct)

        btnAddProduct.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    AddProductActivity::class.java
                )
            )
        }
    }
}