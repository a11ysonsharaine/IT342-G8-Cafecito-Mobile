package com.cafecito.auth.register

import android.util.Patterns
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.cancel
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class RegisterPresenter(
    private val view: RegisterContract.View,
    private val model: RegisterModel
) : RegisterContract.Presenter {

    private val scope = CoroutineScope(Dispatchers.Main)

    override fun register(
        fullName: String,
        email: String,
        password: String,
        confirmPassword: String
    ) {
        // Validate inputs first
        if (!validate(fullName, email, password, confirmPassword)) return

        view.showLoading()

        scope.launch {
            val result = withContext(Dispatchers.IO) {
                model.register(fullName, email, password)
            }

            view.hideLoading()

            result
                .onSuccess {
                    view.onRegisterSuccess()
                }
                .onFailure { error ->
                    view.onRegisterError(error.message ?: "Registration failed")
                }
        }
    }

    private fun validate(
        fullName: String,
        email: String,
        password: String,
        confirmPassword: String
    ): Boolean {

        if (fullName.isEmpty()) {
            view.onValidationError("fullName", "Full name is required")
            return false
        }
        if (fullName.length < 2) {
            view.onValidationError("fullName", "Name must be at least 2 characters")
            return false
        }
        if (email.isEmpty()) {
            view.onValidationError("email", "Email is required")
            return false
        }
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            view.onValidationError("email", "Please enter a valid email address")
            return false
        }
        if (password.isEmpty()) {
            view.onValidationError("password", "Password is required")
            return false
        }
        if (password.length < 6) {
            view.onValidationError("password", "Password must be at least 6 characters")
            return false
        }
        if (confirmPassword.isEmpty()) {
            view.onValidationError("confirmPassword", "Please confirm your password")
            return false
        }
        if (password != confirmPassword) {
            view.onValidationError("confirmPassword", "Passwords do not match")
            return false
        }

        return true
    }

    override fun onDestroy() {
        scope.cancel()
    }
}