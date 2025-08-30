package com.example.financialPlan

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface ExpensesDAO {
    @Insert suspend fun insert(expensesEntity: ExpensesEntity)

    @Query("SELECT * FROM expenses ORDER BY createdAt DESC")
    fun getAll(): Flow<List<ExpensesEntity>>

    @Query("SELECT * FROM expenses WHERE categoryKey=:key ORDER BY createdAt DESC")
    fun getByCategory(key: String): Flow<List<ExpensesEntity>>

    @Query("SELECT SUM(value) FROM expenses")
    fun getTotal(): Flow<Long?>
}