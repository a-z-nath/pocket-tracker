package com.aznath.pockettracker.ui.dashboard

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.runtime.getValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun DashboardScreen(viewModel: DashboardViewModel) {
  val income by viewModel.totalIncome
  val expense by viewModel.totalExpense
  val balance = viewModel.balance

  Column(modifier = Modifier
    .fillMaxSize()
    .padding(24.dp),
    verticalArrangement = Arrangement.spacedBy(20.dp)
  ) {
    Text("📊 Summary", style = MaterialTheme.typography.headlineSmall)

    StatCard("Total Income", income, Color(0xFF2E7D32))
    StatCard("Total Expense", expense, Color(0xFFC62828))
    StatCard("Balance", balance, if (balance >= 0) Color(0xFF0277BD) else Color.Red)

    // You can later add: PieChart(categories), etc.
  }
}

@Composable
fun StatCard(title: String, amount: Double, color: Color) {
  Card(
    modifier = Modifier.fillMaxWidth(),
    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.onSurface)
  ) {
    Column(Modifier.padding(16.dp)) {
      Text(title, color = color, style = MaterialTheme.typography.titleMedium)
      Spacer(Modifier.height(4.dp))
      Text("₹%.2f".format(amount), style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold, color = color)
    }
  }
}
