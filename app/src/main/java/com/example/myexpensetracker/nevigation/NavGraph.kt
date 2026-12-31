package com.example.myexpensetracker.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.myexpensetracker.authentication.AuthViewModel
import com.example.myexpensetracker.ui.screens.AddTransactionScreen
import com.example.myexpensetracker.ui.screens.HomeScreen
import com.example.myexpensetracker.ui.screens.LoginScreen
import com.example.myexpensetracker.ui.screens.SignupScreen
import com.example.myexpensetracker.ui.screens.TransactionDetailScreen
import com.example.myexpensetracker.ui.screens.TransactionScreen
import com.example.myexpensetracker.viewmodel.TransactionViewModel

@Composable
fun NavGraph(
    viewModel: TransactionViewModel,
    authViewModel: AuthViewModel
) {
    val navController = rememberNavController()
    val startDestination: Routes = if (authViewModel.isUserLoggedIn) {
        Routes.HomeScreen
    } else {
        Routes.LoginScreen
    }

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable<Routes.LoginScreen> {
            LoginScreen(
                authViewModel = authViewModel,
                onLoginSuccess = {
                    navController.navigate(Routes.HomeScreen) {
                        popUpTo(Routes.LoginScreen) { inclusive = true }
                    }
                },
                onSignupClick = {
                    authViewModel.clearMessages()
                    navController.navigate(Routes.SignupScreen)
                }
            )
        }

        composable<Routes.SignupScreen> {
            SignupScreen(
                authViewModel = authViewModel,
                onSignupSuccess = {
                    navController.navigate(Routes.HomeScreen) {
                        popUpTo(Routes.LoginScreen) { inclusive = true }
                    }
                },
                onLoginClick = {
                    authViewModel.clearMessages()
                    navController.popBackStack()
                }
            )
        }

        composable<Routes.HomeScreen> {
            HomeScreen(
                navController = navController,
                viewModel = viewModel,
                onLogout = {
                    authViewModel.logout()
                    navController.navigate(Routes.LoginScreen) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }

        composable<Routes.TransactionScreen> {
            TransactionScreen(
                navController = navController,
                viewModel = viewModel
            )
        }

        composable<Routes.AddTransactionScreen> {
            AddTransactionScreen(
                navController = navController,
                viewModel = viewModel
            )
        }

        composable<Routes.TransactionDetailScreen> { backStackEntry ->
            val args = backStackEntry.toRoute<Routes.TransactionDetailScreen>()
            TransactionDetailScreen(
                transactionId = args.transactionId,
                navController = navController,
                viewModel = viewModel
            )
        }
    }
}