package com.example.myexpensetracker.authentication

import android.util.Patterns
import androidx.lifecycle.ViewModel
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class AuthUiState(
    val isLoading: Boolean = false,
    val isAuthenticated: Boolean = false,
    val errorMessage: String? = null,
    val successMessage: String? = null
)

class AuthViewModel : ViewModel() {

    private val auth: FirebaseAuth = FirebaseAuth.getInstance()

    private val _authState = MutableStateFlow(
        AuthUiState(isAuthenticated = isUserLoggedIn)
    )
    val authState: StateFlow<AuthUiState> = _authState.asStateFlow()

    val isUserLoggedIn: Boolean
        get() = auth.currentUser?.isEmailVerified == true

    private fun isValidEmail(email: String): Boolean {
        return Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }

    fun loginUser(email: String, password: String) {
        val cleanEmail = email.trim()
        if (!isValidEmail(cleanEmail)) {
            _authState.update {
                it.copy(errorMessage = "Enter a valid email address", successMessage = null)
            }
            return
        }

        _authState.update {
            it.copy(isLoading = true, errorMessage = null, successMessage = null)
        }

        auth.signInWithEmailAndPassword(cleanEmail, password)
            .addOnCompleteListener { task ->
                if (!task.isSuccessful) {
                    _authState.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = task.exception?.message ?: "Login failed"
                        )
                    }
                    return@addOnCompleteListener
                }

                val user = auth.currentUser
                if (user == null) {
                    _authState.update {
                        it.copy(isLoading = false, errorMessage = "Login failed")
                    }
                    return@addOnCompleteListener
                }

                // Refresh user status from Firebase so we get the latest isEmailVerified value
                user.reload().addOnCompleteListener {
                    if (user.isEmailVerified) {
                        _authState.update {
                            it.copy(isLoading = false, isAuthenticated = true)
                        }
                    } else {
                        user.sendEmailVerification()
                        auth.signOut()
                        _authState.update {
                            it.copy(
                                isLoading = false,
                                isAuthenticated = false,
                                errorMessage = "Email not verified. We sent a new verification link to $cleanEmail."
                            )
                        }
                    }
                }
            }
    }

    fun registerUser(email: String, password: String) {
        val cleanEmail = email.trim()
        if (!isValidEmail(cleanEmail)) {
            _authState.update {
                it.copy(errorMessage = "Enter a valid email address", successMessage = null)
            }
            return
        }

        _authState.update {
            it.copy(isLoading = true, errorMessage = null, successMessage = null)
        }

        auth.createUserWithEmailAndPassword(cleanEmail, password)
            .addOnCompleteListener { task ->
                if (!task.isSuccessful) {
                    _authState.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = task.exception?.message ?: "Signup failed"
                        )
                    }
                    return@addOnCompleteListener
                }

                val user = auth.currentUser
                user?.sendEmailVerification()
                    ?.addOnCompleteListener { verifyTask ->
                        // Sign out immediately so the user cannot enter HomeScreen before verifying
                        auth.signOut()

                        if (verifyTask.isSuccessful) {
                            _authState.update {
                                it.copy(
                                    isLoading = false,
                                    isAuthenticated = false,
                                    successMessage = "Verification link sent to $cleanEmail. Verify it, then log in."
                                )
                            }
                        } else {
                            _authState.update {
                                it.copy(
                                    isLoading = false,
                                    isAuthenticated = false,
                                    errorMessage = "Account created, but failed to send verification email."
                                )
                            }
                        }
                    }
            }
    }

    fun resetPassword(email: String) {
        val cleanEmail = email.trim()
        if (!isValidEmail(cleanEmail)) {
            _authState.update {
                it.copy(errorMessage = "Enter a valid email address", successMessage = null)
            }
            return
        }

        _authState.update {
            it.copy(isLoading = true, errorMessage = null, successMessage = null)
        }
        auth.sendPasswordResetEmail(cleanEmail)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    _authState.update {
                        it.copy(
                            isLoading = false,
                            successMessage = "Password reset email sent"
                        )
                    }
                } else {
                    _authState.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = task.exception?.message ?: "Could not send reset email"
                        )
                    }
                }
            }
    }

    fun logout() {
        auth.signOut()
        _authState.value = AuthUiState(isAuthenticated = false)
    }

    fun clearMessages() {
        _authState.update { it.copy(errorMessage = null, successMessage = null) }
    }
}