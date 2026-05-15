package com.mindmatrix.kashtakala.ui.customer.home.home

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.mindmatrix.kashtakala.data.db.AppDatabase
import com.mindmatrix.kashtakala.data.model.Estimate
import com.mindmatrix.kashtakala.data.repository.AppRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class HomeViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = AppRepository(AppDatabase.getDatabase(application))

    val recentEstimates: Flow<List<Estimate>> = repository.getRecentEstimates()

    fun deleteEstimate(estimate: Estimate) {
        viewModelScope.launch {
            repository.deleteEstimate(estimate)
        }
    }
}
