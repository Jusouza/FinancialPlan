package com.example.financialPlan

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.financialPlan.utils.Converters

@Database(entities = [ExpensesEntity::class, CategoryPreferenceEntity::class], version = 1)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun expensesDao(): ExpensesDAO
    abstract fun categoryPrefsDao(): CategoryPrefsDao
}