package com.example.moneymanager.expense.domain.usecases

import android.util.Log
import com.example.moneymanager.expense.domain.Expense
import com.example.moneymanager.expense.domain.ExpenseRepository
import javax.inject.Inject

class SaveNewExpenseUsecase @Inject constructor(private val expenseRepository: ExpenseRepository) {
    fun invoke(expense: Expense): String {
        try{
            val result = expenseRepository.saveNewExpense(expense)
            Log.d("CreateNewExpenseUsecase", "Expense of ${result.expense} saved successfully")
            return "Expense of ${result.expense} saved successfully"
        }
        catch (e: Exception) {
            Log.e("CreateNewExpenseUsecase", "Error saving new expense", e)
            return "Error saving new expense ${e.message}"
        }
    }
}