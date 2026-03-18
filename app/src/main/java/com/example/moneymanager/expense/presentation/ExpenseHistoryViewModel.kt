package com.example.moneymanager.expense.presentation

import androidx.lifecycle.ViewModel
import com.example.moneymanager.expense.domain.Expense
import com.example.moneymanager.expense.domain.usecases.ViewAllExpenseUsecase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class ExpenseHistoryViewModel @Inject constructor(private val viewAllExpenseUsecase: ViewAllExpenseUsecase) : ViewModel() {

    fun getAllExpense(): List<Expense> {
        if (viewAllExpenseUsecase.invoke().isNotEmpty()) {
            return viewAllExpenseUsecase.invoke()
        }
        return emptyList()
    }
}