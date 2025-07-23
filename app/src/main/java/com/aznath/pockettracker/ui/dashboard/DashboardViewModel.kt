package com.aznath.pockettracker.ui.dashboard

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aznath.pockettracker.domain.usecase.TransactionUseCases
import kotlinx.coroutines.launch

class DashboardViewModel(
  private val useCases: TransactionUseCases
) : ViewModel() {

  private val _totalIncome = mutableDoubleStateOf(0.0)
  val totalIncome: State<Double> = _totalIncome

  private val _totalExpense = mutableDoubleStateOf(0.0)
  val totalExpense: State<Double> = _totalExpense

  init {
    viewModelScope.launch {
      _totalIncome.doubleValue = useCases.getTotalIncome()
      _totalExpense.doubleValue = useCases.getTotalExpense()
    }
  }

  val balance: Double
    get() = totalIncome.value - totalExpense.value
}
