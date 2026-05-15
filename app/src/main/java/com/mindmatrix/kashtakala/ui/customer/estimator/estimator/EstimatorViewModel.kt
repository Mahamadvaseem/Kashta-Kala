package com.mindmatrix.kashtakala.ui.customer.estimator.estimator

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.mindmatrix.kashtakala.data.db.AppDatabase
import com.mindmatrix.kashtakala.data.model.Estimate
import com.mindmatrix.kashtakala.data.repository.AppRepository
import kotlinx.coroutines.launch

data class EstimateResult(
    val woodCft: Double,
    val materialCost: Double,
    val laborCost: Double,
    val totalCost: Double
)

class EstimatorViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = AppRepository(AppDatabase.getDatabase(application))

    private val _estimateResult = MutableLiveData<EstimateResult?>()
    val estimateResult: LiveData<EstimateResult?> = _estimateResult

    private val _saveSuccess = MutableLiveData<Boolean>()
    val saveSuccess: LiveData<Boolean> = _saveSuccess

    // Wood price per CFT (matches strings.xml wood_prices array)
    private val woodPricesPerCft = listOf(2800, 2200, 1400, 900, 1800, 700, 500)
    private val woodNames = listOf(
        "Teak (Sagwan)", "Sheesham (Rosewood)", "Mango Wood",
        "Pine Wood", "Oak Wood", "Plywood (BWR)", "MDF Board"
    )

    fun calculate(
        furnitureType: String,
        lengthFt: Double,
        widthFt: Double,
        heightFt: Double,
        woodTypeName: String,
        laborDays: Int,
        laborRatePerDay: Int
    ) {
        // Volume-based wood estimate (furniture uses ~30-40% of bounding box volume)
        val volumeFactor = when {
            furnitureType.contains("Sofa") -> 0.35
            furnitureType.contains("Bed") -> 0.30
            furnitureType.contains("Wardrobe") || furnitureType.contains("Cabinet") -> 0.45
            furnitureType.contains("Table") -> 0.25
            furnitureType.contains("Door") -> 0.70
            else -> 0.35
        }
        val grossCft = lengthFt * widthFt * heightFt
        val woodCft = grossCft * volumeFactor

        val pricePerCft = woodPricesPerCft.getOrElse(
            woodNames.indexOfFirst { it == woodTypeName }
        ) { 1400 }

        val materialCost = woodCft * pricePerCft
        val laborCost = laborDays.toDouble() * laborRatePerDay
        val totalCost = materialCost + laborCost

        _estimateResult.value = EstimateResult(
            woodCft = woodCft,
            materialCost = materialCost,
            laborCost = laborCost,
            totalCost = totalCost
        )
    }

    fun saveEstimate(
        furnitureType: String,
        woodType: String,
        lengthFt: Double,
        widthFt: Double,
        heightFt: Double,
        laborDays: Int,
        laborRate: Int
    ) {
        val result = _estimateResult.value ?: return
        viewModelScope.launch {
            repository.insertEstimate(
                Estimate(
                    furnitureType = furnitureType,
                    woodType = woodType,
                    lengthFt = lengthFt,
                    widthFt = widthFt,
                    heightFt = heightFt,
                    woodCft = result.woodCft,
                    materialCost = result.materialCost,
                    laborCost = result.laborCost,
                    totalCost = result.totalCost,
                    laborDays = laborDays,
                    laborRate = laborRate
                )
            )
            _saveSuccess.value = true
        }
    }
}
