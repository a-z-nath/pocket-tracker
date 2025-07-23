package com.aznath.pockettracker.ui.navigation

import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.aznath.pockettracker.ui.dashboard.DashboardScreen
import com.aznath.pockettracker.ui.dashboard.DashboardViewModel
import com.aznath.pockettracker.ui.transaction.AddTransactionScreen
import com.aznath.pockettracker.ui.transaction.TransactionListScreen
import com.aznath.pockettracker.ui.transaction.TransactionViewModel

sealed class Screen(val route: String) {
  object TransactionList : Screen("transactions")
  object AddTransaction : Screen("add_transaction")
  object Dashboard : Screen("dashboard")
}

@Composable
fun AppNavGraph(
  navController: NavHostController,
  transactionViewModel: TransactionViewModel,
  dashboardViewModel: DashboardViewModel
) {
  NavHost(
    navController = navController,
    startDestination = Screen.Dashboard.route,
    enterTransition = {
      slideInVertically(initialOffsetY = { it }, animationSpec = tween(800)) + fadeIn()
    },
    exitTransition = {
      slideOutVertically(targetOffsetY = { -it }, animationSpec = tween(400)) + fadeOut()
    },
    popEnterTransition = {
      slideInVertically(initialOffsetY = { -it }, animationSpec = tween(500)) + fadeIn()
    },
    popExitTransition = {
      slideOutVertically(targetOffsetY = { it }, animationSpec = tween(400)) + fadeOut()
    }
  ) {
    composable(Screen.TransactionList.route) {
      TransactionListScreen(navController, transactionViewModel)
    }
    composable(Screen.AddTransaction.route) {
      AddTransactionScreen(navController, transactionViewModel)
    }
    composable(Screen.Dashboard.route) {
      DashboardScreen(dashboardViewModel)
    }
  }
}
