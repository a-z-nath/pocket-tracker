package com.aznath.pockettracker.domain.usecase

import com.aznath.pockettracker.data.local.entity.TransactionEntity
import com.aznath.pockettracker.data.repository.TransactionRepository

class AddTransactionUseCase(private val repo: TransactionRepository) {
  suspend operator fun invoke(transaction: TransactionEntity) {
    repo.addTransaction(transaction)
  }
}
