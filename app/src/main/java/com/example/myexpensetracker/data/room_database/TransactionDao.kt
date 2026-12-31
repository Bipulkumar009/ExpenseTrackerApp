package com.example.myexpensetracker.data.room_database

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface TransactionDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(transaction: TransactionItem)

    @Update
    suspend fun update(transaction: TransactionItem)

    @Delete
    suspend fun delete(transaction: TransactionItem)

    @Query("SELECT * FROM transections ORDER BY id DESC")
    fun getAllTransactions(): Flow<List<TransactionItem>>

    @Query("SELECT * FROM transections WHERE date BETWEEN :startOfMonth AND :endOfMonth ORDER BY date DESC")
    fun getTransactionsByDateRange(startOfMonth: Long, endOfMonth: Long): Flow<List<TransactionItem>>
}