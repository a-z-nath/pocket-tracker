package com.aznath.pockettracker.ui.transaction

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.aznath.pockettracker.data.local.entity.TransactionEntity
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddTransactionScreen(
  navController: NavController,
  viewModel: TransactionViewModel
) {
  var amount by remember { mutableStateOf("") }
  var category by remember { mutableStateOf("") }
  var note by remember { mutableStateOf("") }
  var type by remember { mutableStateOf("expense") }

  Scaffold(
    topBar = { TopAppBar(title = { Text("Add Transaction") }) },
    content = { padding ->
      Column(
        modifier = Modifier
          .padding(padding)
          .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
      ) {
        OutlinedTextField(
          value = amount,
          onValueChange = { amount = it },
          label = { Text("Amount") }
        )
        OutlinedTextField(
          value = category,
          onValueChange = { category = it },
          label = { Text("Category") }
        )
        OutlinedTextField(
          value = note,
          onValueChange = { note = it },
          label = { Text("Note (optional)") }
        )

        Row {
          RadioButton(
            selected = type == "expense",
            onClick = { type = "expense" }
          )
          Text("Expense")
          Spacer(modifier = Modifier.width(8.dp))
          RadioButton(
            selected = type == "income",
            onClick = { type = "income" }
          )
          Text("Income")
        }

        Button(
          onClick = {
            val amt = amount.toDoubleOrNull() ?: return@Button
            val tx = TransactionEntity(
              amount = amt,
              category = category,
              note = note,
              type = type,
              date = System.currentTimeMillis()
            )
            viewModel.addTransaction(tx)
            navController.popBackStack() // Go back to list
          },
          modifier = Modifier.fillMaxWidth()
        ) {
          Text("Add Transaction")
        }
      }
    }
  )
}
