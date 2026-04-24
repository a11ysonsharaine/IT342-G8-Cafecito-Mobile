package com.cafecito.auth.register

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.cafecito.R
import com.cafecito.auth.login.LoginActivity
import com.cafecito.databinding.ActivityRegisterBinding
import com.google.android.material.snackbar.Snackbar

class RegisterActivity : AppCompatActivity(), RegisterContract.View {

    private lateinit var binding: ActivityRegisterBinding
    private lateinit var presenter: RegisterPresenter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        presenter = RegisterPresenter(this, RegisterModel())

        setupListeners()
        setupPasswordWatcher()
    }

    private fun setupListeners() {

        binding.btnBack.setOnClickListener {
            finish()
        }

        binding.btnRegister.setOnClickListener {
            presenter.register(
                fullName = binding.etFullName.text.toString().trim(),
                email = binding.etEmail.text.toString().trim(),
                password = binding.etPassword.text.toString(),
                confirmPassword = binding.etConfirmPassword.text.toString()
            )
        }

        binding.btnSignIn.setOnClickListener {
            navigateToLogin()
        }
    }

    private fun setupPasswordWatcher() {
        val watcher = object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}

            override fun afterTextChanged(s: Editable?) {
                checkPasswordMatch()
            }
        }

        binding.etPassword.addTextChangedListener(watcher)
        binding.etConfirmPassword.addTextChangedListener(watcher)
    }

    private fun checkPasswordMatch() {
        val password = binding.etPassword.text.toString()
        val confirmPassword = binding.etConfirmPassword.text.toString()

        if (password.isNotEmpty() && confirmPassword.isNotEmpty()) {
            if (password == confirmPassword) {
                binding.layoutPasswordMatch.visibility = View.VISIBLE
                binding.tilConfirmPassword.error = null
            } else {
                binding.layoutPasswordMatch.visibility = View.GONE
                if (confirmPassword.length >= password.length) {
                    binding.tilConfirmPassword.error =
                        getString(R.string.error_password_mismatch)
                }
            }
        } else {
            binding.layoutPasswordMatch.visibility = View.GONE
            binding.tilConfirmPassword.error = null
        }
    }

    // ✅ View interface methods

    override fun showLoading() {
        binding.btnRegister.isEnabled = false
        binding.btnRegister.alpha = 0.6f
        binding.btnSignIn.isEnabled = false
    }

    override fun hideLoading() {
        binding.btnRegister.isEnabled = true
        binding.btnRegister.alpha = 1f
        binding.btnSignIn.isEnabled = true
    }

    override fun onRegisterSuccess() {
        showSnackbar("Account created! Welcome to Cafecito ☕")
        navigateToLogin()
    }

    override fun onRegisterError(message: String) {
        showSnackbar(message)
    }

    override fun onValidationError(field: String, message: String) {

        // Clear all errors
        binding.tilFullName.error = null
        binding.tilEmail.error = null
        binding.tilPassword.error = null
        binding.tilConfirmPassword.error = null

        when (field) {
            "fullName" -> {
                binding.tilFullName.error = message
                binding.etFullName.requestFocus()
            }
            "email" -> {
                binding.tilEmail.error = message
                binding.etEmail.requestFocus()
            }
            "password" -> {
                binding.tilPassword.error = message
                binding.etPassword.requestFocus()
            }
            "confirmPassword" -> {
                binding.tilConfirmPassword.error = message
                binding.etConfirmPassword.requestFocus()
            }
        }
    }

    private fun navigateToLogin() {
        startActivity(Intent(this, LoginActivity::class.java))
        finish()
    }

    private fun showSnackbar(message: String) {
        Snackbar.make(binding.root, message, Snackbar.LENGTH_LONG)
            .setBackgroundTint(ContextCompat.getColor(this, R.color.deep_brown))
            .setTextColor(ContextCompat.getColor(this, android.R.color.white))
            .show()
    }

    override fun onDestroy() {
        super.onDestroy()
        presenter.onDestroy()
    }
}