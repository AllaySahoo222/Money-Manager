package com.example.moneymanager.ui.theme.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CurrencyRupee
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.example.moneymanager.navigation.Routes

@Composable
fun BottomBar(
    currentRoute: String?,
    onAddExpenseClick: () -> Unit,
    onViewAllExpensesClick: () -> Unit,
) {
    NavigationBar(
        containerColor = MaterialTheme.colorScheme.surfaceVariant
    ) {
        NavigationBarItem(
            icon = {
                Icon(
                    imageVector = Icons.Filled.CurrencyRupee,
                    contentDescription = "Add New Expense"
                )
            },
            label = { Text("Add Expense") },
            selected = currentRoute == Routes.SaveNewExpenseScreen.route,
            onClick = onAddExpenseClick
        )

        NavigationBarItem(
            icon = {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.List,
                    contentDescription = "View All Expenses"
                )
            },
            label = { Text("History") },
            selected = currentRoute == Routes.ExpenseHistoryScreen.route,
            onClick = onViewAllExpensesClick
        )
    }
}