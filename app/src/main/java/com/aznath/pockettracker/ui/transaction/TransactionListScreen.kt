package com.aznath.pockettracker.ui.transaction

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.aznath.pockettracker.ui.navigation.Screen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TransactionListScreen(
  navController: NavController,
  viewModel: TransactionViewModel
) {
  val transactions by viewModel.transactions.collectAsState()

  Scaffold(
    topBar = { TopAppBar(title = { Text("PocketTrack") }) },
    floatingActionButton = {
      FloatingActionButton(onClick = {
        navController.navigate(Screen.AddTransaction.route) // ✅ Open custom screen
      }) {
        Text("+")
      }
    }
  ) { padding ->
    Column {
      Button(
        onClick = {navController.navigate(Screen.Dashboard.route)}
      ) {
        Text(
          "Dashboard",
          modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
          style = MaterialTheme.typography.titleMedium,
          color = Color.White,
        )
      }
      LazyColumn(modifier = Modifier.padding(padding)) {
        items(transactions) { tx ->
          Box(modifier = Modifier.padding(vertical = 8.dp)) {
            TransactionItemCard(tx)
          }
        }
      }
    }
  }
}