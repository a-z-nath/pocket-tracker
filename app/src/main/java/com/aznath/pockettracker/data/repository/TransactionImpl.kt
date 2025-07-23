package com.aznath.pockettracker.data.repository

import androidx.lifecycle.LiveData
import com.aznath.pockettracker.data.local.dao.TransactionDao
import com.aznath.pockettracker.data.local.entity.TransactionEntity
import com.aznath.pockettracker.data.local.model.CategoryTotal

class TransactionRepositoryImpl(
  private val dao: TransactionDao
) : TransactionRepository {

  override suspend fun addTransaction(transaction: TransactionEntity) {
    dao.insert(transaction)
  }

  override fun getAllTransactions(): LiveData<List<TransactionEntity>> {
    return dao.getAllTransactions()
  }
  override suspend fun getTotalIncome(): Double = dao.getTotalIncome() ?: 0.0
  override suspend fun getTotalExpense(): Double = dao.getTotalExpense() ?: 0.0
  override suspend fun getMonthlyCategoryTotals(monthYear: String): List<CategoryTotal> = dao.getMonthlyCategoryTotals(monthYear)
}
