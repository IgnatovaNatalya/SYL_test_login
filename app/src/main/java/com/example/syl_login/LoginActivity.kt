package com.example.syl_login

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.widget.doAfterTextChanged
import com.example.syl_login.presentation.LoginViewModel
import org.koin.androidx.viewmodel.ext.android.viewModel
import com.example.syl_login.databinding.ActivityLoginBinding

class LoginActivity : AppCompatActivity() {

    private val viewModel: LoginViewModel by viewModel()
    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)

        enableEdgeToEdge()
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        setupObservers()
        setupListeners()
    }

    private fun setupObservers() {
        viewModel.emailState.observe(this) { email ->
            if (binding.etEmail.text?.toString() != email) {
                binding.etEmail.setText(email)
            }
        }

        viewModel.passwordState.observe(this) { password ->
            if (binding.etPassword.text?.toString() != password) {
                binding.etPassword.setText(password)
            }
        }

        viewModel.isButtonEnabled.observe(this) { isEnabled ->
            binding.btnLogin.isEnabled = isEnabled
            // Можно добавить изменение стиля кнопки в зависимости от состояния
            binding.btnLogin.alpha = if (isEnabled) 1.0f else 0.5f
        }

        viewModel.emailError.observe(this) { errorMessage ->
            if (errorMessage != null) {
                binding.tvEmailError.text = errorMessage
                binding.tvEmailError.visibility = View.VISIBLE
                binding.etEmail.setBackgroundResource(R.drawable.edit_text_error)
            } else {
                binding.tvEmailError.visibility = View.GONE
                binding.etEmail.setBackgroundResource(R.drawable.edit_text_normal)
            }
        }

        viewModel.passwordError.observe(this) { errorMessage ->
            if (errorMessage != null) {
                binding.tvPasswordError.text = errorMessage
                binding.tvPasswordError.visibility = View.VISIBLE
                binding.etPassword.setBackgroundResource(R.drawable.edit_text_error)
            } else {
                binding.tvPasswordError.visibility = View.GONE
                binding.etPassword.setBackgroundResource(R.drawable.edit_text_normal)
            }
        }

        viewModel.navigationEvent.observe(this) { event ->
            event?.let {
                navigateToDataScreen()
                viewModel.onNavigated()
            }
        }
    }

    private fun setupListeners() {
        binding.etEmail.doAfterTextChanged { text ->
            val email = text?.toString() ?: ""
            if (viewModel.emailState.value != email) {
                viewModel.onEmailChanged(email)
            }
        }

        binding.etPassword.doAfterTextChanged { text ->
            val password = text?.toString() ?: ""
            if (viewModel.passwordState.value != password) {
                viewModel.onPasswordChanged(password)
            }
        }

        binding.btnLogin.setOnClickListener {
            viewModel.onLoginClick()
        }

        binding.btnVk.setOnClickListener {
            showToast("VK login clicked")
        }

        binding.btnGoogle.setOnClickListener {
            showToast("Google login clicked")
        }
    }

    private fun navigateToDataScreen() {
        startActivity(Intent(this, DataActivity::class.java))
        finish()
    }

    private fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}