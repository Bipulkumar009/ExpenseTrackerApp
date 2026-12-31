package com.example.myexpensetracker.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.myexpensetracker.data.room_database.TransactionDatabase
import com.example.myexpensetracker.data.room_database.TransactionItem
import com.example.myexpensetracker.repository.TransactionRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class TransactionViewModel(application: Application) : AndroidViewModel(application) {
    private val dao = TransactionDatabase.getDatabase(application).transactionDao()
    private val repository = TransactionRepository(dao)

    val allTransactions: StateFlow<List<TransactionItem>> = repository.getAllTransactions().stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        emptyList()
    )

        fun addTask(transaction: TransactionItem) {
        viewModelScope.launch {
            repository.insert(transaction)
        }
    }

    fun updateTask(transaction: TransactionItem) {
        viewModelScope.launch {
            repository.update(transaction)
        }
    }

    fun deleteTask(transaction: TransactionItem) {
        viewModelScope.launch {
            repository.delete(transaction)
        }
    }
}