package com.aznath.pockettracker.data.local.dao

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.aznath.pockettracker.data.local.entity.TransactionEntity

@Dao
interface TransactionDao {

  @Insert
  suspend fun insert(transaction: TransactionEntity)

  @Query("SELECT * FROM transactions ORDER BY date DESC")
  fun getAllTransactions(): LiveData<List<TransactionEntity>>
}
