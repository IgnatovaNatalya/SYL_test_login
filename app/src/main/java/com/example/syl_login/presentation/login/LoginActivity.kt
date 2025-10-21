package com.example.syl_login.presentation.login

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.widget.doAfterTextChanged
import com.example.syl_login.presentation.data.DataActivity
import com.example.syl_login.R
import com.example.syl_login.databinding.ActivityLoginBinding
import org.koin.androidx.viewmodel.ext.android.viewModel

class LoginActivity : AppCompatActivity() {

    private val viewModel: LoginViewModel by viewModel()
    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)

        enableEdgeToEdge()
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.login_main)) { v, insets ->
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
        }

        viewModel.emailError.observe(this) { errorMessage ->
            if (errorMessage != null) {
                binding.tvEmailError.visibility = View.VISIBLE
                binding.tilEmail.boxStrokeColor = ContextCompat.getColor(this, R.color.red)
                binding.etEmail.setCompoundDrawablesWithIntrinsicBounds(null, null, null, null)
            } else {
                binding.tvEmailError.visibility = View.GONE
                binding.tilEmail.setBoxStrokeColorStateList(
                    ContextCompat.getColorStateList(
                        this,
                        R.color.box_stroke_color
                    )!!
                )

                val drawableOk = ContextCompat.getDrawable(this, R.drawable.ic_ok)
                binding.etEmail.setCompoundDrawablesWithIntrinsicBounds(
                    null,
                    null,
                    drawableOk,
                    null
                )
            }
        }

        viewModel.passwordError.observe(this) { errorMessage ->
            if (errorMessage != null) {
                binding.tvPasswordError.visibility = View.VISIBLE
                binding.tilPassword.boxStrokeColor = ContextCompat.getColor(this, R.color.red)
            } else {
                binding.tvPasswordError.visibility = View.GONE
                binding.tilPassword.setBoxStrokeColorStateList(
                    ContextCompat.getColorStateList(
                        this,
                        R.color.box_stroke_color
                    )!!
                )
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

        binding.btnLogin.setOnClickListener { viewModel.onLoginClick() }

        binding.btnVk.setOnClickListener { showToast("Нажат вход через VK") }

        binding.btnGoogle.setOnClickListener { showToast("Нажат вход через Google") }
    }

    private fun navigateToDataScreen() {
        startActivity(Intent(this, DataActivity::class.java))
    }

    private fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}