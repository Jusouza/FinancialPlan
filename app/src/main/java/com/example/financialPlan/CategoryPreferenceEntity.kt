package com.example.financialPlan

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "category_prefs")
data class CategoryPreferenceEntity(
    @PrimaryKey val categoryKey: String,
    val colorTag: String
)