package com.cafecito.auth.login

interface LoginContract {

    interface View {
        fun showLoading()
        fun hideLoading()
        fun onLoginSuccess(token: String)
        fun onLoginError(message: String)
    }
}