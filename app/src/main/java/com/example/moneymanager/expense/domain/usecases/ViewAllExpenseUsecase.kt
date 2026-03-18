package com.example.moneymanager.expense.domain.usecases

import android.util.Log
import com.example.moneymanager.expense.domain.Expense
import com.example.moneymanager.expense.domain.ExpenseRepository
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

class ViewAllExpenseUsecase @Inject constructor(private val expenseRepository: ExpenseRepository) {
    fun invoke(): StateFlow<List<Expense>> {
        return expenseRepository.getAllExpense()
    }
}