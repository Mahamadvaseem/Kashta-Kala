package com.mindmatrix.kashtakala.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.mindmatrix.kashtakala.R

class AuthActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_auth)

        if (savedInstanceState == null) {

            val role = intent.getStringExtra("role") ?: "customer"

            val fragment = LoginFragment()

            val bundle = Bundle()
            bundle.putString("role", role)

            fragment.arguments = bundle

            supportFragmentManager.beginTransaction()
                .replace(R.id.authContainer, fragment)
                .commit()
        }
    }
}