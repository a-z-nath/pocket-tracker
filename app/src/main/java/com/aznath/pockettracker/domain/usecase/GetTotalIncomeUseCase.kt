package com.aznath.pockettracker.domain.usecase

import com.aznath.pockettracker.data.repository.TransactionRepository

class GetTotalIncomeUseCase(private val repo: TransactionRepository) {
  suspend operator fun invoke() = repo.getTotalIncome()
}