package com.example.moneymanager.expense.data

import com.example.moneymanager.expense.domain.Expense
import com.example.moneymanager.expense.domain.ExpenseRepository

class ExpenseRepositoryLocalImpl : ExpenseRepository {
    var _expenseHistory: MutableList<Expense> = mutableListOf()
    val expenseHistory: List<Expense> = _expenseHistory

    override fun saveNewExpense(expense: Expense): Expense {
        _expenseHistory.add(expense)
        return expenseHistory.last()
    }
}