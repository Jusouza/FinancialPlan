package com.example.financialPlan.utils

import androidx.room.TypeConverter
import com.example.financialPlan.Category
import com.example.financialPlan.ColorTag

class Converters {

    @TypeConverter
    fun fromCategory(category: Category): String = category.name
    @TypeConverter
    fun toCategory(name: String): Category = enumValueOf(name)

    @TypeConverter
    fun fromColorTag(color: ColorTag): String = color.name
    @TypeConverter
    fun toColorTag(name: String): ColorTag = enumValueOf(name)
}