package com.mindmatrix.kashtakala.data.db

import androidx.room.*
import com.mindmatrix.kashtakala.data.model.Estimate
import kotlinx.coroutines.flow.Flow

@Dao
interface EstimateDao {

    @Query("SELECT * FROM estimates ORDER BY createdAt DESC")
    fun getAllEstimates(): Flow<List<Estimate>>

    @Query("SELECT * FROM estimates ORDER BY createdAt DESC LIMIT 5")
    fun getRecentEstimates(): Flow<List<Estimate>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertEstimate(estimate: Estimate): Long

    @Delete
    suspend fun deleteEstimate(estimate: Estimate)

    @Query("DELETE FROM estimates WHERE id = :id")
    suspend fun deleteById(id: Int)

    @Query("SELECT COUNT(*) FROM estimates")
    fun getCount(): Flow<Int>
}
