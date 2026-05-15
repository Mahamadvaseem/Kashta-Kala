package com.mindmatrix.kashtakala.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.mindmatrix.kashtakala.data.model.Estimate
import com.mindmatrix.kashtakala.data.model.PortfolioItem

@Database(
    entities = [Estimate::class, PortfolioItem::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun estimateDao(): EstimateDao
    abstract fun portfolioDao(): PortfolioDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "kashta_kala_db"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
