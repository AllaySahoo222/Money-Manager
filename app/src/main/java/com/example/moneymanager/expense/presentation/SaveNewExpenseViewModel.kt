package com.example.moneymanager.expense.presentation

import androidx.lifecycle.ViewModel
import com.example.moneymanager.expense.domain.Expense
import com.example.moneymanager.expense.domain.usecases.SaveNewExpenseUsecase
import dagger.hilt.android.lifecycle.HiltViewModel
import java.time.LocalDate
import java.time.LocalTime
import javax.inject.Inject

@HiltViewModel
class SaveNewExpenseViewModel @Inject constructor(private val saveNewExpenseUsecase: SaveNewExpenseUsecase) : ViewModel() {
    fun saveNewExpense(expenseAmount: Double, expenseReason: String, expenseDate: LocalDate, expenseTime: LocalTime): String {
        val expense = Expense(expense = expenseAmount, reasonOfExpenditure = expenseReason, dateOfExpenditure = expenseDate, timeOfExpenditure = expenseTime)
        return saveNewExpenseUsecase.invoke(expense)
    }
}