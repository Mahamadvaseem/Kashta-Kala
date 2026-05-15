package com.mindmatrix.kashtakala.ui.vendor

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.storage.FirebaseStorage
import com.mindmatrix.kashtakala.R
import java.util.UUID

class AddProductActivity : AppCompatActivity() {

    private lateinit var imgProduct: ImageView

    private var imageUri: Uri? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_add_product)

        val etProductName =
            findViewById<EditText>(R.id.etProductName)

        val etPrice =
            findViewById<EditText>(R.id.etPrice)

        val etDescription =
            findViewById<EditText>(R.id.etDescription)

        imgProduct =
            findViewById(R.id.imgProduct)

        val btnUploadImage =
            findViewById<Button>(R.id.btnPickImage)

        val btnSaveProduct =
            findViewById<Button>(R.id.btnSaveProduct)

        btnUploadImage.setOnClickListener {

            val intent = Intent()

            intent.type = "image/*"

            intent.action = Intent.ACTION_GET_CONTENT

            startActivityForResult(intent, 100)
        }

        btnSaveProduct.setOnClickListener {

            uploadProduct(
                etProductName.text.toString(),
                etPrice.text.toString(),
                etDescription.text.toString()
            )
        }
    }

    override fun onActivityResult(
        requestCode: Int,
        resultCode: Int,
        data: Intent?
    ) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == 100 &&
            resultCode == Activity.RESULT_OK &&
            data != null &&
            data.data != null
        ) {

            imageUri = data.data

            imgProduct.setImageURI(imageUri)
        }
    }

    private fun uploadProduct(
        name: String,
        price: String,
        description: String
    ) {

        if (imageUri == null) {

            Toast.makeText(
                this,
                "Select Image",
                Toast.LENGTH_SHORT
            ).show()

            return
        }

        val fileName = UUID.randomUUID().toString()

        val storageRef =
            FirebaseStorage.getInstance()
                .reference
                .child("product_images/$fileName")

        storageRef.putFile(imageUri!!)
            .addOnSuccessListener {

                storageRef.downloadUrl
                    .addOnSuccessListener { uri ->

                        val productMap = hashMapOf(

                            "name" to name,
                            "price" to price,
                            "description" to description,
                            "imageUrl" to uri.toString()
                        )

                        FirebaseFirestore.getInstance()
                            .collection("products")
                            .add(productMap)
                            .addOnSuccessListener {

                                Toast.makeText(
                                    this,
                                    "Product Uploaded",
                                    Toast.LENGTH_SHORT
                                ).show()

                                finish()
                            }
                    }
            }
            .addOnFailureListener {

                Toast.makeText(
                    this,
                    it.message,
                    Toast.LENGTH_LONG
                ).show()
            }
    }
}