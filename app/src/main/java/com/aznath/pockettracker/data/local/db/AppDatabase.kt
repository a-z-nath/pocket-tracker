package com.aznath.pockettracker.data.local.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.aznath.pockettracker.data.local.dao.TransactionDao
import com.aznath.pockettracker.data.local.entity.TransactionEntity

@Database(
  entities = [TransactionEntity::class],
  version = 1,
  exportSchema = false
)
abstract class AppDatabase: RoomDatabase() {
  abstract fun transactionDao(): TransactionDao

  companion object {
    @Volatile private var INSTANCE: AppDatabase? = null

    fun getInstance(context: Context): AppDatabase {
      return INSTANCE ?: synchronized(this) {
        Room.databaseBuilder(context, AppDatabase::class.java, "pockettrack_db")
          .build().also { INSTANCE = it }
      }
    }
  }
}