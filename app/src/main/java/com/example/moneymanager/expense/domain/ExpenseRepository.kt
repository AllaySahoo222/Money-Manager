package com.example.moneymanager.expense.domain

interface ExpenseRepository {
    fun saveNewExpense(expense: Expense) : Expense
}