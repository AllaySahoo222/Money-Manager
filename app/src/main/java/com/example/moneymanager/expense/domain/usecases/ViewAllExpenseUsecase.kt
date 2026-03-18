package com.example.moneymanager.expense.domain.usecases

import android.util.Log
import com.example.moneymanager.expense.domain.Expense
import com.example.moneymanager.expense.domain.ExpenseRepository
import javax.inject.Inject

class ViewAllExpenseUsecase @Inject constructor(private val expenseRepository: ExpenseRepository) {
    fun invoke(): List<Expense> {
        try {
            val pastExpenses: List<Expense> = expenseRepository.getAllExpense()
            Log.d("ViewAllPastExpenseUsecase", "Past expenses retrieved successfully ${pastExpenses}")
            return pastExpenses
        }
        catch (e: Exception) {
            Log.e("ViewAllPastExpenseUsecase", "Error retrieving past expenses", e)
            return emptyList()
        }
    }
}