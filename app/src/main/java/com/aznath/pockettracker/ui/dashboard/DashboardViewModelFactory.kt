package com.aznath.pockettracker.ui.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.aznath.pockettracker.domain.usecase.TransactionUseCases

class DashboardViewModelFactory(
  private val useCases: TransactionUseCases
) : ViewModelProvider.Factory {
  override fun <T : ViewModel> create(modelClass: Class<T>): T {
    return DashboardViewModel(useCases) as T
  }
}