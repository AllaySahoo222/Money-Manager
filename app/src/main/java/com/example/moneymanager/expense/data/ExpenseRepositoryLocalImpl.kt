package com.example.moneymanager.expense.data

import com.example.moneymanager.expense.domain.Expense
import com.example.moneymanager.expense.domain.ExpenseRepository
import java.time.LocalDate
import java.time.LocalTime

class ExpenseRepositoryLocalImpl : ExpenseRepository {
    var _expenseHistory: MutableList<Expense> = mutableListOf()
    val expenseHistory: List<Expense> = _expenseHistory

    override fun saveNewExpense(expense: Expense): Expense {
        _expenseHistory.add(expense)
        return expenseHistory.last()
    }

    override fun getAllExpense(): List<Expense> {
        return expenseHistory
    }
}