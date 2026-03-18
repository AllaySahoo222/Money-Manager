package com.example.moneymanager.navigation

sealed class Routes(val route: String) {
    object SaveNewExpenseScreen : Routes("save_new_expense_screen")
    object ExpenseHistoryScreen : Routes("expense_history_screen")
}