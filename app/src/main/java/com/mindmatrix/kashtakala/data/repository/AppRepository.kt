package com.mindmatrix.kashtakala.data.repository

import com.mindmatrix.kashtakala.data.db.AppDatabase
import com.mindmatrix.kashtakala.data.model.Estimate
import com.mindmatrix.kashtakala.data.model.PortfolioItem
import kotlinx.coroutines.flow.Flow

class AppRepository(private val db: AppDatabase) {

    // --- Estimates ---
    fun getAllEstimates(): Flow<List<Estimate>> = db.estimateDao().getAllEstimates()

    fun getRecentEstimates(): Flow<List<Estimate>> = db.estimateDao().getRecentEstimates()

    suspend fun insertEstimate(estimate: Estimate) = db.estimateDao().insertEstimate(estimate)

    suspend fun deleteEstimate(estimate: Estimate) = db.estimateDao().deleteEstimate(estimate)

    suspend fun deleteEstimateById(id: Int) = db.estimateDao().deleteById(id)

    // --- Portfolio ---
    fun getAllPortfolioItems(): Flow<List<PortfolioItem>> = db.portfolioDao().getAllItems()

    fun getPortfolioCount(): Flow<Int> = db.portfolioDao().getCount()

    suspend fun insertPortfolioItem(item: PortfolioItem) = db.portfolioDao().insertItem(item)

    suspend fun updatePortfolioItem(item: PortfolioItem) = db.portfolioDao().updateItem(item)

    suspend fun deletePortfolioItem(item: PortfolioItem) = db.portfolioDao().deleteItem(item)

    suspend fun deletePortfolioItemById(id: Int) = db.portfolioDao().deleteById(id)
}
