package com.aznath.pockettracker.data.repository

import androidx.lifecycle.LiveData
import com.aznath.pockettracker.data.local.entity.TransactionEntity

interface TransactionRepository {
  suspend fun addTransaction(transaction: TransactionEntity)
  fun getAllTransactions(): LiveData<List<TransactionEntity>>
}
