package com.aznath.pockettracker.ui.transaction


import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.aznath.pockettracker.data.local.entity.TransactionEntity
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun TransactionItemCard(tx: TransactionEntity) {
  val formattedDate = remember(tx.date) {
    SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(Date(tx.date))
  }

  val amountColor = if (tx.type == "income") Color(0xFF2E7D32) else Color(0xFFC62828)
  val typeLabel = if (tx.type == "income") "INCOME" else "EXPENSE"

  Card(
    modifier = Modifier.fillMaxWidth(),
    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
    elevation = CardDefaults.cardElevation(2.dp)
  ) {
    Column(modifier = Modifier.padding(16.dp)) {
      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
        modifier = Modifier.fillMaxWidth()
      ) {
        Text(
          text = tx.category,
          style = MaterialTheme.typography.titleMedium,
          fontWeight = FontWeight.Bold
        )

        Text(
          text = formattedDate,
          style = MaterialTheme.typography.labelMedium,
          color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
        )
      }

      Spacer(modifier = Modifier.height(4.dp))

      Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.fillMaxWidth()
      ) {
        Text(
          text = "₹%.2f".format(tx.amount),
          style = MaterialTheme.typography.titleLarge,
          color = amountColor,
          fontWeight = FontWeight.SemiBold
        )

        Spacer(modifier = Modifier.width(16.dp))

        Text(
          text = typeLabel,
          style = MaterialTheme.typography.labelLarge,
          color = amountColor,
          modifier = Modifier
            .padding(horizontal = 8.dp, vertical = 2.dp)
            .border(1.dp, amountColor, MaterialTheme.shapes.small)
            .padding(horizontal = 6.dp, vertical = 2.dp)
        )
      }

      tx.note?.takeIf { it.isNotBlank() }?.let {
        Spacer(modifier = Modifier.height(6.dp))
        Text(
          text = it,
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant
        )
      }
    }
  }
}