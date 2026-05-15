package com.mindmatrix.kashtakala.ui

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.RadioButton
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.google.firebase.auth.FirebaseAuth
import com.mindmatrix.kashtakala.R
import com.mindmatrix.kashtakala.ui.customer.MainActivity
import com.mindmatrix.kashtakala.ui.vendor.VendorDashboardActivity

class LoginFragment : Fragment() {

    private lateinit var auth: FirebaseAuth

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        val view = inflater.inflate(R.layout.fragment_login, container, false)

        auth = FirebaseAuth.getInstance()

        val etEmail = view.findViewById<EditText>(R.id.etEmail)
        val etPassword = view.findViewById<EditText>(R.id.etPassword)
        val btnLogin = view.findViewById<Button>(R.id.btnLogin)
        val btnRegister = view.findViewById<Button>(R.id.btnRegister)
        val rbCustomer = view.findViewById<RadioButton>(R.id.rbCustomer)
        val rbVendor = view.findViewById<RadioButton>(R.id.rbVendor)

        val selectedRole = arguments?.getString("role") ?: "customer"

        if (selectedRole == "vendor") {
            rbVendor.isChecked = true
        } else {
            rbCustomer.isChecked = true
        }

        btnRegister.setOnClickListener {

            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString().trim()

            if (email.isEmpty() || password.isEmpty()) {
                showToast("Enter email and password")
                return@setOnClickListener
            }

            if (password.length < 6) {
                showToast("Password must be at least 6 characters")
                return@setOnClickListener
            }

            auth.createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener { task ->

                    if (!isAdded) return@addOnCompleteListener

                    if (task.isSuccessful) {
                        showToast("Register successful")
                        openNextScreen(rbVendor.isChecked)
                    } else {
                        showToast("Register failed: ${task.exception?.localizedMessage}")
                    }
                }
        }

        btnLogin.setOnClickListener {

            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString().trim()

            if (email.isEmpty() || password.isEmpty()) {
                showToast("Enter email and password")
                return@setOnClickListener
            }

            auth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener { task ->

                    if (!isAdded) return@addOnCompleteListener

                    if (task.isSuccessful) {
                        showToast("Login successful")
                        openNextScreen(rbVendor.isChecked)
                    } else {
                        showToast("Login failed: ${task.exception?.localizedMessage}")
                    }
                }
        }

        return view
    }

    private fun openNextScreen(isVendor: Boolean) {
        val activity = activity ?: return

        val intent = if (isVendor) {
            Intent(activity, VendorDashboardActivity::class.java)
        } else {
            Intent(activity, MainActivity::class.java)
        }

        startActivity(intent)
        activity.finish()
    }

    private fun showToast(message: String) {
        val activity = activity ?: return
        Toast.makeText(activity, message, Toast.LENGTH_LONG).show()
    }
}