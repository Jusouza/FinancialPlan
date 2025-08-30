package com.example.financialPlan

import com.example.financialPlan.data.ExpensesData
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map

class ExpensesRepository(
    private val expensesDao: ExpensesDAO,
    private val prefsDao: CategoryPrefsDao
) {
    val totalFlow: Flow<Long> = expensesDao.getTotal().map { it ?: 0L }

    fun expensesFlow(): Flow<List<ExpensesData>> =
        combine(expensesDao.getAll(), prefsDao.getAll()) { expenses, prefs ->
            val prefsMap = prefs.associateBy { it.categoryKey }
            expenses.map { e ->
                val category = Category.valueOf(e.categoryKey)
                val colorTag = prefsMap[e.categoryKey]?.colorTag?.let { enumValueOf<ColorTag>(it) } ?: ColorTag.BLUE
                ExpensesData(
                    id = e.id,
                    description = e.description,
                    value = e.value,
                    categoryKey = e.categoryKey
                )
            }
        }

    suspend fun addExpense(desc: String, value: Long, category: Category){
        expensesDao.insert(ExpensesEntity(description = desc, value = value, categoryKey = category.name))
    }

    suspend fun setCategoryColor(category: Category, colorTag: ColorTag) {
        prefsDao.upsert(CategoryPreferenceEntity(categoryKey = category.name, colorTag = colorTag.name))
    }

}
