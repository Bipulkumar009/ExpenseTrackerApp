package com.example.myexpensetracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.lifecycle.ViewModelProvider
import com.example.myexpensetracker.authentication.AuthViewModel
import com.example.myexpensetracker.ui.navigation.NavGraph
import com.example.myexpensetracker.ui.theme.MyExpenseTrackerTheme
import com.example.myexpensetracker.viewmodel.TransactionViewModel
import com.example.myexpensetracker.viewmodel.TransactionViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val viewModelFactory = TransactionViewModelFactory(application)
        val viewModel = ViewModelProvider(this, viewModelFactory)[TransactionViewModel::class.java]
        val authViewModel: AuthViewModel by viewModels()

        setContent {
            MyExpenseTrackerTheme {
                NavGraph(viewModel = viewModel, authViewModel = authViewModel)
            }
        }
    }
}