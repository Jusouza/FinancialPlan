package com.example.financialPlan

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey
import com.example.financialPlan.data.CategoryData

@Entity(tableName = "expenses")
data class ExpensesEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val description: String,
    val value: Long,
    val categoryKey: String,
    val createdAt: Long = System.currentTimeMillis()
)