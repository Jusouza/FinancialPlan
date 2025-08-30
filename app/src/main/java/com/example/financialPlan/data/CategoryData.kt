package com.example.financialPlan.data

import androidx.annotation.ColorInt
import androidx.annotation.DrawableRes

data class CategoryData(
    val category: String,
    @DrawableRes val categoryIcon: Int,
    @ColorInt val categoryColor: Int,
    val isSelected: Boolean

)