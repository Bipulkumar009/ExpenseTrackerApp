package com.example.myexpensetracker.repository

import com.example.myexpensetracker.data.room_database.TransactionDao
import com.example.myexpensetracker.data.room_database.TransactionItem
import kotlinx.coroutines.flow.Flow

class TransactionRepository(private val dao : TransactionDao) {

    fun getAllTransactions() : Flow<List<TransactionItem>> {
        return dao.getAllTransactions()
    }

    fun getTransactionsByDateRange(startOfMonth: Long, endOfMonth: Long): Flow<List<TransactionItem>> {
        return dao.getTransactionsByDateRange(startOfMonth, endOfMonth)
    }

    suspend fun insert(transaction : TransactionItem) = dao.insert(transaction)

    suspend fun update(transaction : TransactionItem) = dao.update(transaction)

    suspend fun delete(transaction : TransactionItem) = dao.delete(transaction)
}