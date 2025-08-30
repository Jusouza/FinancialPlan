package com.example.financialPlan.data

data class TotalExpensesData(
    val expenseId: Long,
    val totalExpenses: Long,
    val categoryList: List<CategoryData>,
    val expensesList: List<ExpensesData>
)
