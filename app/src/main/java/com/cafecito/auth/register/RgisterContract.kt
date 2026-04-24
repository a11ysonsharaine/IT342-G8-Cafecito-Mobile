package com.cafecito.auth.register

interface RegisterContract {

    interface View {
        fun showLoading()
        fun hideLoading()
        fun onRegisterSuccess()
        fun onRegisterError(message: String)
        fun onValidationError(field: String, message: String)
    }

    interface Presenter {
        fun register(fullName: String, email: String, password: String, confirmPassword: String)
        fun onDestroy()
    }
}