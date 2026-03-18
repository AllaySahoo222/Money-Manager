package com.example.moneymanager.expense.data.di

import com.example.moneymanager.expense.data.ExpenseRepositoryLocalImpl
import com.example.moneymanager.expense.domain.ExpenseRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class ExpenseModule {
    @Provides
    @Singleton
    fun provideExpenseRepository(): ExpenseRepository {
        return ExpenseRepositoryLocalImpl()
    }
}