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
    startDestination = Screen.TransactionList.route,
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
      TransactionListScreen(navController, viewModel)
    }
    composable(Screen.AddTransaction.route) {
      AddTransactionScreen(navController, viewModel)
    }
  }
}
