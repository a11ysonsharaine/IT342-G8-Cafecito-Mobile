package com.cafecito.auth.login

import kotlinx.coroutines.*

class LoginPresenter(
    private val view: LoginContract.View,
    private val model: LoginModel
) {

    private val scope = CoroutineScope(Dispatchers.Main)

    fun login(email: String, password: String) {

        // Basic validation
        if (email.isBlank()) {
            view.onLoginError("Email is required")
            return
        }

        if (password.isBlank()) {
            view.onLoginError("Password is required")
            return
        }

        view.showLoading()

        scope.launch {
            val result = withContext(Dispatchers.IO) {
                model.login(email, password)
            }

            view.hideLoading()

            result
                .onSuccess { tokenResponse ->
                    view.onLoginSuccess(tokenResponse.token)
                }
                .onFailure { error ->
                    view.onLoginError(error.message ?: "Login failed")
                }
        }
    }

    fun onDestroy() {
        scope.cancel()
    }
}