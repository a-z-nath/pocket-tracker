package com.aznath.pockettracker.data.repository

import androidx.lifecycle.LiveData
import com.aznath.pockettracker.data.local.dao.TransactionDao
import com.aznath.pockettracker.data.local.entity.TransactionEntity

class TransactionRepositoryImpl(
  private val dao: TransactionDao
) : TransactionRepository {

  override suspend fun addTransaction(transaction: TransactionEntity) {
    dao.insert(transaction)
  }

  override fun getAllTransactions(): LiveData<List<TransactionEntity>> {
    return dao.getAllTransactions()
  }
}
