package com.aznath.pockettracker.ui.transaction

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
import com.aznath.pockettracker.data.local.entity.TransactionEntity
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TransactionListScreen(viewModel: TransactionViewModel) {
  val transactions by viewModel.transactions.collectAsState()

  Scaffold(
    topBar = { TopAppBar(title = { Text("PocketTrack") }) },
    floatingActionButton = {
      FloatingActionButton(onClick = {
        viewModel.addTransaction(
          TransactionEntity(
            amount = 100.0,
            type = "expense",
            category = "Food",
            date = System.currentTimeMillis(),
            note = "Lunch"
          )
        )
      }) {
        Text("+", style = MaterialTheme.typography.displayMedium)
      }
    }
  ) { it ->
    LazyColumn(modifier = Modifier.padding(it)) {
      items(transactions) {tx ->
        Text("₹${tx.amount} - ${tx.category} (${tx.type})")
      }
    }
  }
}

@Composable
fun TransactionItem(transaction: TransactionEntity) {
  Text(text = transaction.toString())

}