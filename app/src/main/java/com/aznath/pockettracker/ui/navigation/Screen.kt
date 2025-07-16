package com.aznath.pockettracker.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.aznath.pockettracker.ui.transaction.AddTransactionScreen
import com.aznath.pockettracker.ui.transaction.TransactionListScreen
import com.aznath.pockettracker.ui.transaction.TransactionViewModel

sealed class Screen(val route: String) {
  object TransactionList : Screen("transactions")
  object AddTransaction : Screen("add_transaction")
}

@Composable
fun AppNavGraph(
  navController: NavHostController,
  viewModel: TransactionViewModel
) {
  NavHost(
    navController = navController,
    startDestination = Screen.TransactionList.route
  ) {
    composable(Screen.TransactionList.route) {
      TransactionListScreen(navController, viewModel)
    }
    composable(Screen.AddTransaction.route) {
      AddTransactionScreen(navController, viewModel)
    }
  }
}
