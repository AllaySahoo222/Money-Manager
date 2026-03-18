package com.example.moneymanager.expense.data

import com.example.moneymanager.expense.domain.Expense
import com.example.moneymanager.expense.domain.ExpenseRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class ExpenseRepositoryLocalImpl : ExpenseRepository {
    private val _expenseHistory = MutableStateFlow<List<Expense>>(emptyList())

    override fun saveNewExpense(expense: Expense): Expense {
        val currentList = _expenseHistory.value.toMutableList()
        currentList.add(expense)
        _expenseHistory.value = currentList
        return expense
    }

    override fun getAllExpense(): StateFlow<List<Expense>> {
        return _expenseHistory.asStateFlow()
    }
}