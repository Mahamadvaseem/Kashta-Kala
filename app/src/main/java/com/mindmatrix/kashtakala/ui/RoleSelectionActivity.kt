package com.mindmatrix.kashtakala.ui

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.mindmatrix.kashtakala.databinding.ActivityRoleSelectionBinding

class RoleSelectionActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRoleSelectionBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityRoleSelectionBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnCustomer.setOnClickListener {
            val intent = Intent(this, AuthActivity::class.java)
            intent.putExtra("role", "customer")
            startActivity(intent)
        }

        binding.btnVendor.setOnClickListener {
            val intent = Intent(this, AuthActivity::class.java)
            intent.putExtra("role", "vendor")
            startActivity(intent)
        }
    }
}