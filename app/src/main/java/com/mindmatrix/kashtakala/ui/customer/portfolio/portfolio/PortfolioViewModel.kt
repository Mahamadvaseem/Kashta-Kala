package com.mindmatrix.kashtakala.ui.customer.portfolio.portfolio

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.mindmatrix.kashtakala.data.db.AppDatabase
import com.mindmatrix.kashtakala.data.model.PortfolioItem
import com.mindmatrix.kashtakala.data.repository.AppRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class PortfolioViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = AppRepository(AppDatabase.getDatabase(application))

    val portfolioItems: Flow<List<PortfolioItem>> = repository.getAllPortfolioItems()
    val portfolioCount: Flow<Int> = repository.getPortfolioCount()

    fun insertItem(item: PortfolioItem) {
        viewModelScope.launch { repository.insertPortfolioItem(item) }
    }

    fun updateItem(item: PortfolioItem) {
        viewModelScope.launch { repository.updatePortfolioItem(item) }
    }

    fun deleteItem(item: PortfolioItem) {
        viewModelScope.launch { repository.deletePortfolioItem(item) }
    }
}
