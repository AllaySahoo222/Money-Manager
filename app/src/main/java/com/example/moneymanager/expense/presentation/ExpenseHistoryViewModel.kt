package com.example.moneymanager.expense.presentation

import androidx.lifecycle.ViewModel
import com.example.moneymanager.expense.domain.Expense
import com.example.moneymanager.expense.domain.usecases.ViewAllExpenseUsecase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

@HiltViewModel
class ExpenseHistoryViewModel @Inject constructor(private val viewAllExpenseUsecase: ViewAllExpenseUsecase) : ViewModel() {
    val expenses: StateFlow<List<Expense>> = viewAllExpenseUsecase.invoke()
}