package com.example.moneymanager.expense.domain

import kotlinx.coroutines.flow.StateFlow

interface ExpenseRepository {
    fun saveNewExpense(expense: Expense) : Expense
    fun getAllExpense() : StateFlow<List<Expense>>
}