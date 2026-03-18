package com.example.moneymanager

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.compose.ui.Modifier
import com.example.moneymanager.expense.presentation.ExpenseHistoryScreen
import com.example.moneymanager.expense.presentation.SaveNewExpenseScreen
import com.example.moneymanager.navigation.Routes
import com.example.moneymanager.ui.theme.MoneyManagerTheme
import com.example.moneymanager.ui.theme.components.BottomBar
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MoneyManagerTheme {
                val navController = rememberNavController()
                val navBackStackEntry = navController.currentBackStackEntryAsState()
                val currentRoute = navBackStackEntry.value?.destination?.route

                Scaffold(
                    bottomBar = {
                        BottomBar(
                            currentRoute = currentRoute,
                            onAddExpenseClick = {
                                navController.navigate(Routes.SaveNewExpenseScreen.route) {
                                    popUpTo(navController.graph.startDestinationId) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            onViewAllExpensesClick = {
                                navController.navigate(Routes.ExpenseHistoryScreen.route) {
                                    popUpTo(navController.graph.startDestinationId) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        )
                    }
                ) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = Routes.SaveNewExpenseScreen.route,
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        composable(route = Routes.SaveNewExpenseScreen.route) {
                            SaveNewExpenseScreen()
                        }
                        composable(route = Routes.ExpenseHistoryScreen.route) {
                            ExpenseHistoryScreen()
                        }
                    }
                }
            }
        }
    }
}