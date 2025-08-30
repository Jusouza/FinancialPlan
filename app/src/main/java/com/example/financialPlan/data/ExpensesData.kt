package com.example.financialPlan.data

data class ExpensesData (
    val id: Long,
    val description: String,
    val value: Long,
    val categoryKey: String
)