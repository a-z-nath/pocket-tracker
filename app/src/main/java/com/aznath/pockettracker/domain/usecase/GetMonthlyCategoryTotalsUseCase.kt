package com.aznath.pockettracker.domain.usecase

import com.aznath.pockettracker.data.repository.TransactionRepository

class GetMonthlyCategoryTotalsUseCase(private val repo: TransactionRepository) {
  suspend operator fun invoke(monthYear: String) = repo.getMonthlyCategoryTotals(monthYear)
}