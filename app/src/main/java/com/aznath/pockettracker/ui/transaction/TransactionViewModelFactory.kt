package com.aznath.pockettracker.ui.transaction

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.aznath.pockettracker.domain.usecase.TransactionUseCases

class TransactionViewModelFactory(
  private val useCases: TransactionUseCases
) : ViewModelProvider.Factory {
  override fun <T : ViewModel> create(modelClass: Class<T>): T {
    return TransactionViewModel(useCases) as T
  }
}
