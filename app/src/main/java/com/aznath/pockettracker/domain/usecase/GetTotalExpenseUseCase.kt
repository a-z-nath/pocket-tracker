package com.aznath.pockettracker.domain.usecase

import com.aznath.pockettracker.data.repository.TransactionRepository


class GetTotalExpenseUseCase(private val repo: TransactionRepository) {
  suspend operator fun invoke() = repo.getTotalExpense()
}