package com.mindmatrix.kashtakala.data.db

import androidx.room.*
import com.mindmatrix.kashtakala.data.model.PortfolioItem
import kotlinx.coroutines.flow.Flow

@Dao
interface PortfolioDao {

    @Query("SELECT * FROM portfolio_items ORDER BY createdAt DESC")
    fun getAllItems(): Flow<List<PortfolioItem>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertItem(item: PortfolioItem): Long

    @Update
    suspend fun updateItem(item: PortfolioItem)

    @Delete
    suspend fun deleteItem(item: PortfolioItem)

    @Query("DELETE FROM portfolio_items WHERE id = :id")
    suspend fun deleteById(id: Int)

    @Query("SELECT COUNT(*) FROM portfolio_items")
    fun getCount(): Flow<Int>
}
