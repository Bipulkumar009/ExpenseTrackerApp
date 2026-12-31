package com.example.myexpensetracker.data.room_database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "transections")
data class TransactionItem(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val amount: Double,
    val date: Long,
    val description: String,
    val category: String,
    val transactionType: String
)
