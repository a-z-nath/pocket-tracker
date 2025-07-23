package com.aznath.pockettracker.data.local.dao

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.aznath.pockettracker.data.local.entity.TransactionEntity
import com.aznath.pockettracker.data.local.model.CategoryTotal

@Dao
interface TransactionDao {

  @Insert
  suspend fun insert(transaction: TransactionEntity)

  @Query("SELECT * FROM transactions ORDER BY date DESC")
  fun getAllTransactions(): LiveData<List<TransactionEntity>>

  @Query("SELECT SUM(amount) FROM transactions WHERE type = 'income'")
  suspend fun getTotalIncome(): Double?

  @Query("SELECT SUM(amount) FROM transactions WHERE type = 'expense'")
  suspend fun getTotalExpense(): Double?

  @Query("""
    SELECT category, SUM(amount) as total 
    FROM transactions 
    WHERE strftime('%m-%Y', date / 1000, 'unixepoch') = :monthYear 
    GROUP BY category
""")
  suspend fun getMonthlyCategoryTotals(monthYear: String): List<CategoryTotal>
}
