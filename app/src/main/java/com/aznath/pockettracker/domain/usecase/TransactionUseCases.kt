package com.aznath.pockettracker.domain.usecase

data class TransactionUseCases(
  val addTransaction: AddTransactionUseCase,
  val getTransactions: GetTransactionsUseCase
)
