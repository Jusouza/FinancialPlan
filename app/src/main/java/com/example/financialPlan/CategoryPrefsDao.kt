package com.example.financialPlan

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface CategoryPrefsDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(pref: CategoryPreferenceEntity)

    @Query("SELECT * FROM category_prefs")
    fun getAll(): Flow<List<CategoryPreferenceEntity>>

    @Query("SELECT * FROM category_prefs WHERE categoryKey=:key LIMIT 1")
    fun get(key: String): Flow<CategoryPreferenceEntity>
}