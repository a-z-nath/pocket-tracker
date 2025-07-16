package com.aznath.pockettracker.ui.transaction

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aznath.pockettracker.data.local.entity.TransactionEntity
import com.aznath.pockettracker.domain.usecase.TransactionUseCases
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class TransactionViewModel(
  private val useCases: TransactionUseCases
) : ViewModel() {

  private val _transactions = MutableStateFlow<List<TransactionEntity>>(emptyList())
  val transactions = _transactions.asStateFlow()

  init {
    loadTransactions()
  }

  private fun loadTransactions() {
    useCases.getTransactions().observeForever {
      _transactions.value = it
    }
  }

  fun addTransaction(transaction: TransactionEntity) {
    viewModelScope.launch {
      useCases.addTransaction(transaction)
    }
  }
}
