package com.mindmatrix.kashtakala.ui.customer.catalog.catalog

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.firebase.firestore.FirebaseFirestore
import com.mindmatrix.kashtakala.data.model.FurnitureDesign

class CatalogViewModel : ViewModel() {

    private val _designs =
        MutableLiveData<List<FurnitureDesign>>()

    val designs: LiveData<List<FurnitureDesign>>
            = _designs

    private val _selectedCategory =
        MutableLiveData("All")

    val selectedCategory: LiveData<String>
            = _selectedCategory

    private var searchQuery: String = ""

    private var allProducts =
        listOf<FurnitureDesign>()

    init {

        loadProductsFromFirebase()
    }

    fun setCategory(category: String) {

        _selectedCategory.value = category

        applyFilters()
    }

    fun setSearchQuery(query: String) {

        searchQuery = query

        applyFilters()
    }

    private fun applyFilters() {

        val category =
            _selectedCategory.value ?: "All"

        var filtered = allProducts

        // Category Filter
        if (category != "All") {

            filtered = filtered.filter {

                it.category == category
            }
        }

        // Search Filter
        if (searchQuery.isNotBlank()) {

            filtered = filtered.filter {

                it.name.contains(
                    searchQuery,
                    ignoreCase = true
                )
            }
        }

        _designs.value = filtered
    }

    private fun loadProductsFromFirebase() {

        FirebaseFirestore.getInstance()
            .collection("products")
            .get()
            .addOnSuccessListener { documents ->

                val productList =
                    mutableListOf<FurnitureDesign>()

                var index = 0

                for (document in documents) {

                    val furniture = FurnitureDesign(

                        id = index++,

                        name =
                            document.getString("name")
                                ?: "",

                        category = "Modern",

                        style = "Custom",

                        description =
                            document.getString("description")
                                ?: "",

                        priceRange =
                            document.getString("price")
                                ?: "",

                        buildTimeDays = 7,

                        recommendedWood = "Teak Wood",

                        dimensions = "Custom",

                        difficulty = "Medium",

                        imageUrl =
                            document.getString("imageUrl")
                                ?: "",

                        bgColorHex = "#8B4513"
                    )

                    productList.add(furniture)
                }

                allProducts = productList

                applyFilters()
            }
    }
}