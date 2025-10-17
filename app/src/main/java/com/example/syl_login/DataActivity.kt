package com.example.syl_login

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.syl_login.databinding.ActivityDataBinding
import com.example.syl_login.domain.User
import com.example.syl_login.presentation.DataViewModel
import org.koin.androidx.viewmodel.ext.android.viewModel

class DataActivity : AppCompatActivity() {

    private val viewModel: DataViewModel by viewModel()

    private lateinit var binding: ActivityDataBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityDataBinding.inflate(layoutInflater)

        enableEdgeToEdge()
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        setupObservers()

    }

    private fun setupObservers() {
        viewModel.userState.observe(this) { user ->
            if (user != null) {
                showUserData(user)
            } else {
                showEmptyState()
            }
        }

        viewModel.loadingState.observe(this) { isLoading ->
            binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
            if (isLoading) {
                binding.llUserData.visibility = View.GONE
                binding.tvEmptyState.visibility = View.GONE
            }
        }

        viewModel.errorState.observe(this) { errorMessage ->
            if (errorMessage != null) {
                showErrorState(errorMessage)
            }
        }
    }

    private fun showUserData(user: User) {
        binding.llUserData.visibility = View.VISIBLE
        binding.tvEmptyState.visibility = View.GONE
        binding.tvErrorState.visibility = View.GONE

        binding.tvEmail.text = user.email
        binding.tvPassword.text = user.password
    }

    private fun showEmptyState() {
        binding.llUserData.visibility = View.GONE
        binding.tvEmptyState.visibility = View.VISIBLE
        binding.tvErrorState.visibility = View.GONE
    }

    private fun showErrorState(errorMessage: String) {
        binding.llUserData.visibility = View.GONE
        binding.tvEmptyState.visibility = View.GONE
        binding.tvErrorState.visibility = View.VISIBLE
        binding.tvErrorState.text = errorMessage
    }
}