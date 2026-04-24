package com.cafecito.auth.login

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import com.cafecito.R
import com.cafecito.auth.register.RegisterActivity
import com.cafecito.dashboard.DashboardActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText

class LoginActivity : AppCompatActivity(), LoginContract.View {

    private lateinit var presenter: LoginPresenter

    private lateinit var emailInput: TextInputEditText
    private lateinit var passwordInput: TextInputEditText
    private lateinit var loginButton: MaterialButton
    private lateinit var createAccountButton: MaterialButton
    private lateinit var progressBar: ProgressBar
    private lateinit var errorBanner: CardView
    private lateinit var errorText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val model = LoginModel()
        presenter = LoginPresenter(this, model)

        // Bind views
        emailInput = findViewById(R.id.email_input)
        passwordInput = findViewById(R.id.password_input)
        loginButton = findViewById(R.id.sign_in_button)
        createAccountButton = findViewById(R.id.create_account_button)
        progressBar = findViewById(R.id.loading_progress)
        errorBanner = findViewById(R.id.error_banner)
        errorText = findViewById(R.id.error_text)

        loginButton.setOnClickListener {
            presenter.login(
                emailInput.text.toString().trim(),
                passwordInput.text.toString().trim()
            )
        }

        createAccountButton.setOnClickListener {
            android.util.Log.d("CLICK_TEST", "Create Account Clicked")
            startActivity(Intent(this, RegisterActivity::class.java))
        }
    }

    override fun showLoading() {
        progressBar.visibility = View.VISIBLE
        loginButton.isEnabled = false
        errorBanner.visibility = View.GONE
    }

    override fun hideLoading() {
        progressBar.visibility = View.GONE
        loginButton.isEnabled = true
    }

    override fun onLoginSuccess(token: String) {
        // ✅ Navigate to Dashboard
        startActivity(Intent(this, DashboardActivity::class.java))
        finish()  // Close LoginActivity
    }

    override fun onLoginError(message: String) {
        errorBanner.visibility = View.VISIBLE
        errorText.text = message
    }

    private fun navigateToRegister() {
        startActivity(Intent(this, RegisterActivity::class.java))
    }

    override fun onDestroy() {
        super.onDestroy()
        presenter.onDestroy()
    }
}