package com.example.gymrat;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.gymrat.data.AuthManager;
import com.example.gymrat.databinding.ActivityLoginBinding;

public class LoginActivity extends AppCompatActivity {

    private ActivityLoginBinding binding;
    private AuthManager authManager;
    private boolean isSignUpMode = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityLoginBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        authManager = new AuthManager(this);

        if (authManager.isLoggedIn()) {
            startMainActivity();
            return;
        }

        setupListeners();
    }

    private void setupListeners() {
        binding.btnToggleMode.setOnClickListener(v -> {
            isSignUpMode = !isSignUpMode;
            updateUiMode();
        });

        binding.btnAuthAction.setOnClickListener(v -> performAuthAction());
    }

    private void updateUiMode() {
        if (isSignUpMode) {
            binding.tvFormHeader.setText(R.string.sign_up);
            binding.btnAuthAction.setText(R.string.sign_up);
            binding.tilConfirmPassword.setVisibility(View.VISIBLE);
            binding.btnToggleMode.setText(R.string.have_account_prompt);
        } else {
            binding.tvFormHeader.setText(R.string.sign_in);
            binding.btnAuthAction.setText(R.string.sign_in);
            binding.tilConfirmPassword.setVisibility(View.GONE);
            binding.btnToggleMode.setText(R.string.no_account_prompt);
        }
    }

    private void performAuthAction() {
        String username = binding.etUsername.getText() != null ? binding.etUsername.getText().toString().trim() : "";
        String password = binding.etPassword.getText() != null ? binding.etPassword.getText().toString().trim() : "";

        if (username.isEmpty()) {
            binding.tilUsername.setError("Username / Email is required");
            return;
        } else {
            binding.tilUsername.setError(null);
        }

        if (password.isEmpty()) {
            binding.tilPassword.setError("Password is required");
            return;
        } else {
            binding.tilPassword.setError(null);
        }

        if (isSignUpMode) {
            String confirmPassword = binding.etConfirmPassword.getText() != null ? binding.etConfirmPassword.getText().toString().trim() : "";
            if (!password.equals(confirmPassword)) {
                binding.tilConfirmPassword.setError("Passwords do not match");
                return;
            } else {
                binding.tilConfirmPassword.setError(null);
            }

            boolean registered = authManager.register(username, password);
            if (registered) {
                Toast.makeText(this, "Account created successfully! Welcome " + username, Toast.LENGTH_SHORT).show();
                startMainActivity();
            } else {
                Toast.makeText(this, "Username already exists. Please sign in.", Toast.LENGTH_LONG).show();
            }
        } else {
            boolean loggedIn = authManager.login(username, password);
            if (loggedIn) {
                Toast.makeText(this, "Sign in successful!", Toast.LENGTH_SHORT).show();
                startMainActivity();
            } else {
                Toast.makeText(this, "Invalid credentials. Please check your username and password.", Toast.LENGTH_LONG).show();
            }
        }
    }

    private void startMainActivity() {
        Intent intent = new Intent(this, MainActivity.class);
        startActivity(intent);
        finish();
    }
}
