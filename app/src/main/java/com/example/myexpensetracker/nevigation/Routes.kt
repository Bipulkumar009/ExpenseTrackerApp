package com.example.myexpensetracker.ui.navigation

import kotlinx.serialization.Serializable

sealed class Routes {

    @Serializable
    data object HomeScreen : Routes()

    @Serializable
    data object TransactionScreen : Routes()

    @Serializable
    data object AddTransactionScreen : Routes()

    @Serializable
    data class TransactionDetailScreen(val transactionId: Int) : Routes()

    @Serializable
    data object LoginScreen : Routes()

    @Serializable
    data object SignupScreen : Routes()
}