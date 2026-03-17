package com.example.moneymanager.expense.domain

import java.time.LocalDate
import java.time.LocalTime

data class Expense(
    val expense: Double = 0.00,
    val reasonOfExpenditure: String = "",
    val dateOfExpenditure: LocalDate,
    val timeOfExpenditure: LocalTime
)
