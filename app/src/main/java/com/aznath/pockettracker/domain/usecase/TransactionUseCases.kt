package com.aznath.pockettracker.domain.usecase

data class TransactionUseCases(
  val addTransaction: AddTransactionUseCase,
  val getTransactions: GetTransactionsUseCase,
  val getTotalIncome: GetTotalIncomeUseCase,
  val getTotalExpense: GetTotalExpenseUseCase,
  val getMonthlyCategoryTotals: GetMonthlyCategoryTotalsUseCase,
)
