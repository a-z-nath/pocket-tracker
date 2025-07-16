package com.aznath.pockettracker.ui.transaction

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.aznath.pockettracker.data.local.entity.TransactionEntity

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddTransactionScreen(
  navController: NavController,
  viewModel: TransactionViewModel
) {
  var amount by remember { mutableStateOf("") }
  var note by remember { mutableStateOf("") }

  val predefinedCategories = mapOf(
    "Income" to "income",
    "Deposit" to "income",
    "Food" to "expense",
    "Utility" to "expense",
    "Travels" to "expense",
    "Other" to null
  )
  val categories = predefinedCategories.keys.toList()

  var selectedCategory by remember { mutableStateOf(categories.first()) }
  var type by remember { mutableStateOf(predefinedCategories[selectedCategory] ?: "expense") }
  var customCategory by remember { mutableStateOf("") }
  var expanded by remember { mutableStateOf(false) }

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
          label = { Text("Amount") },
          singleLine = true
        )

        // 🔽 Category Dropdown
        ExposedDropdownMenuBox(
          expanded = expanded,
          onExpandedChange = { expanded = !expanded }
        ) {
          OutlinedTextField(
            readOnly = true,
            value = selectedCategory,
            onValueChange = {},
            label = { Text("Category") },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
            modifier = Modifier.menuAnchor(MenuAnchorType.PrimaryNotEditable)
          )

          ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
          ) {
            categories.forEach { category ->
              DropdownMenuItem(
                text = { Text(category) },
                onClick = {
                  selectedCategory = category
                  predefinedCategories[category]?.let { inferredType ->
                    type = inferredType
                  }
                  expanded = false
                }
              )
            }
          }
        }

        // 📝 Custom input if "Other" is selected
        if (selectedCategory == "Other") {
          OutlinedTextField(
            value = customCategory,
            onValueChange = { customCategory = it },
            label = { Text("Enter custom category") }
          )
        }

        OutlinedTextField(
          value = note,
          onValueChange = { note = it },
          label = { Text("Note (optional)") },
          singleLine = false
        )

        // 🔘 Type selector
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

        // ✅ Save Button
        Button(
          onClick = {
            val amt = amount.toDoubleOrNull() ?: return@Button
            val finalCategory = if (selectedCategory == "Other") customCategory else selectedCategory

            val tx = TransactionEntity(
              amount = amt,
              category = finalCategory,
              note = note,
              type = type,
              date = System.currentTimeMillis()
            )
            viewModel.addTransaction(tx)
            navController.popBackStack()
          },
          modifier = Modifier.fillMaxWidth()
        ) {
          Text("Add Transaction")
        }
      }
    }
  )
}
