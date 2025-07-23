package com.aznath.pockettracker.data.repository

import androidx.lifecycle.LiveData
import com.aznath.pockettracker.data.local.entity.TransactionEntity
import com.aznath.pockettracker.data.local.model.CategoryTotal

interface TransactionRepository {
  suspend fun addTransaction(transaction: TransactionEntity)
  fun getAllTransactions(): LiveData<List<TransactionEntity>>
  suspend fun getTotalIncome(): Double
  suspend fun getTotalExpense(): Double
  suspend fun getMonthlyCategoryTotals(monthYear: String): List<CategoryTotal>
}
