package com.mindmatrix.kashtakala.ui.customer.portfolio.portfolio

import android.app.Activity
import android.app.DatePickerDialog
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.mindmatrix.kashtakala.data.model.PortfolioItem
import com.mindmatrix.kashtakala.databinding.ActivityAddPortfolioBinding
import com.mindmatrix.kashtakala.utils.hide
import com.mindmatrix.kashtakala.utils.show
import com.mindmatrix.kashtakala.utils.toast
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class AddPortfolioActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_ITEM_ID = "extra_item_id"
        const val EXTRA_PROJECT_NAME = "extra_project_name"
        const val EXTRA_CLIENT_NAME = "extra_client_name"
        const val EXTRA_DESCRIPTION = "extra_description"
        const val EXTRA_COST = "extra_cost"
        const val EXTRA_DATE = "extra_date"
        const val EXTRA_PHOTO_URI = "extra_photo_uri"
    }

    private lateinit var binding: ActivityAddPortfolioBinding
    private lateinit var viewModel: PortfolioViewModel
    private var selectedPhotoUri: String? = null
    private var editItemId: Int = -1

    private val pickImageLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            result.data?.data?.let { uri ->
                selectedPhotoUri = uri.toString()
                binding.selectedPhoto.setImageURI(uri)
                binding.selectedPhoto.show()
                binding.photoPlaceholder.hide()
                // Persist permission
                try {
                    contentResolver.takePersistableUriPermission(
                        uri,
                        Intent.FLAG_GRANT_READ_URI_PERMISSION
                    )
                } catch (e: Exception) { /* ignore */ }
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddPortfolioBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel = ViewModelProvider(this)[PortfolioViewModel::class.java]

        setSupportActionBar(binding.toolbar)
        binding.toolbar.setNavigationOnClickListener { onBackPressedDispatcher.onBackPressed() }

        populateIfEditing()
        setupDatePicker()
        setupPhotoPicker()
        setupSave()
    }

    private fun populateIfEditing() {
        editItemId = intent.getIntExtra(EXTRA_ITEM_ID, -1)
        if (editItemId != -1) {
            binding.toolbar.title = "Edit Project"
            binding.projectNameInput.setText(intent.getStringExtra(EXTRA_PROJECT_NAME) ?: "")
            binding.clientNameInput.setText(intent.getStringExtra(EXTRA_CLIENT_NAME) ?: "")
            binding.descriptionInput.setText(intent.getStringExtra(EXTRA_DESCRIPTION) ?: "")
            val cost = intent.getDoubleExtra(EXTRA_COST, 0.0)
            if (cost > 0) binding.projectCostInput.setText(cost.toLong().toString())
            binding.completionDateInput.setText(intent.getStringExtra(EXTRA_DATE) ?: "")
            val photoUri = intent.getStringExtra(EXTRA_PHOTO_URI)
            if (!photoUri.isNullOrBlank()) {
                selectedPhotoUri = photoUri
                try {
                    binding.selectedPhoto.setImageURI(Uri.parse(photoUri))
                    binding.selectedPhoto.show()
                    binding.photoPlaceholder.hide()
                } catch (e: Exception) { /* ignore */ }
            }
        }
    }

    private fun setupDatePicker() {
        binding.completionDateInput.setOnClickListener {
            val cal = Calendar.getInstance()
            DatePickerDialog(
                this,
                { _, year, month, day ->
                    val sdf = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())
                    cal.set(year, month, day)
                    binding.completionDateInput.setText(sdf.format(cal.time))
                },
                cal.get(Calendar.YEAR),
                cal.get(Calendar.MONTH),
                cal.get(Calendar.DAY_OF_MONTH)
            ).show()
        }
    }

    private fun setupPhotoPicker() {
        binding.photoPickerCard.setOnClickListener {
            val intent = Intent(Intent.ACTION_OPEN_DOCUMENT).apply {
                addCategory(Intent.CATEGORY_OPENABLE)
                type = "image/*"
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_GRANT_PERSISTABLE_URI_PERMISSION)
            }
            pickImageLauncher.launch(intent)
        }
    }

    private fun setupSave() {
        binding.saveProjectButton.setOnClickListener {
            val name = binding.projectNameInput.text.toString().trim()
            val client = binding.clientNameInput.text.toString().trim()
            val desc = binding.descriptionInput.text.toString().trim()
            val costStr = binding.projectCostInput.text.toString().trim()
            val date = binding.completionDateInput.text.toString().trim()

            if (name.isEmpty() || client.isEmpty() || costStr.isEmpty() || date.isEmpty()) {
                toast("Please fill in Name, Client, Cost, and Date")
                return@setOnClickListener
            }
            val cost = costStr.toDoubleOrNull() ?: run {
                toast("Invalid cost amount"); return@setOnClickListener
            }

            val item = PortfolioItem(
                id = if (editItemId != -1) editItemId else 0,
                projectName = name,
                clientName = client,
                description = desc,
                projectCost = cost,
                completionDate = date,
                photoUri = selectedPhotoUri
            )

            if (editItemId != -1) viewModel.updateItem(item)
            else viewModel.insertItem(item)

            toast("Project saved!")
            finish()
        }
    }
}
