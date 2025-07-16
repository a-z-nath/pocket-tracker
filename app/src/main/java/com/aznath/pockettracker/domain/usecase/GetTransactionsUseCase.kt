package com.aznath.pockettracker.domain.usecase

import com.aznath.pockettracker.data.repository.TransactionRepository

class GetTransactionsUseCase(private val repo: TransactionRepository) {
  operator fun invoke() = repo.getAllTransactions()
}
