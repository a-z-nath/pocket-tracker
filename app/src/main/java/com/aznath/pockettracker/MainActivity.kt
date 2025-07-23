package com.aznath.pockettracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.compose.rememberNavController
import com.aznath.pockettracker.data.local.db.AppDatabase
import com.aznath.pockettracker.data.repository.TransactionRepositoryImpl
import com.aznath.pockettracker.domain.usecase.AddTransactionUseCase
import com.aznath.pockettracker.domain.usecase.GetMonthlyCategoryTotalsUseCase
import com.aznath.pockettracker.domain.usecase.GetTotalExpenseUseCase
import com.aznath.pockettracker.domain.usecase.GetTotalIncomeUseCase
import com.aznath.pockettracker.domain.usecase.GetTransactionsUseCase
import com.aznath.pockettracker.domain.usecase.TransactionUseCases
import com.aznath.pockettracker.ui.dashboard.DashboardViewModel
import com.aznath.pockettracker.ui.dashboard.DashboardViewModelFactory
import com.aznath.pockettracker.ui.navigation.AppNavGraph
import com.aznath.pockettracker.ui.theme.PocketTrackerTheme
import com.aznath.pockettracker.ui.transaction.TransactionViewModel
import com.aznath.pockettracker.ui.transaction.TransactionViewModelFactory

class MainActivity : ComponentActivity() {

  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)

    // Manual Dependency Injection setup
    val dao = AppDatabase.getInstance(this).transactionDao()
    val repo = TransactionRepositoryImpl(dao)
    val useCases = TransactionUseCases(
      addTransaction = AddTransactionUseCase(repo),
      getTransactions = GetTransactionsUseCase(repo),
      getMonthlyCategoryTotals = GetMonthlyCategoryTotalsUseCase(repo),
      getTotalIncome = GetTotalIncomeUseCase(repo),
      getTotalExpense = GetTotalExpenseUseCase(repo)
    )
    val factory = TransactionViewModelFactory(useCases)
    val transactionViewModel = ViewModelProvider(this, factory)[TransactionViewModel::class.java]

    val dashboardFactory = DashboardViewModelFactory(useCases)
    val dashboardViewModel = ViewModelProvider(this, dashboardFactory)[DashboardViewModel::class.java]


    setContent {
      PocketTrackerTheme {
        val navController = rememberNavController()
        AppNavGraph(
          navController = navController,
          transactionViewModel = transactionViewModel,
          dashboardViewModel = dashboardViewModel
        )

      }
    }
  }
}


@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
  Text(
    text = "Hello $name!",
    modifier = modifier
  )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
  PocketTrackerTheme {
    Greeting("Android")
  }
}